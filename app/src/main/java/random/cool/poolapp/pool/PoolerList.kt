package random.cool.poolapp.pool

class PoolerList : ArrayList<PoolerData> {
    constructor() : super() {}
    constructor(data: Collection<PoolerData?>?) : super(data) {}

    override fun add(toAdd: PoolerData): Boolean {
        var i: Int
        i = 0
        while (i < size) {
            if (toAdd.totalPoolPoints > get(i).totalPoolPoints) {
                break
            }
            i++
        }
        add(i, toAdd)
        return true
    }

    operator fun get(id: PoolerIds): PoolerData? {
        // TODO: probably a way to have a map here, but I suck
        for (i in 0 until size) {
            if (get(i).id == id) {
                return get(i)
            }
        }
        return null
    }
}