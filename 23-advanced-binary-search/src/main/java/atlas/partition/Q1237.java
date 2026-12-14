package atlas.partition;

import java.util.ArrayList;
import java.util.List;

/** Find Positive Integer Solution: the hidden function rises in both arguments, so one is searched. */
public final class Q1237 {

    /** The callable the judge supplies; this package defines it so the row can be tested. */
    public interface CustomFunction {
        long f(long x, long y);
    }

    private static final int LIMIT = 1000;

    private Q1237() {
    }

    public static List<List<Integer>> findSolution(CustomFunction function, int z) {
        List<List<Integer>> pairs = new ArrayList<>();
        for (int x = 1; x <= LIMIT; x++) {
            int y = solveFor(x, function, z);
            if (y != -1) {
                pairs.add(List.of(x, y));
            }
        }
        return pairs;
    }

    /** The y that makes the function equal z for this x, or -1 when there is none. */
    static int solveFor(int x, CustomFunction function, int z) {
        int low = 1;
        int high = LIMIT;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            long value = function.f(x, mid);
            if (value == z) {
                return mid;
            }
            if (value < z) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}
