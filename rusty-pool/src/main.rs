use std::collections::HashMap;

use rustypool::nhl_api::NhlApiHandler;
use rustypool::nhl_player::PlayerId;
use chrono::Datelike;

fn main() {
    let mut nhl_handler = NhlApiHandler::new();

    let year = chrono::Utc::now().year();
    // TODO: implement sqlite
    // TODO: loop through teams and year, build a DB of what players have played in the past ~5 years, double check that they arent retired
    let mut dict = HashMap::new();
    for i in 0..5 {
        let i_year = year - i;
        let season_string = format!("{}{}", i_year, i_year + 1);
        println!("{}", season_string);
        let roster = nhl_handler.get_team_roster(rustypool::nhl_api::team::TeamIds::Canadiens, Some(season_string.clone()));
        if let Some(players) = roster {
            for player in players {
                if !dict.contains_key(&player.info.id) {
                    let player_details = nhl_handler.get_player_info(player.info.id, Some(season_string.clone()));
                    if let Some(player_details_more) = player_details {
                        if player_details_more.active {
                            println!("{} ({}) is active", player.info.name, player.info.id);
                            dict.insert(player.info.id, player_details_more.active);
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
