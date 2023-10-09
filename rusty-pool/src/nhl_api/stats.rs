#![allow(non_snake_case)]
#![allow(dead_code)]
use std::ops;
use serde::{Deserialize};
use super::response_definition::Stats;

#[derive(Deserialize, Debug, Clone)]
pub struct PlayerStats {
    pub timeOnIce: Option<String>,
    pub assists: u8,
    pub goals: u8,
    pub pim: u8,
    pub shots: u32,
    pub games: u8,
    pub hits: u8,
    pub powerPlayGoals: u8,
    pub powerPlayPoints: u8, //
    pub powerPlayTimeOnIce: Option<String>,
    pub evenTimeOnIce: Option<String>,
    pub penaltyMinutes: String,
    pub faceOffPct: Option<f32>,
    pub shotPct: Option<f32>,
    pub gameWinningGoals: u8,
    pub overTimeGoals: u8,
    pub shortHandedGoals: u8,
    pub shortHandedPoints: u8,
    pub shortHandedTimeOnIce: Option<String>,
    pub blocked: u8,
    pub plusMinus: i32,
    pub points: u8,
    pub shifts: Option<u8>,
    #[serde(skip)]
    pub hat_tricks: u8,
}

impl ops::Add<&PlayerStats> for PlayerStats {
    type Output = PlayerStats;

    fn add(self, rhs: &PlayerStats) -> PlayerStats {
        let hat_trick = rhs.goals / 3;
        PlayerStats {
            // TODO: Implement Option fields
            timeOnIce: None,
            assists: self.assists + rhs.assists,
            goals: self.goals + rhs.goals,
            pim: self.pim + rhs.pim,
            shots: self.shots + rhs.shots,
            games: self.games + rhs.games,
            hits: self.hits + rhs.hits,
            powerPlayGoals: self.powerPlayGoals + rhs.powerPlayGoals,
            powerPlayPoints: self.powerPlayPoints + rhs.powerPlayPoints,
            powerPlayTimeOnIce: None,
            evenTimeOnIce: None,
            penaltyMinutes: "".to_owned(),
            faceOffPct: None,
            shotPct: None,
            gameWinningGoals: self.gameWinningGoals + rhs.gameWinningGoals,
            overTimeGoals: self.overTimeGoals + rhs.overTimeGoals,
            shortHandedGoals: self.shortHandedGoals + rhs.shortHandedGoals,
            shortHandedPoints: self.shortHandedPoints + rhs.shortHandedPoints,
            shortHandedTimeOnIce: None,
            blocked: self.blocked + rhs.blocked,
            plusMinus: self.plusMinus + rhs.plusMinus,
            points: self.points + rhs.points,
            shifts: None,
            hat_tricks: self.hat_tricks + hat_trick,
        }
    }
}

impl PlayerStats {
    pub fn new() -> Self {
        PlayerStats {
            timeOnIce: None,
            assists: 0,
            goals: 0,
            pim: 0,
            shots: 0,
            games: 0,
            hits: 0,
            powerPlayGoals: 0,
            powerPlayPoints: 0,
            powerPlayTimeOnIce: None,
            evenTimeOnIce: None,
            penaltyMinutes: "00:00".to_owned(),
            faceOffPct: None,
            shotPct: None,
            gameWinningGoals: 0,
            overTimeGoals: 0,
            shortHandedGoals: 0,
            shortHandedPoints: 0,
            shortHandedTimeOnIce: None,
            blocked: 0,
            plusMinus: 0,
            points: 0,
            shifts: None,
            hat_tricks: 0,
        }
    }

    pub fn new_from_all_games(games_stats: Vec<Stats<PlayerStats>>) -> Self {
        let games = &games_stats[0];
        let res = games.splits.iter().fold(Self::new(), |acc, rhs| {
            acc + &rhs.stat
        });

        res
    }
}

#[derive(Deserialize, Debug)]
pub struct GoalieStats {
    pub timeOnIce: Option<String>,
    pub ot: u8,
    pub shutouts: u8,
    pub saves: u32,
    pub powerPlaySaves: u32,
    pub shortHandedSaves: u32,
    pub evenSaves: u32,
    pub shortHandedShots: u32,
    pub evenShots: u32,
    pub powerPlayShots: u32,
    pub decision: Option<String>, // TODO: can we hide this field?
    pub savePercentage: Option<f32>,
    pub games: u8,
    pub gamesStarted: Option<u8>,
    pub shotsAgainst: u32,
    pub goalsAgainst: u32,
    pub powerPlaySavePercentage: Option<f32>,
    pub shortHandedSavePercentage: Option<f32>,
    pub evenStrengthSavePercentage: Option<f32>,
    #[serde(skip)]
    pub wins: u8,
    #[serde(skip)]
    pub ot_losses: u8,
}

impl ops::Add<&GoalieStats> for GoalieStats {
    type Output = GoalieStats;

    fn add(self, rhs: &GoalieStats) -> GoalieStats {
        let is_win = if rhs.decision.is_some() && rhs.decision.as_ref().unwrap() == "W" { 1 } else { 0 };
        let is_ot_loss = if rhs.decision.is_some() && rhs.decision.as_ref().unwrap() == "O" { 1 } else { 0 };
        GoalieStats {
            timeOnIce: None,
            ot: self.ot + rhs.ot,
            shutouts: self.shutouts + rhs.shutouts,
            saves: self.saves + rhs.saves,
            powerPlaySaves: self.powerPlaySaves + rhs.powerPlaySaves,
            shortHandedSaves: self.shortHandedSaves + rhs.shortHandedSaves,
            evenSaves: self.evenSaves + rhs.evenSaves,
            shortHandedShots: self.shortHandedShots + rhs.shortHandedShots,
            evenShots: self.evenShots + rhs.evenShots,
            powerPlayShots: self.powerPlayShots + rhs.powerPlayShots,
            decision: None,
            savePercentage: None,
            games: self.games + rhs.games,
            gamesStarted: None,
            shotsAgainst: self.shotsAgainst + rhs.shotsAgainst,
            goalsAgainst: self.goalsAgainst + rhs.goalsAgainst,
            powerPlaySavePercentage: None,
            shortHandedSavePercentage: None,
            evenStrengthSavePercentage: None,
            wins: self.wins + is_win,
            ot_losses: self.ot_losses + is_ot_loss,
        }
    }
}

impl GoalieStats {
    pub fn new() -> Self {
        GoalieStats {
            timeOnIce: None,
            ot: 0,
            shutouts: 0,
            saves: 0,
            powerPlaySaves: 0,
            shortHandedSaves: 0,
            evenSaves: 0,
            shortHandedShots: 0,
            evenShots: 0,
            powerPlayShots: 0,
            decision: None,
            savePercentage: None,
            games: 0,
            gamesStarted: None,
            shotsAgainst: 0,
            goalsAgainst: 0,
            powerPlaySavePercentage: None,
            shortHandedSavePercentage: None,
            evenStrengthSavePercentage: None,
            wins: 0,
            ot_losses: 0,
        }
    }

    pub fn new_from_all_games(games_stats: Vec<Stats<GoalieStats>>) -> Self {
        let games = &games_stats[0];
        let res = games.splits.iter().fold(Self::new(), |acc, rhs| {
            acc + &rhs.stat
        });

        res
    }
}
