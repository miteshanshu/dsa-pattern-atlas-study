package atlas.combbound;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 728 Self Dividing Numbers: every number in a range that each of its own digits divides,
 * with no zero digit. The range is walked once and a number is dropped the moment one of its digits
 * fails, which is the same stop early rule as the row's search.
 */
public final class SelfDividing {
    /** The largest right end the walk accepts. */
    public static final int MAX_RIGHT = 10_000;

    private SelfDividing() { }

    /** Every self dividing number between left and right, both ends included. */
    public static List<Integer> selfDividingNumbers(int left, int right) {
        if (left < 1 || right < left || right > MAX_RIGHT) {
            throw new IllegalArgumentException("the range must satisfy 1 <= left <= right <= " + MAX_RIGHT);
        }
        List<Integer> out = new ArrayList<>();
        for (int value = left; value <= right; value++) {
            if (dividesItself(value)) {
                out.add(value);
            }
        }
        return out;
    }

    /** The number of numbers the walk looked at, which is the width of the range. */
    public static int inspected(int left, int right) {
        return right - left + 1;
    }

    private static boolean dividesItself(int value) {
        int rest = value;
        while (rest > 0) {
            int digit = rest % 10;
            if (digit == 0 || value % digit != 0) {
                return false;
            }
            rest /= 10;
        }
        return true;
    }
}
