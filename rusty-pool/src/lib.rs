use nhl_api::{NhlApiHandler, stats::{PlayerStats, GoalieStats}};
use nhl_player::PlayerId;
use pool::{Pooler, PoolSettings, PoolInfo};

mod nhl_api;
mod nhl_player;
mod pool;

pub struct Context {
    nhl_api_handler: NhlApiHandler,
}

impl Context {
    pub fn new() -> Context {
        Context {
            nhl_api_handler: NhlApiHandler::new(),
        }
    }

    pub fn load_pool(&self) -> PoolInfo {
        PoolInfo::new()
    }

    pub fn get_player_stats(&self, player_id: PlayerId) -> PlayerStats {
        let stats = self.nhl_api_handler.get_player_stats(player_id, None);
        if let Some(gretzky_stats) = stats {
            return gretzky_stats;
        } else {
            return PlayerStats::new();
        }
    }

    pub fn get_goalie_stats(&self, goalie_id: PlayerId) -> GoalieStats {
        let stats = self.nhl_api_handler.get_goalie_stats(goalie_id, None);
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
    use super::*;

    #[test]
    fn can_get_gretzky_biggest_season() {
        let ctx = Context::new();

        let wayne_gretzky_id = 8447400;
        let season = "19851986";
        let goals = 52;
        let assists = 163;
        let points = goals + assists;
        let games_played = 80;
        let val = ctx.nhl_api_handler.get_player_stats(wayne_gretzky_id, Some(season.to_owned()));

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

        let val = ctx.nhl_api_handler.get_goalie_stats(brodeur_id, Some(season.to_owned()));

        assert!(val.is_some());
        if let Some(stats) = val {
            assert_eq!(games_played, stats.games);
            assert_eq!(shutouts, stats.shutouts);
            assert_eq!(wins, stats.wins);
        }
    }

    #[test]
    fn can_load_pool_accurately() {
        let ctx = Context::new();

        let pool_info = ctx.load_pool();

        for pooler in pool_info.poolers {
            println!("{}", pooler.name);
            assert_eq!(pooler.offense.len(), 10);
            assert_eq!(pooler.defense.len(), 5);
            assert_eq!(pooler.goalies.len(), 2);
        }
    }
}

include!(concat!(env!("OUT_DIR"), "/rustypool.uniffi.rs"));
