use crate::nhl_api::stats::{PlayerStats, GoalieStats};

pub type PlayerId = u32;

pub struct PlayerInfo {
    pub id: PlayerId,
    pub name: String
}

impl PlayerInfo {
    pub fn new(id: PlayerId, name: String) -> Self {
        PlayerInfo { id, name }
    }
}

pub struct Player {
    pub info: PlayerInfo,
    pub pool_points: u32,
    pub stats: Option<PlayerStats>,
}

impl Player {
    pub fn new(player_info: PlayerInfo) -> Self {
        Player { info: player_info, pool_points: 0, stats: None }
    }
}

pub struct Goalie {
    pub info: PlayerInfo,
    pub pool_points: u32,
    pub stats: Option<GoalieStats>,
}

impl Goalie {
    pub fn new(player_info: PlayerInfo) -> Self {
        Goalie { info: player_info, pool_points: 0, stats: None }
    }
}
