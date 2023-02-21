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
