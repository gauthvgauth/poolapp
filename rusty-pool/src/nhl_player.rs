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
    pub player_info: PlayerInfo,
    pub pool_points: u32,
}

impl Player {
    pub fn new(player_info: PlayerInfo) -> Self {
        Player { player_info, pool_points: 0 }
    }
}

pub struct Goalie {
    pub player_info: PlayerInfo,
    pub pool_points: u32,
}

impl Goalie {
    pub fn new(player_info: PlayerInfo) -> Self {
        Goalie { player_info, pool_points: 0 }
    }
}
