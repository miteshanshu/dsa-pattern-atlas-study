package atlas.assign;

import java.util.Arrays;
import java.util.TreeMap;

/**
 * Binary search over a count whose test is a greedy assignment: the strongest
 * workers take the hardest of the chosen tasks, and a booster is spent only
 * when a worker cannot cover a task without one.
 */
public final class Assign {

    private Assign() {
    }

    /** The most tasks that can be covered with the given boosters. */
    public static int maxCovered(int[] workers, int[] tasks, int boosters,
            int boost) {
        if (workers == null || tasks == null) {
            throw new IllegalArgumentException("workers and tasks are required");
        }
        if (boosters < 0 || boost < 0) {
            throw new IllegalArgumentException("a negative booster or boost");
        }
        int[] w = workers.clone();
        int[] t = tasks.clone();
        Arrays.sort(w);
        Arrays.sort(t);
        int low = 0;
        int high = Math.min(w.length, t.length);
        while (low < high) {
            int middle = (low + high + 1) / 2;
            if (covers(w, t, middle, boosters, boost)) {
                low = middle;
            } else {
                high = middle - 1;
            }
        }
        return low;
    }

    /**
     * Whether the {@code count} easiest tasks can be covered by that many of
     * the strongest workers, each with at most one booster.
     */
    static boolean covers(int[] w, int[] t, int count, int boosters,
            int boost) {
        if (count == 0) {
            return true;
        }
        TreeMap<Integer, Integer> pool = new TreeMap<>();
        for (int i = w.length - count; i < w.length; i++) {
            pool.merge(w[i], 1, Integer::sum);
        }
        int left = boosters;
        for (int i = count - 1; i >= 0; i--) {
            int need = t[i];
            int strongest = pool.lastKey();
            if (strongest >= need) {
                take(pool, strongest);
                continue;
            }
            if (left == 0) {
                return false;
            }
            Integer fit = pool.ceilingKey(need - boost);
            if (fit == null) {
                return false;
            }
            left--;
            take(pool, fit);
        }
        return true;
    }

    private static void take(TreeMap<Integer, Integer> pool, int key) {
        int held = pool.get(key);
        if (held == 1) {
            pool.remove(key);
        } else {
            pool.put(key, held - 1);
        }
    }
}
