package random.cool.poolapp.pool;

public class PoolerHelper {
    public static String getPoolerDataFileName(PoolerIds id) {
        switch (id) {
            case VINCE_GAUTHIER:
                return "vincent.json";
            case CHUCK_SILVER:
                return "chuck.json";
            case MICK_MALLET:
                return "mick.json";
            case JULIEN_MAILLOUX:
                return "mailloux.json";
            case FRED_GALLANT:
                return "fred.json";
            case PAWN_THE_GOD:
                return "pawn.json";
            case DJO_HEB:
                return "djo.json";
            case PHIL_LAGUE:
                return "lague.json";
            case GABI:
                return "gabi.json";
            case JO_ROCHON:
                return "jo.json";
            case JULIEN_BEAUDRY:
                return "beaudry.json";
            case HUGO_DESHAIES:
                return "hugo.json";
            case TOP_CANADA:
                return "top.json";
        }
        return "";
    }

    public static String getPoolerName(PoolerIds id) {
        switch (id) {
            case VINCE_GAUTHIER:
                return "Vincent Gauthier";
            case CHUCK_SILVER:
                return "Chuck Silver";
            case MICK_MALLET:
                return "Michael Mallet";
            case JULIEN_MAILLOUX:
                return "Julien Mailloux";
            case FRED_GALLANT:
                return "Freddy Gallant";
            case PAWN_THE_GOD:
                return "Etienne Tremblay";
            case DJO_HEB:
                return "Djo Heb";
            case PHIL_LAGUE:
                return "Philip Lague";
            case GABI:
                return "Gabi Vigeant";
            case JO_ROCHON:
                return "Jonathan Rochon";
            case JULIEN_BEAUDRY:
                return "Julien Beaudry";
            case HUGO_DESHAIES:
                return "Hugo Deshaies";
            case TOP_CANADA:
                return "Dave Viens";
        }
        return "";
    }
}
