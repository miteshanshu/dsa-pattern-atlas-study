package atlas.sudoku;

import java.util.ArrayList;
import java.util.List;

/**
 * Numbers With Same Consecutive Differences (LeetCode 967): every number of length n whose
 * neighbouring digits differ by k, with no leading zero.
 */
public final class ConsecutiveDigits {
    private ConsecutiveDigits() { }

    public static int[] numsSameConsecDiff(int n, int k) {
        if (n < 1) {
            throw new IllegalArgumentException("the length must be at least one");
        }
        if (k < 0 || k > 9) {
            throw new IllegalArgumentException("the difference must be from zero to nine");
        }
        List<Integer> found = new ArrayList<>();
        for (int first = 1; first <= 9; first++) {
            build(found, first, n - 1, k);
        }
        java.util.Collections.sort(found);
        int[] out = new int[found.size()];
        for (int index = 0; index < out.length; index++) {
            out[index] = found.get(index);
        }
        return out;
    }

    private static void build(List<Integer> found, long value, int left, int k) {
        if (left == 0) {
            found.add((int) value);
            return;
        }
        int last = (int) (value % 10);
        int up = last + k;
        int down = last - k;
        if (up <= 9) {
            build(found, value * 10 + up, left - 1, k);
        }
        if (down >= 0 && down != up) {
            build(found, value * 10 + down, left - 1, k);
        }
    }
}
