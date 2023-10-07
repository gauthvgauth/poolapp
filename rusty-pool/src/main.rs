use rustypool::nhl_api::NhlApiHandler;



fn main() {
    let mut nhl_handler = NhlApiHandler::new();

    let gretzky_stats = nhl_handler.get_player_stats(8447400, Some("19851986".to_string()));

    println!("{}", gretzky_stats.unwrap().goals);

    // TODO: implement sqlite
    // TODO: loop through teams and year, build a DB of what players have played in the past ~5 years, double check that they arent retired

}
