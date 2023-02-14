package random.cool.poolapp.pool

object PoolerHelper {
    fun getPoolerDataFileName(id: PoolerIds?): String {
        when (id) {
            PoolerIds.VINCE_GAUTHIER -> return "vincent.json"
            PoolerIds.CHUCK_SILVER -> return "chuck.json"
            PoolerIds.MICK_MALLET -> return "mick.json"
            PoolerIds.JULIEN_MAILLOUX -> return "mailloux.json"
            PoolerIds.FRED_GALLANT -> return "fred.json"
            PoolerIds.PAWN_THE_GOD -> return "pawn.json"
            PoolerIds.DJO_HEB -> return "djo.json"
            PoolerIds.PHIL_LAGUE -> return "lague.json"
            PoolerIds.GABI -> return "gabi.json"
            PoolerIds.JO_ROCHON -> return "jo.json"
            PoolerIds.JULIEN_BEAUDRY -> return "beaudry.json"
            PoolerIds.HUGO_DESHAIES -> return "hugo.json"
            PoolerIds.TOP_CANADA -> return "top.json"
            else -> return ""
        }
    }

    @JvmStatic
    fun getPoolerName(id: PoolerIds?): String {
        when (id) {
            PoolerIds.VINCE_GAUTHIER -> return "Vincent Gauthier"
            PoolerIds.CHUCK_SILVER -> return "Chuck Silver"
            PoolerIds.MICK_MALLET -> return "Michael Mallet"
            PoolerIds.JULIEN_MAILLOUX -> return "Julien Mailloux"
            PoolerIds.FRED_GALLANT -> return "Freddy Gallant"
            PoolerIds.PAWN_THE_GOD -> return "Etienne Tremblay"
            PoolerIds.DJO_HEB -> return "Djo Heb"
            PoolerIds.PHIL_LAGUE -> return "Philip Lague"
            PoolerIds.GABI -> return "Gabi Vigeant"
            PoolerIds.JO_ROCHON -> return "Jonathan Rochon"
            PoolerIds.JULIEN_BEAUDRY -> return "Julien Beaudry"
            PoolerIds.HUGO_DESHAIES -> return "Hugo Deshaies"
            PoolerIds.TOP_CANADA -> return "Dave Viens"
            else -> return ""
        }
        return ""
    }
}