import java.util.ArrayList;
import java.util.List;

/**
 * Template: the same bounded choice, with the bounds that stop a branch before it is entered.
 * Two sums decide it. The smallest sum that the open slots can still reach is the next value plus
 * the values after it, and if that already passes n the branch and every later value are dead. The
 * largest sum the open slots can reach is the top values up to 9, and if that falls short of n no
 * choice from here can finish.
 */
public final class PruningTemplate {
    /** The largest number of numbers an answer may hold. */
    public static final int MAX_K = 9;
    /** The largest target the search accepts. */
    public static final int MAX_N = 45;

    private PruningTemplate() { }

    /** Every set of exactly k different numbers from 1 to 9 that adds up to n. */
    public static List<List<Integer>> all(int k, int n) {
        if (k < 1 || k > MAX_K || n < 1 || n > MAX_N) {
            throw new IllegalArgumentException("k must be between 1 and 9 and n between 1 and 45");
        }
        List<List<Integer>> out = new ArrayList<>();
        walk(k, n, 1, new ArrayList<>(), out);
        return out;
    }

    /** The number of such sets, counted with the same bounds and without building an answer. */
    public static long count(int k, int n) {
        if (k < 1 || k > MAX_K || n < 1 || n > MAX_N) {
            throw new IllegalArgumentException("k must be between 1 and 9 and n between 1 and 45");
        }
        return count(k, n, 1, 0);
    }

    /** The smallest sum that the open slots can reach when the smallest allowed value is from. */
    static int smallestSum(int from, int slots) {
        return slots * from + slots * (slots - 1) / 2;
    }

    /** The largest sum that the open slots can reach when no value may pass 9. */
    static int largestSum(int slots) {
        return slots * MAX_K - slots * (slots - 1) / 2;
    }

    private static void walk(int k, int n, int from, List<Integer> current, List<List<Integer>> out) {
        int slots = k - current.size();
        if (slots == 0) {
            if (n == 0) {
                out.add(new ArrayList<>(current));
            }
            return;
        }
        if (from > MAX_K || smallestSum(from, slots) > n || largestSum(slots) < n) {
            return;
        }
        for (int value = from; value <= MAX_K; value++) {
            if (value > n || smallestSum(value, slots) > n) {
                break;
            }
            current.add(value);
            walk(k, n - value, value + 1, current, out);
            current.remove(current.size() - 1);
        }
    }

    private static long count(int k, int n, int from, int used) {
        int slots = k - used;
        if (slots == 0) {
            return n == 0 ? 1 : 0;
        }
        if (from > MAX_K || smallestSum(from, slots) > n || largestSum(slots) < n) {
            return 0;
        }
        long total = 0;
        for (int value = from; value <= MAX_K; value++) {
            if (value > n || smallestSum(value, slots) > n) {
                break;
            }
            total += count(k, n - value, value + 1, used + 1);
        }
        return total;
    }
}
