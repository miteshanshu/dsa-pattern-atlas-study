package atlas.mcolour;

import java.util.ArrayList;
import java.util.List;

/**
 * Split Array into Fibonacci Sequence (LeetCode 842): choose the first two pieces, then take a piece at a
 * time and keep it only when it is the sum of the two before it. A piece longer than one digit may not start
 * with zero and may not pass the largest int, which is the bound that keeps the search small.
 */
public final class SplitFibonacci {
    private SplitFibonacci() { }

    public static List<Integer> splitIntoFibonacci(String num) {
        List<Integer> pieces = new ArrayList<>();
        if (step(num, 0, pieces)) {
            return pieces;
        }
        return new ArrayList<>();
    }

    private static boolean step(String num, int start, List<Integer> pieces) {
        if (start == num.length()) {
            return pieces.size() >= 3;
        }
        long value = 0;
        for (int end = start; end < num.length(); end++) {
            if (end > start && num.charAt(start) == '0') {
                break;
            }
            value = value * 10 + (num.charAt(end) - '0');
            if (value > Integer.MAX_VALUE) {
                break;
            }
            int size = pieces.size();
            if (size >= 2 && value > (long) pieces.get(size - 1) + pieces.get(size - 2)) {
                break;
            }
            if (size >= 2 && value < (long) pieces.get(size - 1) + pieces.get(size - 2)) {
                continue;
            }
            pieces.add((int) value);
            if (step(num, end + 1, pieces)) {
                return true;
            }
            pieces.remove(pieces.size() - 1);
        }
        return false;
    }
}
