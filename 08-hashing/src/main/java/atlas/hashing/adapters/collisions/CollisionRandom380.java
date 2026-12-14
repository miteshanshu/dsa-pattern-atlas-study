package atlas.hashing.adapters.collisions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class CollisionRandom380 {
    private final ArrayList<Integer> values = new ArrayList<>();
    private final Map<Integer, Integer> positions = new HashMap<>();
    public CollisionRandom380() { }
    public boolean insert(int val) {
        if (positions.containsKey(val)) return false;
        positions.put(val, values.size());
        values.add(val);
        return true;
    }
    public boolean remove(int val) {
        Integer index = positions.remove(val);
        if (index == null) return false;
        int last = values.remove(values.size() - 1);
        if (index < values.size()) {
            values.set(index, last);
            positions.put(last, index);
        }
        return true;
    }
    public int getRandom() {
        return values.get(ThreadLocalRandom.current().nextInt(values.size()));
    }
}
