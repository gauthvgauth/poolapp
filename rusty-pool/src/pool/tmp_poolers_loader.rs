use super::{PoolSettings, Pooler};
use crate::{nhl_api::stats::{GoalieStats, PlayerStats}, nhl_player::{Player, PlayerInfo, Goalie}};

// TODO: Eventually, all of these would be loaded from some kind of database

pub fn get_settings() -> PoolSettings {
    let mut goalie = GoalieStats::new();
    goalie.wins = 3;
    goalie.shutouts = 2;

    let mut offense = PlayerStats::new();
    offense.goals = 1;
    offense.assists = 1;
    offense.hat_tricks = 2;
    let mut defense = PlayerStats::new();
    defense.goals = 1;
    defense.assists = 1;
    defense.hat_tricks = 2;

    PoolSettings {
        goalie_modifiers: goalie,
        offense_modifiers: offense,
        defense_modifiers: defense,
    }
}

pub fn get_poolers() -> Vec<Pooler> {
    let mut ret = Vec::new();

    let mut offense = Vec::new();
    let mut defense = Vec::new();
    let mut goalies = Vec::new();


    //beaudry
    offense.push(Player::new(PlayerInfo::new(8481557, "MATT BOLDY".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8478483, "MITCHELL MARNER".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8482116, "TIM STÜTZLE".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477500, "BO HORVAT".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8480027, "JASON ROBERTSON".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8474141, "PATRICK KANE".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8478420, "MIKKO RANTANEN".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8482093, "SETH JARVIS".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8479420, "TAGE THOMPSON".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8480208, "DRAKE BATHERSON".to_owned())));

    defense.push(Player::new(PlayerInfo::new(8480036, "MIRO HEISKANEN".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8476875, "MIKE MATHESON".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8480865, "NOAH DOBSON".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8477504, "JOSH MORRISSEY".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8480803, "EVAN BOUCHARD".to_owned())));

    goalies.push(Goalie::new(PlayerInfo::new(8478009, "ILYA SOROKIN".to_owned())));
    goalies.push(Goalie::new(PlayerInfo::new(8477967, "THATCHER DEMKO".to_owned())));
    let curr_pooler = Pooler {
        name: "Julien Beaudry".to_owned(),
        pool_points: 0,
        offense: offense,
        defense: defense,
        goalies: goalies,
    };
    ret.push(curr_pooler);


    // chuck
    offense = Vec::new();
    defense = Vec::new();
    goalies = Vec::new();
    offense.push(Player::new(PlayerInfo::new(8473548, "PHIL KESSEL".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8471215, "EVGENI MALKIN".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8475170, "BRAYDEN SCHENN".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8479339, "PATRIK LAINE".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8475786, "ZACH HYMAN".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477934, "LEON DRAISAITL".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8475172, "NAZEM KADRI".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8475726, "TYLER TOFFOLI".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8478403, "JACK EICHEL".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8480012, "ELIAS PETTERSSON".to_owned())));

    defense.push(Player::new(PlayerInfo::new(8476462, "DOUGIE HAMILTON".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8479323, "ADAM FOX".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8479345, "JAKOB CHYCHRUN".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8473507, "JEFF PETRY".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8478500, "IVAN PROVOROV".to_owned())));

    goalies.push(Goalie::new(PlayerInfo::new(8475789, "JACK CAMPBELL".to_owned())));
    goalies.push(Goalie::new(PlayerInfo::new(8478048, "IGOR SHESTERKIN".to_owned())));
    let curr_pooler = Pooler {
        name: "Chuck Silver".to_owned(),
        pool_points: 0,
        offense: offense,
        defense: defense,
        goalies: goalies,
    };
    ret.push(curr_pooler);


    // djo
    offense = Vec::new();
    defense = Vec::new();
    goalies = Vec::new();
    offense.push(Player::new(PlayerInfo::new(8473512, "CLAUDE GIROUX".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8475168, "MATT DUCHENE".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8475791, "TAYLOR HALL".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8471675, "SIDNEY CROSBY".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8473449, "KYLE OKPOSO".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8475798, "MIKAEL GRANLUND".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8475793, "RYAN JOHANSEN".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477939, "WILLIAM NYLANDER".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8471685, "ANZE KOPITAR".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8474053, "LOGAN COUTURE".to_owned())));

    defense.push(Player::new(PlayerInfo::new(8475171, "OLIVER EKMAN-LARSSON".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8474565, "ALEX PIETRANGELO".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8470966, "MARK GIORDANO".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8475753, "JUSTIN FAULK".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8474600, "ROMAN JOSI".to_owned())));

    goalies.push(Goalie::new(PlayerInfo::new(8477968, "ALEX NEDELJKOVIC".to_owned())));
    goalies.push(Goalie::new(PlayerInfo::new(8471734, "JONATHAN QUICK".to_owned())));
    let curr_pooler = Pooler {
        name: "Djo Heb".to_owned(),
        pool_points: 0,
        offense: offense,
        defense: defense,
        goalies: goalies,
    };
    ret.push(curr_pooler);
    //fred
    offense = Vec::new();
    defense = Vec::new();
    goalies = Vec::new();
    offense.push(Player::new(PlayerInfo::new(8475158, "RYAN O'REILLY".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8475184, "CHRIS KREIDER".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8478472, "MATHIEU JOSEPH".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8480801, "BRADY TKACHUK".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477942, "KEVIN FIALA".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477404, "JAKE GUENTZEL".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8478402, "CONNOR MCDAVID".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477960, "ADRIAN KEMPE".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8475913, "MARK STONE".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8476461, "SEAN COUTURIER".to_owned())));

    defense.push(Player::new(PlayerInfo::new(8478038, "DEVON TOEWS".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8476853, "MORGAN RIELLY".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8476869, "BRADY SKJEI".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8474590, "JOHN CARLSON".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8479398, "SAMUEL GIRARD".to_owned())));

    goalies.push(Goalie::new(PlayerInfo::new(8470594, "MARC-ANDRE FLEURY".to_owned())));
    goalies.push(Goalie::new(PlayerInfo::new(8476341, "ANTON FORSBERG".to_owned())));
    let curr_pooler = Pooler {
        name: "Freddy Gallant".to_owned(),
        pool_points: 0,
        offense: offense,
        defense: defense,
        goalies: goalies,
    };
    ret.push(curr_pooler);
    //gabi
    offense = Vec::new();
    defense = Vec::new();
    goalies = Vec::new();
    offense.push(Player::new(PlayerInfo::new(8476882, "TEUVO TERAVAINEN".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477501, "VALERI NICHUSHKIN".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477476, "ARTTURI LEHKONEN".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8478975, "MASON MARCHMENT".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8479385, "JORDAN KYROU".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8476456, "JONATHAN HUBERDEAU".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8476453, "NIKITA KUCHEROV".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8483524, "SHANE WRIGHT".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8475754, "BROCK NELSON".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8480002, "NICO HISCHIER".to_owned())));

    defense.push(Player::new(PlayerInfo::new(8474578, "ERIK KARLSSON".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8478430, "OLIVER KYLINGTON".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8477498, "DARNELL NURSE".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8475197, "TYSON BARRIE".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8474716, "JARED SPURGEON".to_owned())));

    goalies.push(Goalie::new(PlayerInfo::new(8476945, "CONNOR HELLEBUYCK".to_owned())));
    goalies.push(Goalie::new(PlayerInfo::new(8480280, "JEREMY SWAYMAN".to_owned())));
    let curr_pooler = Pooler {
        name: "Gabi Vigeant".to_owned(),
        pool_points: 0,
        offense: offense,
        defense: defense,
        goalies: goalies,
    };
    ret.push(curr_pooler);
    //hugo
    offense = Vec::new();
    defense = Vec::new();
    goalies = Vec::new();
    offense.push(Player::new(PlayerInfo::new(8477444, "ANDRE BURAKOVSKY".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8481540, "COLE CAUFIELD".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477429, "ANDREW COPP".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8478427, "SEBASTIAN AHO".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8482109, "ALEXIS LAFRENIÈRE".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8476292, "ONDREJ PALAT".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8474102, "DAVID PERRON".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8475744, "EVGENY KUZNETSOV".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8476459, "MIKA ZIBANEJAD".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8470794, "JOE PAVELSKI".to_owned())));

    defense.push(Player::new(PlayerInfo::new(8476885, "JACOB TROUBA".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8475764, "CAM FOWLER".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8476958, "JACCOB SLAVIN".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8480069, "CALE MAKAR".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8479325, "CHARLIE MCAVOY".to_owned())));

    goalies.push(Goalie::new(PlayerInfo::new(8475311, "DARCY KUEMPER".to_owned())));
    goalies.push(Goalie::new(PlayerInfo::new(8476412, "JORDAN BINNINGTON".to_owned())));
    let curr_pooler = Pooler {
        name: "Hugo Deshaies".to_owned(),
        pool_points: 0,
        offense: offense,
        defense: defense,
        goalies: goalies,
    };
    ret.push(curr_pooler);
    //joroch
    offense = Vec::new();
    defense = Vec::new();
    goalies = Vec::new();
    offense.push(Player::new(PlayerInfo::new(8471218, "BLAKE WHEELER".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8482078, "LUCAS RAYMOND".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8479407, "JESPER BRATT".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8475692, "MATS ZUCCARELLO".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477964, "IVAN BARBASHEV".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8480023, "ROBERT THOMAS".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8478873, "TROY TERRY".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8479314, "MATTHEW TKACHUK".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8482665, "MATTY BENIERS".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8478550, "ARTEMI PANARIN".to_owned())));

    defense.push(Player::new(PlayerInfo::new(8476923, "DAMON SEVERSON".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8482142, "JAMIE DRYSDALE".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8476906, "SHAYNE GOSTISBEHERE".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8480839, "RASMUS DAHLIN".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8477447, "SHEA THEODORE".to_owned())));

    goalies.push(Goalie::new(PlayerInfo::new(8478007, "ELVIS MERZLIKINS".to_owned())));
    goalies.push(Goalie::new(PlayerInfo::new(8477465, "TRISTAN JARRY".to_owned())));
    let curr_pooler = Pooler {
        name: "Jonathan Rochon".to_owned(),
        pool_points: 0,
        offense: offense,
        defense: defense,
        goalies: goalies,
    };
    ret.push(curr_pooler);
    //lague
    offense = Vec::new();
    defense = Vec::new();
    goalies = Vec::new();
    offense.push(Player::new(PlayerInfo::new(8476826, "YANNI GOURDE".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8476479, "PHILLIP DANAULT".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8476460, "MARK SCHEIFELE".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8475794, "TYLER SEGUIN".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8474564, "STEVEN STAMKOS".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8475765, "VLADIMIR TARASENKO".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8476458, "RYAN STROME".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8471214, "ALEX OVECHKIN".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8476539, "JONATHAN MARCHESSAULT".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8476432, "BOONE JENNER".to_owned())));

    defense.push(Player::new(PlayerInfo::new(8475167, "VICTOR HEDMAN".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8474563, "DREW DOUGHTY".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8477495, "SETH JONES".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8476854, "HAMPUS LINDHOLM".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8475200, "DMITRY ORLOV".to_owned())));

    goalies.push(Goalie::new(PlayerInfo::new(8475683, "SERGEI BOBROVSKY".to_owned())));
    goalies.push(Goalie::new(PlayerInfo::new(8478492, "ILYA SAMSONOV".to_owned())));
    let curr_pooler = Pooler {
        name: "Philip Lague".to_owned(),
        pool_points: 0,
        offense: offense,
        defense: defense,
        goalies: goalies,
    };
    ret.push(curr_pooler);
    //mailloux
    offense = Vec::new();
    defense = Vec::new();
    goalies = Vec::new();
    offense.push(Player::new(PlayerInfo::new(8479318, "AUSTON MATTHEWS".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8478439, "TRAVIS KONECNY".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477944, "JAKUB VRANA".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8478445, "MATHEW BARZAL".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477956, "DAVID PASTRNAK".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8480018, "NICK SUZUKI".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8481533, "TREVOR ZEGRAS".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8476881, "TOMAS HERTL".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8478398, "KYLE CONNOR".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477015, "CONNOR BROWN".to_owned())));

    defense.push(Player::new(PlayerInfo::new(8478460, "ZACH WERENSKI".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8478882, "VLADISLAV GAVRIKOV".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8476792, "TOREY KRUG".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8478469, "THOMAS CHABOT".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8481542, "MORITZ SEIDER".to_owned())));

    goalies.push(Goalie::new(PlayerInfo::new(8479394, "CARTER HART".to_owned())));
    goalies.push(Goalie::new(PlayerInfo::new(8475831, "PHILIPP GRUBAUER".to_owned())));
    let curr_pooler = Pooler {
        name: "Julien Mailloux".to_owned(),
        pool_points: 0,
        offense: offense,
        defense: defense,
        goalies: goalies,
    };
    ret.push(curr_pooler);
    //mick
    offense = Vec::new();
    defense = Vec::new();
    goalies = Vec::new();
    offense.push(Player::new(PlayerInfo::new(8477946, "DYLAN LARKIN".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8476905, "CHANDLER STEPHENSON".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8476468, "J.T. MILLER".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8475166, "JOHN TAVARES".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477451, "RYAN HARTMAN".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8473986, "ALEX KILLORN".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8481559, "JACK HUGHES".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477479, "TYLER BERTUZZI".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477402, "PAVEL BUCHNEVICH".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477933, "SAM REINHART".to_owned())));

    defense.push(Player::new(PlayerInfo::new(8477986, "BRANDON MONTOUR".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8480871, "ADAM BOQVIST".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8476892, "COLTON PARAYKO".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8478055, "GUSTAV FORSLING".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8474031, "KEVIN SHATTENKIRK".to_owned())));

    goalies.push(Goalie::new(PlayerInfo::new(8474593, "JACOB MARKSTROM".to_owned())));
    goalies.push(Goalie::new(PlayerInfo::new(8476883, "ANDREI VASILEVSKIY".to_owned())));
    let curr_pooler = Pooler {
        name: "Michael Mallet".to_owned(),
        pool_points: 0,
        offense: offense,
        defense: defense,
        goalies: goalies,
    };
    ret.push(curr_pooler);
    //pawn
    offense = Vec::new();
    defense = Vec::new();
    goalies = Vec::new();
    offense.push(Player::new(PlayerInfo::new(8478233, "ANDREW MANGIAPANE".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477949, "ALEX TUCH".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8478864, "KIRILL KAPRIZOV".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477496, "ELIAS LINDHOLM".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8478414, "TIMO MEIER".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8476454, "RYAN NUGENT-HOPKINS".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477493, "ALEKSANDER BARKOV".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8478047, "MICHAEL BUNTING".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8475169, "EVANDER KANE".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8470638, "PATRICE BERGERON".to_owned())));

    defense.push(Player::new(PlayerInfo::new(8477346, "MACKENZIE WEEGAR".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8470613, "BRENT BURNS".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8480145, "NEAL PIONK".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8479425, "FILIP HRONEK".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8471724, "KRIS LETANG".to_owned())));

    goalies.push(Goalie::new(PlayerInfo::new(8480382, "ALEXANDAR GEORGIEV".to_owned())));
    goalies.push(Goalie::new(PlayerInfo::new(8477424, "JUUSE SAROS".to_owned())));
    let curr_pooler = Pooler {
        name: "Etienne Tremblay".to_owned(),
        pool_points: 0,
        offense: offense,
        defense: defense,
        goalies: goalies,
    };
    ret.push(curr_pooler);
    //top
    offense = Vec::new();
    defense = Vec::new();
    goalies = Vec::new();
    offense.push(Player::new(PlayerInfo::new(8476887, "FILIP FORSBERG".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8479343, "CLAYTON KELLER".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8478449, "ROOPE HINTZ".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8476455, "GABRIEL LANDESKOG".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477497, "SEAN MONAHAN".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8480064, "JOSH NORRIS".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8479337, "ALEX DEBRINCAT".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8479400, "PIERRE-LUC DUBOIS".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477951, "NICK SCHMALTZ".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8476346, "JOHNNY GAUDREAU".to_owned())));

    defense.push(Player::new(PlayerInfo::new(8477932, "AARON EKBLAD".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8478397, "RASMUS ANDERSSON".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8475906, "JOHN KLINGBERG".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8476856, "MATT DUMBA".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8478407, "VINCE DUNN".to_owned())));

    goalies.push(Goalie::new(PlayerInfo::new(8479979, "JAKE OETTINGER".to_owned())));
    goalies.push(Goalie::new(PlayerInfo::new(8476999, "LINUS ULLMARK".to_owned())));
    let curr_pooler = Pooler {
        name: "Dave Viens".to_owned(),
        pool_points: 0,
        offense: offense,
        defense: defense,
        goalies: goalies,
    };
    ret.push(curr_pooler);
    //vince
    offense = Vec::new();
    defense = Vec::new();
    goalies = Vec::new();
    offense.push(Player::new(PlayerInfo::new(8478010, "BRAYDEN POINT".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8475784, "JEFF SKINNER".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8474161, "JAKUB VORACEK".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477940, "NIKOLAJ EHLERS".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8475810, "BRYAN RUST".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8477492, "NATHAN MACKINNON".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8478444, "BROCK BOESER".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8476448, "WILLIAM KARLSSON".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8480830, "ANDREI SVECHNIKOV".to_owned())));
    offense.push(Player::new(PlayerInfo::new(8473419, "BRAD MARCHAND".to_owned())));

    defense.push(Player::new(PlayerInfo::new(8477950, "TONY DEANGELO".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8478396, "NOAH HANIFIN".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8480800, "QUINN HUGHES".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8475690, "CHRIS TANEV".to_owned())));
    defense.push(Player::new(PlayerInfo::new(8479410, "MIKHAIL SERGACHEV".to_owned())));

    goalies.push(Goalie::new(PlayerInfo::new(8478024, "VILLE HUSSO".to_owned())));
    goalies.push(Goalie::new(PlayerInfo::new(8475883, "FREDERIK ANDERSEN".to_owned())));
    let curr_pooler = Pooler {
        name: "Vincent Gauthier".to_owned(),
        pool_points: 0,
        offense: offense,
        defense: defense,
        goalies: goalies,
    };
    ret.push(curr_pooler);

    return ret;
}
