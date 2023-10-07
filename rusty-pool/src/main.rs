use rustypool::nhl_api::NhlApiHandler;



fn main() {
    let mut nhl_handler = NhlApiHandler::new();

    let gretzky_stats = nhl_handler.get_player_stats(8447400, Some("19851986".to_string()));

    println!("{}", gretzky_stats.unwrap().goals);
}
