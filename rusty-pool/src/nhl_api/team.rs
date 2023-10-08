#![allow(non_snake_case)]
#![allow(dead_code)]
use serde::{Deserialize};

use crate::nhl_player::PlayerId;
use crate::nhl_player::Player;

#[derive(PartialEq, Debug, Clone)]
pub enum TeamIds {
    Devils = 1,
    Islanders,
    Rangers,
    Flyers,
    Penguins,
    Bruins,
    Sabres,
    Canadiens,
    Senators,
    MapleLeafs,
    Hurricanes = 12,
    Panthers,
    Lightning,
    Capitals,
    Blackhawks,
    RedWings,
    Predators,
    Blues,
    Flames,
    Avalanche,
    Oilers,
    Canucks,
    Ducks,
    Stars = 25,
    Kings = 26,
    Sharks = 28,
    BlueJackets = 29,
    Wild = 30,
    Jets = 52,
    Coyotes = 53,
    GoldenKnights = 54,
    Kraken = 55,
}

#[derive(Deserialize, Debug)]
pub struct TeamResponse {
    pub teams: Vec<TeamInfoPlusRoster>
}

#[derive(Deserialize, Debug)]
pub struct TeamInfoPlusRoster {
    // In theory, there is a bunch of info about each team, but we only care about the roster in this case
    pub id: u8,
    pub roster: RosterResponse,
}

#[derive(Deserialize, Debug, Clone)]
pub struct RosterResponse {
    pub roster: Vec<Player>,
}
