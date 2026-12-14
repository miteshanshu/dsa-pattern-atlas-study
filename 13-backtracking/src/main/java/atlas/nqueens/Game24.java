package atlas.nqueens;

import java.util.ArrayList;
import java.util.List;

/**
 * 24 Game (LeetCode 679): four cards, the four operations and any brackets, and the question is
 * whether the value 24 can be reached. Every expression combines two numbers at a time, so the
 * search picks a pair, replaces it with the result of one operation, and repeats on three numbers,
 * two numbers and one. The test of 24 is a comparison with a small tolerance, because division of
 * doubles is not exact.
 */
public final class Game24 {
    /** How close a value must be to 24 to count as 24. */
    public static final double EPSILON = 1e-6;

    private Game24() { }

    /** True when some bracketing of the four cards with the four operations makes 24. */
    public static boolean judgePoint24(int[] cards) {
        if (cards == null || cards.length != 4) {
            throw new IllegalArgumentException("exactly four cards are needed");
        }
        List<Double> values = new ArrayList<>(4);
        for (int card : cards) {
            values.add((double) card);
        }
        return reachable(values);
    }

    private static boolean reachable(List<Double> values) {
        if (values.size() == 1) {
            return Math.abs(values.get(0) - 24.0) < EPSILON;
        }
        for (int one = 0; one < values.size(); one++) {
            for (int other = one + 1; other < values.size(); other++) {
                List<Double> rest = new ArrayList<>(values.size() - 1);
                for (int index = 0; index < values.size(); index++) {
                    if (index != one && index != other) {
                        rest.add(values.get(index));
                    }
                }
                double first = values.get(one);
                double second = values.get(other);
                for (double candidate : combine(first, second)) {
                    rest.add(candidate);
                    if (reachable(rest)) {
                        return true;
                    }
                    rest.remove(rest.size() - 1);
                }
            }
        }
        return false;
    }

    private static double[] combine(double first, double second) {
        return new double[] {first + second, first - second, second - first, first * second,
            second == 0 ? Double.NaN : first / second, first == 0 ? Double.NaN : second / first};
    }
}
