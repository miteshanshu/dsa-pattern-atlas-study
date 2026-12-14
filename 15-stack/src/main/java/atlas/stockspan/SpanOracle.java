package atlas.stockspan;

/** The references: plain loops and a search that share no code with any of the compiled routes. */
public final class SpanOracle {
    private SpanOracle() {
    }

    public static int[] spans(int[] prices) {
        int[] spans = new int[prices.length];
        for (int i = 0; i < prices.length; i++) {
            int span = 1;
            for (int j = i - 1; j >= 0 && prices[j] <= prices[i]; j--) {
                span++;
            }
            spans[i] = span;
        }
        return spans;
    }

    /** Every subarray with its own smallest and largest value, which is the statement read literally. */
    public static long fixedBounds(int[] nums, int minK, int maxK) {
        long total = 0;
        for (int i = 0; i < nums.length; i++) {
            int smallest = Integer.MAX_VALUE;
            int largest = Integer.MIN_VALUE;
            for (int j = i; j < nums.length; j++) {
                smallest = Math.min(smallest, nums[j]);
                largest = Math.max(largest, nums[j]);
                if (smallest == minK && largest == maxK) {
                    total++;
                }
            }
        }
        return total;
    }

    /** The first string in lexicographic order that fits the pattern, found by a plain search over the digits. */
    public static String smallestNumber(String pattern) {
        int n = pattern.length();
        boolean[] used = new boolean[n + 2];
        StringBuilder chosen = new StringBuilder();
        return search(pattern, used, chosen) ? chosen.toString() : "";
    }

    private static boolean search(String pattern, boolean[] used, StringBuilder chosen) {
        int position = chosen.length();
        if (position == pattern.length() + 1) {
            return true;
        }
        for (int digit = 1; digit <= pattern.length() + 1; digit++) {
            if (used[digit]) {
                continue;
            }
            if (position > 0) {
                int previous = chosen.charAt(position - 1) - '0';
                char rule = pattern.charAt(position - 1);
                if (rule == 'I' && previous >= digit) {
                    continue;
                }
                if (rule == 'D' && previous <= digit) {
                    continue;
                }
            }
            used[digit] = true;
            chosen.append((char) ('0' + digit));
            if (search(pattern, used, chosen)) {
                return true;
            }
            chosen.deleteCharAt(chosen.length() - 1);
            used[digit] = false;
        }
        return false;
    }
}
