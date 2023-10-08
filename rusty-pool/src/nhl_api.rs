use reqwest::{blocking::{Client, Response}, Error}; // todo use async
use crate::nhl_player::{PlayerId, Player};
use serde::de::DeserializeOwned;
use stats::PlayerStats;
use response_definition::{StatsResponse, Stats, PlayerEndpointResponse, FullPlayerInfo};
use self::{stats::GoalieStats, team::TeamIds, team::TeamResponse, draft_response::{DraftResponse, DraftProspectInfo, Prospect, ProspectResponse, ProspectInfo}};

pub mod stats;
pub mod team;
mod response_definition;
mod draft_response;

const NHL_BASE_API: &str = "https://statsapi.web.nhl.com/api/v1";
const CURRENT_NHL_SEASON: &str = "20232024";

pub struct NhlApiHandler {
    client: Client,
}

impl NhlApiHandler {
    pub fn new() -> Self {
        NhlApiHandler {
            client: Client::new(),
        }
    }

    pub fn get_all_team_ids() -> [TeamIds ; 32] {
        return [
            TeamIds::Devils,
            TeamIds::Islanders,
            TeamIds::Rangers,
            TeamIds::Flyers,
            TeamIds::Penguins,
            TeamIds::Bruins,
            TeamIds::Sabres,
            TeamIds::Canadiens,
            TeamIds::Senators,
            TeamIds::MapleLeafs,
            TeamIds::Hurricanes,
            TeamIds::Panthers,
            TeamIds::Lightning,
            TeamIds::Capitals,
            TeamIds::Blackhawks,
            TeamIds::RedWings,
            TeamIds::Predators,
            TeamIds::Blues,
            TeamIds::Flames,
            TeamIds::Avalanche,
            TeamIds::Oilers,
            TeamIds::Canucks,
            TeamIds::Ducks,
            TeamIds::Stars,
            TeamIds::Kings,
            TeamIds::Sharks,
            TeamIds::BlueJackets,
            TeamIds::Wild,
            TeamIds::Jets,
            TeamIds::Coyotes,
            TeamIds::GoldenKnights,
            TeamIds::Kraken,
        ]
    }

    pub fn get_team_roster(&self, team_id: TeamIds, season: Option<String>) -> Option<Vec<Player>> {
        let season_to_use = season.unwrap_or(CURRENT_NHL_SEASON.to_owned());
        let team_id_u8 = team_id as u8;
        let teams_roster_endpoint = format!("/teams/{team_id_u8}?expand=team.roster&season={season_to_use}");

        let result = self.request(&teams_roster_endpoint);

        if let Ok(response) = result {
            let possible_json: Result<TeamResponse, Error> = response.json();
            if let Ok(team_resp) = possible_json {
                let team_1 = &team_resp.teams[0];
                return Some(team_1.roster.roster.clone());
            } else if let Some(error) = possible_json.err() {
                println!("{}", error);
            }
        }

        return None;
    }

    pub fn get_player_info(&self, player_id: PlayerId, season: Option<String>) -> Option<FullPlayerInfo> {
        let season_to_use = season.unwrap_or(CURRENT_NHL_SEASON.to_owned());
        let player_info_endpoint = format!("/people/{player_id}");

        let result = self.request(&player_info_endpoint);

        if let Ok(response) = result {
            let mut possible_json: Result<PlayerEndpointResponse, Error> = response.json();
            if let Ok(mut full_resp) = possible_json {
                // We only expect one player in each call
                if let Some(player_info) =  full_resp.people.pop() {
                    return Some(player_info);
                } else {
                    println!("Error: The response didn't contain a player for request on endpoint {}", player_info_endpoint);
                }
            } else if let Some(error) = possible_json.err() {
                println!("{}", error);
            }
        }

        return None;
    }

    pub fn get_draft(&self, year: String) -> Option<Vec<Prospect>> {
        let draft_endpoint = format!("/draft/{year}");
        let request_response = self.request(&draft_endpoint);

        if let Ok(response) = request_response {
            let mut possible_json: Result<DraftResponse, Error> = response.json();
            if let Ok(mut draft_response) = possible_json {
                // Here we need to loop through the drafts and concatenata all players together
                // We only expect one draft per response
                let draft = draft_response.drafts.pop().unwrap();
                let mut ret = Vec::new();
                for round in draft.rounds {
                    for pick in round.picks {
                        if let Some(prospect_id) = pick.prospect.id {
                            ret.push(Prospect{id: prospect_id, name: pick.prospect.fullName});
                        }
                    }
                }
                return Some(ret);
            } else if let Some(error) = possible_json.err() {
                println!("{}", error);
            }
        } else if let Some(error) = request_response.err() {
            println!("{}", error);
        }

        return None;
    }

    pub fn get_prospect_player_id(&self, prospect_id: u32) -> Option<PlayerId> {
        let prospects_endpoint = format!("/draft/prospects/{prospect_id}");
        let request_response = self.request(&prospects_endpoint);

        if let Ok(response) = request_response {
            let possible_json: Result<ProspectResponse, Error> = response.json();
            if let Ok(prosect_response) = possible_json {
                if prosect_response.prospects.len() > 0 {
                    return Some(prosect_response.prospects[0].nhlPlayerId);
                } else {
                    println!("Unexpected, no ID for prospect with id {prospect_id}");
                }
            } else if let Some(error) = possible_json.err() {
                println!("{}", error);
            }
        } else if let Some(error) = request_response.err() {
            println!("{}", error);
        }

        return None;
    }

    pub fn get_player_stats(&self, player_id: PlayerId, season: Option<String>) -> Option<PlayerStats> {
        let season_to_use = season.unwrap_or(CURRENT_NHL_SEASON.to_owned());
        let stats: Option<Vec<Stats<PlayerStats>>> = self.get_stats(player_id, season_to_use);

        if let Some(game_stats) = stats {
            return Some(PlayerStats::new_from_all_games(game_stats));
        }

        return None;
    }

    pub fn get_goalie_stats(&self, player_id: PlayerId, season: Option<String>) -> Option<GoalieStats> {
        let season_to_use = season.unwrap_or(CURRENT_NHL_SEASON.to_owned());
        let stats: Option<Vec<Stats<GoalieStats>>> = self.get_stats(player_id, season_to_use);

        if let Some(game_stats) = stats {
            return Some(GoalieStats::new_from_all_games(game_stats));
        }

        return None;
    }

    fn get_stats<T>(&self, player_id: PlayerId, season: String) -> Option<Vec<Stats<T>>> where T: DeserializeOwned {
        let stats_endpoint = format!("/people/{player_id}/stats?stats=gameLog&season={season}");

        let result = self.request(&stats_endpoint);

        if let Ok(response) = result {
            let possible_json: Result<StatsResponse<T>, Error> = response.json();
            if let Ok(stats_response) = possible_json {
                return Some(stats_response.stats);
            } else if let Some(error) = possible_json.err() {
                println!("{}", error);
            }
        }

        return None;
    }

    fn request(&self, endpoint: &String) -> Result<Response, Error> {
        let mut url = NHL_BASE_API.to_owned();
        url.push_str(endpoint);
        let result = self.client.get(url.clone()).send();

        return result;
    }
}
