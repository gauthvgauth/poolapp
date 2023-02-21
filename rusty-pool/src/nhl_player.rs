pub type PlayerId = u32;

pub struct PlayerInfo {
    id: PlayerId,
    name: String
}

impl PlayerInfo {
    pub fn new(id: PlayerId, name: String) -> Self {
        PlayerInfo { id, name }
    }
}

pub struct Player {
    pub player_info: PlayerInfo,
}

impl Player {
    pub fn new(player_info: PlayerInfo) -> Self {
        Player { player_info }
    }
}

pub struct Goalie {
    pub player_info: PlayerInfo,
}

impl Goalie {
    pub fn new(player_info: PlayerInfo) -> Self {
        Goalie { player_info }
    }
}
