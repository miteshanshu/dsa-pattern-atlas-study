package atlas.lrucache;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The answers a cache has to give, read from a library map that keeps its own access order,
 * so the reference shares no code with the three routes.
 */
public final class LruOracle {
    private LruOracle() {
    }

    /** Runs the operation script through a least recently used map and returns one answer per read. */
    public static int[] answers(int capacity, int[][] ops) {
        Map<Integer, Integer> model = new LinkedHashMap<>(capacity, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
                return size() > capacity;
            }
        };
        List<Integer> answers = new ArrayList<>();
        for (int[] op : ops) {
            if (op[0] == 0) {
                Integer value = model.get(op[1]);
                answers.add(value == null ? -1 : value);
            } else {
                model.put(op[1], op[2]);
            }
        }
        return answers.stream().mapToInt(Integer::intValue).toArray();
    }

    /** The keys a least recently used map holds in recency order after the script, most recent first. */
    public static List<Integer> keys(int capacity, int[][] ops) {
        Map<Integer, Integer> model = new LinkedHashMap<>(capacity, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
                return size() > capacity;
            }
        };
        for (int[] op : ops) {
            if (op[0] == 0) {
                model.get(op[1]);
            } else {
                model.put(op[1], op[2]);
            }
        }
        List<Integer> keys = new ArrayList<>(model.keySet());
        java.util.Collections.reverse(keys);
        return keys;
    }
}
