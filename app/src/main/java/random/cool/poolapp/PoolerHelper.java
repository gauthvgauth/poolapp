package random.cool.poolapp;

public class PoolerHelper {
    public static String getPoolerDataFileName(Poolers id) {
        switch (id) {
            case VINCE_GAUTHIER:
                return "vincent.json";
        }
        return "";
    }
}
