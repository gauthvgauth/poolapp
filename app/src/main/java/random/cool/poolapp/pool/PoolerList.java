package random.cool.poolapp.pool;

import java.util.ArrayList;
import java.util.Collection;

public class PoolerList extends ArrayList<PoolerData> {
    public PoolerList() {
        super();
    }
    public PoolerList (Collection<PoolerData> data) {
        super(data);
    }

    @Override
    public boolean add(PoolerData toAdd) {
        int i;
        for(i = 0; i < size(); i++) {
            if(toAdd.getTotalPoolPoints() > get(i).getTotalPoolPoints()) {
                break;
            }
        }
        add(i, toAdd);
        return true;
    }

    public PoolerData get(PoolerIds id) {
        // TODO: probably a way to have a map here, but I suck
        for(int i = 0; i < size(); i++) {
            if (get(i).getId() == id) {
                return get(i);
            }
        }
        return null;
    }
}
