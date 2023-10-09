use nhl_api::{
    stats::{GoalieStats, PlayerStats},
    NhlApiHandler,
};
use nhl_player::{PlayerId, Goalie, Player, PlayerInfo, PositionInfo};
use pool::{PoolInfo, PoolSettings, Pooler};

pub mod nhl_api;
pub mod nhl_player;
mod pool;

pub struct Context {
    nhl_api_handler: NhlApiHandler,
    season: Option<String>,
}

impl Context {
    pub fn new() -> Context {
        Context {
            nhl_api_handler: NhlApiHandler::new(),
            season: None,
        }
    }

    pub fn load_pool(&self) -> PoolInfo {
        let mut pool_info = PoolInfo::new();
        self.calculate_pool_points(&mut pool_info);
        return pool_info;
    }

    fn calculate_pool_points(&self, pool_info: &mut PoolInfo) {
        for pooler in &mut pool_info.poolers {
            for mut player in &mut pooler.offense {
                let stats = self.get_player_stats(player.info.id);
                player.stats = Some(stats);
                let pts = pool_info
                    .settings
                    .calculate_offense_points(player.stats.as_ref().unwrap());
                player.pool_points = pts;
            }
            for mut player in &mut pooler.defense {
                let stats = self.get_player_stats(player.info.id);
                player.stats = Some(stats);
                let pts = pool_info
                    .settings
                    .calculate_defense_points(player.stats.as_ref().unwrap());
                player.pool_points = pts;
            }
            for mut goalie in &mut pooler.goalies {
                let stats = self.get_goalie_stats(goalie.info.id);
                goalie.stats = Some(stats);
                let pts = pool_info
                    .settings
                    .calculate_goalie_points(goalie.stats.as_ref().unwrap());
                goalie.pool_points = pts;
            }
        }
    }

    pub fn get_player_stats(&self, player_id: PlayerId) -> PlayerStats {
        let stats = self
            .nhl_api_handler
            .get_player_stats(player_id, self.season.clone());
        if let Some(gretzky_stats) = stats {
            return gretzky_stats;
        } else {
            return PlayerStats::new();
        }
    }

    pub fn get_goalie_stats(&self, goalie_id: PlayerId) -> GoalieStats {
        let stats = self
            .nhl_api_handler
            .get_goalie_stats(goalie_id, self.season.clone());
        if let Some(gretzky_stats) = stats {
            return gretzky_stats;
        } else {
            return GoalieStats::new();
        }
    }
}

pub fn rust_greeting(to: String) -> String {
    return format!("Hello {}", to);
}

#[cfg(test)]
mod tests {
    use crate::nhl_player::{Goalie, Player, PlayerInfo};
    use pool::{PoolInfo, PoolSettings, Pooler};

    use super::*;

    fn get_mocked_pool() -> PoolInfo {
        let mut goalie_pool_settings = GoalieStats::new();
        goalie_pool_settings.wins = 3;
        goalie_pool_settings.shutouts = 2;

        let mut offense_pool_settings = PlayerStats::new();
        offense_pool_settings.goals = 1;
        offense_pool_settings.assists = 1;
        offense_pool_settings.hat_tricks = 2;
        let mut defense_pool_settings = PlayerStats::new();
        defense_pool_settings.goals = 2;
        defense_pool_settings.assists = 1;
        defense_pool_settings.hat_tricks = 2;

        let mut poolers = Vec::new();

        let mut offense = Vec::new();
        let mut defense = Vec::new();
        let mut goalies = Vec::new();
        offense.push(Player::new(PlayerInfo::new(
            8471675,
            "SIDNEY CROSBY".to_owned(),
        )));
        defense.push(Player::new(PlayerInfo::new(
            8471724,
            "KRIS LETANG".to_owned(),
        )));
        goalies.push(Goalie::new(PlayerInfo::new(
            8470594,
            "MARC-ANDRE FLEURY".to_owned(),
        )));
        let curr_pooler = Pooler {
            name: "Jane Doe".to_owned(),
            pool_points: 0,
            offense: offense,
            defense: defense,
            goalies: goalies,
        };
        poolers.push(curr_pooler);

        let pool_info = PoolInfo {
            settings: PoolSettings {
                goalie_modifiers: goalie_pool_settings,
                offense_modifiers: offense_pool_settings,
                defense_modifiers: defense_pool_settings,
            },
            poolers: poolers,
        };

        return pool_info;
    }

    #[test]
    fn can_get_gretzky_biggest_season() {
        let ctx = Context::new();

        let wayne_gretzky_id = 8447400;
        let season = "19851986";
        let goals = 52;
        let assists = 163;
        let points = goals + assists;
        let games_played = 80;
        let val = ctx
            .nhl_api_handler
            .get_player_stats(wayne_gretzky_id, Some(season.to_owned()));

        assert!(val.is_some());
        if let Some(stats) = val {
            assert_eq!(goals, stats.goals);
            assert_eq!(assists, stats.assists);
            assert_eq!(points, stats.points);
            assert_eq!(stats.hat_tricks, 3);
            assert_eq!(games_played, stats.games);
        }
    }

    #[test]
    fn invalid_player_id_gives_none() {
        let ctx = Context::new();
        let should_be_none = ctx.nhl_api_handler.get_player_stats(123, None);
        assert!(should_be_none.is_none());
    }

    #[test]
    fn invalid_goaler_id_gives_none() {
        let ctx = Context::new();
        let should_be_none = ctx.nhl_api_handler.get_goalie_stats(123, None);
        assert!(should_be_none.is_none());
    }

    #[test]
    fn can_get_brodeur_best_year() {
        let ctx = Context::new();

        let brodeur_id = 8455710;
        let season = "20062007";
        let games_played = 78;
        let wins = 48;
        let shutouts = 12;

        let val = ctx
            .nhl_api_handler
            .get_goalie_stats(brodeur_id, Some(season.to_owned()));

        assert!(val.is_some());
        if let Some(stats) = val {
            assert_eq!(games_played, stats.games);
            assert_eq!(shutouts, stats.shutouts);
            assert_eq!(wins, stats.wins);
        }
    }

    #[test]
    fn can_load_pool_accurately() {
        let pool_info = PoolInfo::new();

        for pooler in pool_info.poolers {
            assert_eq!(pooler.offense.len(), 10);
            assert_eq!(pooler.defense.len(), 5);
            assert_eq!(pooler.goalies.len(), 2);
        }
    }

    #[test]
    fn can_get_accurate_pool_info() {
        let mut ctx = Context::new();
        let mut pool_info = get_mocked_pool();
        ctx.season = Some("20082009".to_owned());

        ctx.calculate_pool_points(&mut pool_info);

        // TODO: put this in the mocking generation?
        let mut crosby_expected_stats = PlayerStats::new();
        crosby_expected_stats.goals = 33;
        crosby_expected_stats.assists = 70;
        crosby_expected_stats.hat_tricks = 1;
        let crosby_pool_pts =
            (crosby_expected_stats.goals * pool_info.settings.offense_modifiers.goals +
            crosby_expected_stats.assists * pool_info.settings.offense_modifiers.assists +
            crosby_expected_stats.hat_tricks * pool_info.settings.offense_modifiers.hat_tricks) as u32;
        let mut letang_expected_stats = PlayerStats::new();
        letang_expected_stats.goals = 10;
        letang_expected_stats.assists = 23;
        letang_expected_stats.hat_tricks = 0;
        let letang_pool_points =
            (letang_expected_stats.goals * pool_info.settings.defense_modifiers.goals +
            letang_expected_stats.assists * pool_info.settings.defense_modifiers.assists +
            letang_expected_stats.hat_tricks * pool_info.settings.defense_modifiers.hat_tricks) as u32;
        let mut fleury_expected_stats = GoalieStats::new();
        fleury_expected_stats.wins = 35;
        fleury_expected_stats.shutouts = 4;
        let fleury_pool_pts =
            (fleury_expected_stats.wins * pool_info.settings.goalie_modifiers.wins +
            fleury_expected_stats.shutouts * pool_info.settings.goalie_modifiers.shutouts) as u32;

        for pooler in pool_info.poolers {
            for player in pooler.offense {
                assert_eq!(player.info.name, "SIDNEY CROSBY");
                assert_eq!(crosby_pool_pts, player.pool_points);
                assert!(player.stats.is_some());
                if let Some(stats) = player.stats {
                    assert_eq!(crosby_expected_stats.goals, stats.goals);
                    assert_eq!(crosby_expected_stats.assists, stats.assists);
                    assert_eq!(crosby_expected_stats.hat_tricks, stats.hat_tricks);
                }
            }
            for player in pooler.defense {
                assert_eq!(player.info.name, "KRIS LETANG");
                assert!(player.stats.is_some());
                assert_eq!(letang_pool_points, player.pool_points);
                if let Some(stats) = player.stats {
                    assert_eq!(letang_expected_stats.goals, stats.goals);
                    assert_eq!(letang_expected_stats.assists, stats.assists);
                    assert_eq!(letang_expected_stats.hat_tricks, stats.hat_tricks);
                }
            }
            for goalie in pooler.goalies {
                assert_eq!(goalie.info.name, "MARC-ANDRE FLEURY");
                assert!(goalie.stats.is_some());
                assert_eq!(fleury_pool_pts, goalie.pool_points);
                if let Some(stats) = goalie.stats {
                    assert_eq!(fleury_expected_stats.wins, stats.wins);
                    assert_eq!(fleury_expected_stats.shutouts, stats.shutouts);
                }
            }
        }
    }

    #[test]
    fn has_right_team_ids() {
        assert!(nhl_api::team::TeamIds::RedWings as u8 == 17);
        assert!(nhl_api::team::TeamIds::Canadiens as u8 == 8);
    }

    #[test]
    fn can_get_canadiens_roster() {
        let handler = NhlApiHandler::new();
        let roster = handler.get_team_roster(nhl_api::team::TeamIds::Canadiens, None);

        println!("{:?}", roster.unwrap());
        println!("");
        let roster_last_year = handler.get_team_roster(nhl_api::team::TeamIds::Canadiens, Some("20192020".to_string()));
        println!("{:?}", roster_last_year.unwrap());
    }

    #[test]
    fn can_get_chara_info() {
        let handler = NhlApiHandler::new();
        let zdeno_full_info = handler.get_player_info(8465009, None).unwrap();

        assert_eq!(zdeno_full_info.active, false);
        assert_eq!(zdeno_full_info.primaryPosition.code, "D".to_string());
    }

    #[test]
    fn can_get_2018_draft_prospects() {
        let handler = NhlApiHandler::new();
        let prospects = handler.get_draft("2018".to_string()).unwrap();

        assert!(prospects.iter().any(|prospect| prospect.name == "Jesperi Kotkaniemi".to_string()));
        let kotaniemi_id = handler.get_prospect_player_id(71161);
        assert!(kotaniemi_id.unwrap() == 8480829);
    }
}

include!(concat!(env!("OUT_DIR"), "/rustypool.uniffi.rs"));
