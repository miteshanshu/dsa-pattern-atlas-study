package atlas.atsub;

import java.util.Arrays;

/** 473. Matchsticks to Square. */
public final class Q473 {

    private Q473() {
    }

    public static boolean makesquare(int[] matchsticks) {
        if (matchsticks == null) {
            throw new IllegalArgumentException("missing matchsticks");
        }
        if (matchsticks.length == 0) {
            throw new IllegalArgumentException("empty matchsticks");
        }
        int total = 0;
        for (int stick : matchsticks) {
            if (stick <= 0) {
                throw new IllegalArgumentException("not a length: " + stick);
            }
            total += stick;
        }
        if (total % 4 != 0) {
            return false;
        }
        int side = total / 4;
        int[] sorted = matchsticks.clone();
        Arrays.sort(sorted);
        for (int i = 0; i < sorted.length / 2; i++) {
            int swap = sorted[i];
            sorted[i] = sorted[sorted.length - 1 - i];
            sorted[sorted.length - 1 - i] = swap;
        }
        if (sorted[0] > side) {
            return false;
        }
        return place(sorted, 0, side, new int[4]);
    }

    private static boolean place(int[] sticks, int index, int side, int[] sides) {
        if (index == sticks.length) {
            return sides[0] == side && sides[1] == side && sides[2] == side && sides[3] == side;
        }
        for (int s = 0; s < 4; s++) {
            if (sides[s] + sticks[index] <= side) {
                sides[s] += sticks[index];
                if (place(sticks, index + 1, side, sides)) {
                    sides[s] -= sticks[index];
                    return true;
                }
                sides[s] -= sticks[index];
            }
            if (sides[s] == 0) {
                break;
            }
        }
        return false;
    }
}
