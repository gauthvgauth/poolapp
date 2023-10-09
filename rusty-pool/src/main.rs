use rustypool::nhl_player::{PlayerId, Player, PlayerInfo};
use sqlite::State;
use std::collections::HashMap;

use chrono::Datelike;
use rustypool::nhl_api::team::TeamIds;
use rustypool::nhl_api::NhlApiHandler;

fn update_db_with_rosters() {
    let connection = sqlite::open(":nhl_db:").unwrap();

    //     INSERT INTO players VALUES (8471679, 'Carey Price', 'G');
    let query = "
        CREATE TABLE IF NOT EXISTS players (id INTEGER UNIQUE, name TEXT, position TEXT);
    ";
    connection.execute(query).unwrap();

    let query = "SELECT * FROM players";

    let mut statement = connection.prepare(query).unwrap();
    let mut found_players = HashMap::new();

    while let Ok(State::Row) = statement.next() {
        let id = statement.read::<i64, _>("id").unwrap();
        found_players.insert(id as u32, true);
    }

    println!("{:?}", found_players);

    let nhl_handler = NhlApiHandler::new();

    let year = chrono::Utc::now().year();
    let teams = NhlApiHandler::get_all_team_ids();
    // for current_team in teams {
    let current_team = TeamIds::Blackhawks;
    {
        println!("{:?}", current_team);
        let mut max_year_back = 10;
        if current_team == TeamIds::GoldenKnights {
            max_year_back = 6;
        }
        if current_team == TeamIds::Kraken {
            max_year_back = 3;
        }
        for i in 0..max_year_back {
            let i_year = year - i;
            let season_string = format!("{}{}", i_year, i_year + 1);
            println!("{}", season_string);
            let roster =
                nhl_handler.get_team_roster(current_team.clone(), Some(season_string.clone()));
            if let Some(players) = roster {
                for player in players {
                    if !found_players.contains_key(&player.info.id) {
                        let player_details = nhl_handler
                            .get_player_info(player.info.id, Some(season_string.clone()));
                        if let Some(player_details_more) = player_details {
                            if player_details_more.active /*|| player_details_more.rosterStatus != "N"*/ {
                                found_players.insert(player.info.id, player_details_more.active);
                                let query = format!(
                                    "INSERT INTO players VALUES ({}, \"{}\", '{}');",
                                    player.info.id, player.info.name, player.position.code
                                );
                                // println!("{}", query);
                                connection.execute(query).unwrap();
                            }
                        } else {
                            println!("couldnt get player details");
                        }
                    }
                }
            } else {
                println!("couldnt get roster");
            }
        }
    }
}

fn is_in_db(player_name: &String) -> bool {
    let connection = sqlite::open(":nhl_db:").unwrap();
    let query = format!("SELECT * FROM players WHERE name like \"%{player_name}%\"");
    // println!("{query}");
    let mut statement = connection.prepare(query).unwrap();

    while let Ok(State::Row) = statement.next() {
        return true;
    }

    return false;
}

fn update_db_with_drafts() {
    let handler = NhlApiHandler::new();
    let connection = sqlite::open(":nhl_db:").unwrap();
    // let mut found_players = HashMap::new();

    // TODO: query a draft, then, for each player:
    // Check if known player in db, if so, continue,
    // if not, get the player ID for them,
    // then query to check if still active
    let year = chrono::Utc::now().year();

    for i in 8..9 {
        println!("{}", year - i);
        let prospects = handler.get_draft((year - i).to_string()).unwrap();
        for prospect in prospects {
            let id_opt = handler.get_prospect_player_id(prospect.id);

            if let Some(id) = id_opt {
                let player_details = handler.get_player_info(id, None);
                if let Some(player_details_more) = player_details {
                    if player_details_more.active && !is_in_db(&player_details_more.fullName) {
                        // println!("Adding {} to DB", player_details_more.fullName);
                        let query = format!(
                            "INSERT INTO players VALUES ({}, \"{}\", '{}');",
                            player_details_more.id,
                            player_details_more.fullName,
                            player_details_more.primaryPosition.code
                        );
                        // println!("{}", query);
                        connection.execute(query).unwrap();
                    } else {
                        // println!("{} already in DB!", prospect.name);
                    }
                } else {
                    println!("couldnt get player details {}", prospect.name);
                }
            } else {
                println!("Couldn't find player ID for {}", prospect.name);
            }
        }
    }
}

fn load_all() -> Vec<PlayerInfo> {
    let connection = sqlite::open(":nhl_db:").unwrap();
    let query = format!("SELECT * FROM players");
    // println!("{query}");
    let mut statement = connection.prepare(query).unwrap();

    let mut ret = Vec::new();

    while let Ok(State::Row) = statement.next() {
        let id = statement.read::<i64, _>("id").unwrap();
        let name = statement.read::<String, _>("name").unwrap();

        ret.push(PlayerInfo {id: id as u32, name: name});
    }

    return ret;
}

fn update_db_with_teams()
{
    let players = load_all();
    let handler = NhlApiHandler::new();
    let connection = sqlite::open(":nhl_db:").unwrap();

    for player in players {
        let info = handler.get_player_info(player.id, None);
        if let Some(info) = info {
            if let Some(team) = info.currentTeam {
                let query = format!("UPDATE players SET teamId = {} WHERE id = {};", team.id, player.id);
                connection.execute(query).unwrap();
            } else {
                println!("NO TEAM for {}", player.name);
            }
        } else {
            println!("No info for {}", player.name);
        }
    }
}

fn main() {
    // update_db_with_rosters();
    // update_db_with_drafts();
    // is_in_db(&"Ivan Zhyhalau".to_string());
    // update_db_with_teams();
}
