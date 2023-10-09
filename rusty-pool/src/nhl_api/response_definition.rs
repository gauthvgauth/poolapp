#![allow(non_snake_case)]
#![allow(dead_code)]
use serde::{Deserialize};

use crate::nhl_player::{PlayerId, PositionInfo};

#[derive(Deserialize, Debug)]
pub struct StatsResponse<T> {
    copyright: String,
    pub stats: Vec<Stats<T>>, // This always just has one element, supposedly
}

#[derive(Deserialize, Debug)]
pub struct Stats<T> {
    #[serde(skip, rename = "type")]
    stats_type: StatsType,
    pub splits: Vec<GameSplit<T>>,
}

#[derive(Deserialize, Debug, Default)]
struct StatsType {
    displayName: Option<String>,
    gameType: Option<String>,
}

#[derive(Deserialize, Debug)]
pub struct GameSplit<T> {
    season: String,
    pub stat: T, // TODO: can we add a check for the Deserialize trait here?
    team: TeamInfo,
    opponent: TeamInfo,
    date: String,
    isHome: bool,
    isWin: bool,
    isOT: bool,
    game: GameInfo
}

#[derive(Deserialize, Debug)]
struct GameInfo {
    gamePk: u32,
    link: String,
    content: GameInfoContent,
}

#[derive(Deserialize, Debug)]
struct GameInfoContent {
    link: String,
}

#[derive(Deserialize, Debug)]
pub struct TeamInfo {
    pub id: u8,
    pub name: String,
    pub link: String,
}

#[derive(Deserialize, Debug)]
pub struct PlayerEndpointResponse {
    pub people: Vec<FullPlayerInfo>,
}

#[derive(Deserialize, Debug)]
pub struct FullPlayerInfo {
    pub id: PlayerId,
    pub fullName: String,
    pub birthDate: String,
    pub active: bool,
    pub rookie: bool,
    pub rosterStatus: String,
    pub currentTeam: Option<TeamInfo>,
    pub primaryPosition: PositionInfo,
}
