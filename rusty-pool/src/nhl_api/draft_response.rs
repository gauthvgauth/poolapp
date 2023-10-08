#![allow(non_snake_case)]
#![allow(dead_code)]
use serde::Deserialize;

use crate::nhl_player::PlayerId;

#[derive(Deserialize, Debug)]
pub struct DraftResponse {
    pub drafts: Vec<DraftInfo>,
}

#[derive(Deserialize, Debug)]
pub struct DraftInfo {
    pub rounds: Vec<Rounds>,
}

#[derive(Deserialize, Debug)]
pub struct Rounds {
    pub picks: Vec<Pick>,
}

#[derive(Deserialize, Debug)]
pub struct Pick {
    pub prospect: DraftProspectInfo
}

#[derive(Deserialize, Debug)]
pub struct DraftProspectInfo { // Used for the info when doing requests on the Draft endpoint
    pub id: Option<u32>,
    pub fullName: String,
}

pub struct Prospect {
    pub id: u32,
    pub name: String,
}

#[derive(Deserialize, Debug)]
pub struct ProspectResponse { // Used for the info when doing requests on the prospects endpoint
    pub prospects: Vec<ProspectInfo>,
}

#[derive(Deserialize, Debug)]
pub struct ProspectInfo {
    pub nhlPlayerId: PlayerId,
}
