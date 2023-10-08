use reqwest::header::TE;
use sqlite::State;
use std::collections::HashMap;

use chrono::Datelike;
use rustypool::nhl_api::team::TeamIds;
use rustypool::nhl_api::NhlApiHandler;
use rustypool::nhl_player::PlayerId;

fn main() {
    let connection = sqlite::open(":nhl_db:").unwrap();

    //     INSERT INTO players VALUES (8471679, 'Carey Price', 'G');
    let query = "
        CREATE TABLE IF NOT EXISTS players (id INTEGER UNIQUE, name TEXT, position TEXT);
    ";
    connection.execute(query).unwrap();

    let query = "SELECT * FROM players";

    let mut statement = connection.prepare(query).unwrap();
    let mut found_players = HashMap::new();

    while let Ok(State::Row) = statement.next() {
        let id = statement.read::<i64, _>("id").unwrap();
        found_players.insert(id as u32, true);
    }

    println!("{:?}", found_players);

    let mut nhl_handler = NhlApiHandler::new();

    let year = chrono::Utc::now().year();
    let teams = NhlApiHandler::get_all_team_ids();
    for current_team in teams {
        println!("{:?}", current_team);
        let mut max_year_back = 10;
        if current_team == TeamIds::GoldenKnights {
            max_year_back = 6;
        }
        if current_team == TeamIds::Kraken {
            max_year_back = 3;
        }
        for i in 0..max_year_back {
            let i_year = year - i;
            let season_string = format!("{}{}", i_year, i_year + 1);
            println!("{}", season_string);
            let roster =
                nhl_handler.get_team_roster(current_team.clone(), Some(season_string.clone()));
            if let Some(players) = roster {
                for player in players {
                    if !found_players.contains_key(&player.info.id) {
                        let player_details = nhl_handler
                            .get_player_info(player.info.id, Some(season_string.clone()));
                        if let Some(player_details_more) = player_details {
                            if player_details_more.active {
                                found_players.insert(player.info.id, player_details_more.active);
                                let query = format!(
                                    "INSERT INTO players VALUES ({}, \"{}\", '{}');",
                                    player.info.id, player.info.name, player.position.code
                                );
                                // println!("{}", query);
                                connection.execute(query).unwrap();
                            }
                        } else {
                            println!("couldnt get player details");
                        }
                    }
                }
            } else {
                println!("couldnt get roster");
            }
        }
    }
}
