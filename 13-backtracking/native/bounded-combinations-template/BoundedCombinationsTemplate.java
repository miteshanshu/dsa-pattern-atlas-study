import java.util.ArrayList;
import java.util.List;

/**
 * Template: choose exactly k different numbers from 1 to 9 that add up to n.
 * The next number is always larger than the one before, which is what keeps every answer once, and
 * the number of slots left is the bound that stops a branch: a branch that runs out of numbers
 * before the slots are filled cannot be an answer.
 */
public final class BoundedCombinationsTemplate {
    /** The largest number of numbers an answer may hold. */
    public static final int MAX_K = 9;
    /** The largest target the search accepts. */
    public static final int MAX_N = 45;

    private BoundedCombinationsTemplate() { }

    /** Every set of exactly k different numbers from 1 to 9 that adds up to n. */
    public static List<List<Integer>> all(int k, int n) {
        if (k < 1 || k > MAX_K || n < 1 || n > MAX_N) {
            throw new IllegalArgumentException("k must be between 1 and 9 and n between 1 and 45");
        }
        List<List<Integer>> out = new ArrayList<>();
        walk(k, n, 1, new ArrayList<>(), out);
        return out;
    }

    /** The number of such sets, counted without building any of them. */
    public static long count(int k, int n) {
        if (k < 1 || k > MAX_K || n < 1 || n > MAX_N) {
            throw new IllegalArgumentException("k must be between 1 and 9 and n between 1 and 45");
        }
        return count(k, n, 1, 0);
    }

    private static void walk(int k, int n, int from, List<Integer> current, List<List<Integer>> out) {
        int slots = k - current.size();
        if (slots == 0) {
            if (n == 0) {
                out.add(new ArrayList<>(current));
            }
            return;
        }
        for (int value = from; value <= MAX_K; value++) {
            if (value > n) {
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
        long total = 0;
        for (int value = from; value <= MAX_K; value++) {
            if (value > n) {
                break;
            }
            total += count(k, n - value, value + 1, used + 1);
        }
        return total;
    }
}
