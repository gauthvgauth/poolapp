use crate::nhl_api::stats::{PlayerStats, GoalieStats};
use serde::Deserialize;

pub type PlayerId = u32;

// TODO: debt, the serde stuff should be into handler, there should be a wrapper around the API handler in case the API change
#[derive(Deserialize, Debug, Clone)]
pub struct PlayerInfo {
    pub id: PlayerId,
    #[serde(rename = "fullName")]
    pub name: String,
}

impl PlayerInfo {
    pub fn new(id: PlayerId, name: String) -> Self {
        PlayerInfo { id, name }
    }
}

#[derive(Deserialize, Debug, Clone, Default)]
pub struct PositionInfo {
    pub code: String,
}

#[derive(Deserialize, Debug, Clone)]
pub struct Player {
    #[serde(rename = "person")]
    pub info: PlayerInfo,
    pub position: PositionInfo,
    #[serde(skip)]
    pub pool_points: u32,
    #[serde(skip)]
    pub stats: Option<PlayerStats>,
}

impl Player {
    pub fn new(player_info: PlayerInfo) -> Self {
        Player { info: player_info, pool_points: 0, position: Default::default(), stats: None }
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
