package atlas.permgen;

/**
 * Valid Permutations for DI Sequence (LeetCode 903): count the arrangements of 0..n that follow a
 * string of 'I' and 'D'. Counting row by row replaces the arrangement itself with the rank of its
 * last value among the values used so far, so a prefix can be extended without knowing its values.
 */
public final class DiPermutations {
    /** The modulus the count is reported under. */
    public static final int MOD = 1_000_000_007;

    private DiPermutations() { }

    /** The number of arrangements of 0..s.length() that follow s, modulo 1_000_000_007. */
    public static int countValid(String s) {
        if (s == null) {
            throw new IllegalArgumentException("s must not be null");
        }
        int n = s.length();
        if (n > 200) {
            throw new IllegalArgumentException("s must hold at most 200 steps");
        }
        long[] ways = new long[n + 2];
        ways[1] = 1;
        int reach = 1;
        for (int step = 0; step < n; step++) {
            long[] next = new long[n + 2];
            if (s.charAt(step) == 'I') {
                long running = 0;
                for (int rank = 1; rank <= reach + 1; rank++) {
                    next[rank] = running;
                    running = (running + ways[rank]) % MOD;
                }
            } else if (s.charAt(step) == 'D') {
                long running = 0;
                for (int rank = reach + 1; rank >= 1; rank--) {
                    running = (running + ways[rank]) % MOD;
                    next[rank] = running;
                }
            } else {
                throw new IllegalArgumentException("s must hold only I and D");
            }
            ways = next;
            reach++;
        }
        long total = 0;
        for (long way : ways) {
            total = (total + way) % MOD;
        }
        return (int) total;
    }

    /** The same count by trying every arrangement, for short strings only. */
    public static int countValidByBrute(String s) {
        if (s.length() > 7) {
            throw new IllegalArgumentException("brute force handles at most 7 steps");
        }
        int[] values = new int[s.length() + 1];
        for (int index = 0; index < values.length; index++) {
            values[index] = index;
        }
        return countFrom(values, 0, s);
    }

    private static int countFrom(int[] values, int index, String s) {
        if (index == values.length) {
            return 1;
        }
        int total = 0;
        for (int pick = index; pick < values.length; pick++) {
            int held = values[index];
            values[index] = values[pick];
            values[pick] = held;
            boolean fits = index == 0
                    || (s.charAt(index - 1) == 'I' && values[index - 1] < values[index])
                    || (s.charAt(index - 1) == 'D' && values[index - 1] > values[index]);
            if (fits) {
                total += countFrom(values, index + 1, s);
            }
            held = values[index];
            values[index] = values[pick];
            values[pick] = held;
        }
        return total;
    }
}
