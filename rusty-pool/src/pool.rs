use crate::nhl_api::stats::{GoalieStats, PlayerStats};
use crate::nhl_player::{Goalie, Player};

mod tmp_poolers_loader;

pub struct Pooler {
    pub name: String,
    pub pool_points: u32,
    pub offense: Vec<Player>,
    pub defense: Vec<Player>,
    pub goalies: Vec<Goalie>,
}

pub struct PoolSettings {
    pub goalie_modifiers: GoalieStats,
    pub offense_modifiers: PlayerStats,
    pub defense_modifiers: PlayerStats,
}

impl PoolSettings {
    pub fn calculate_offense_points(&self, stats: &PlayerStats) -> u32 {
        return (stats.goals * self.offense_modifiers.goals
            + stats.assists * self.offense_modifiers.assists
            + stats.hat_tricks * self.offense_modifiers.hat_tricks)
            .into();
    }

    pub fn calculate_defense_points(&self, stats: &PlayerStats) -> u32 {
        return (stats.goals * self.defense_modifiers.goals
            + stats.assists * self.defense_modifiers.assists
            + stats.hat_tricks * self.defense_modifiers.hat_tricks)
            .into();
    }

    pub fn calculate_goalie_points(&self, stats: &GoalieStats) -> u32 {
        return (stats.wins * self.goalie_modifiers.wins
            + stats.shutouts * self.goalie_modifiers.shutouts)
            .into();
    }
}

pub struct PoolInfo {
    pub settings: PoolSettings,
    pub poolers: Vec<Pooler>,
}

impl PoolInfo {
    pub fn new() -> Self {
        PoolInfo {
            settings: tmp_poolers_loader::get_settings(),
            poolers: tmp_poolers_loader::get_poolers(),
        }
    }
}
