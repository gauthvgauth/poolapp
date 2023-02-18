pub type PlayerId = u32;

pub struct PlayerInfo {
    id: PlayerId,
    name: String,
}

struct Player {
    pub player_info: PlayerInfo,
}

struct Goalie {
    pub player_info: PlayerInfo,
}
