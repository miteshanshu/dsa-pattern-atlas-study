package atlas.athistory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 1656. Design an Ordered Stream: values arrive out of order and are handed out
 * in order, so a pointer marks the next value the stream owes and a map holds
 * the ones that arrived early until the pointer reaches them.
 */
public final class Q1656 {
    private final Map<Integer, String> waiting = new HashMap<>();
    private final int capacity;
    private int next = 1;

    public Q1656(int n) {
        capacity = n;
    }

    public Q1656() {
        this(0);
    }

    public int capacity() {
        return capacity;
    }

    public List<String> insert(int idKey, String value) {
        waiting.put(idKey, value);
        List<String> out = new ArrayList<>();
        while (waiting.containsKey(next)) {
            out.add(waiting.remove(next));
            next++;
        }
        return out;
    }
}
