package atlas.atrapping;

/** The references: a level sweep and plain searches that share no code with any of the compiled routes. */
public final class TrapOracle {
    private TrapOracle() {
    }

    /** Level by level: a cell holds water at a level when taller bars stand on both sides of it. */
    public static long water(int[] heights) {
        int tallest = 0;
        for (int h : heights) {
            tallest = Math.max(tallest, h);
        }
        long total = 0;
        for (int level = 1; level <= tallest; level++) {
            int last = -1;
            for (int i = 0; i < heights.length; i++) {
                if (heights[i] >= level) {
                    if (last >= 0) {
                        total += i - last - 1;
                    }
                    last = i;
                }
            }
        }
        return total;
    }

    /** Every triple of positions, checked for the 132 shape. */
    public static boolean has132(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                for (int k = j + 1; k < nums.length; k++) {
                    if (nums[i] < nums[k] && nums[k] < nums[j]) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /** Every order of spending tokens face up and turning them face down, checked by trying them all. */
    public static int bestScore(int[] tokens, int power) {
        return best(tokens, new boolean[tokens.length], power, 0);
    }

    private static int best(int[] tokens, boolean[] used, int power, int score) {
        int top = score;
        for (int i = 0; i < tokens.length; i++) {
            if (used[i]) {
                continue;
            }
            used[i] = true;
            if (power >= tokens[i]) {
                top = Math.max(top, best(tokens, used, power - tokens[i], score + 1));
            }
            if (score > 0) {
                top = Math.max(top, best(tokens, used, power + tokens[i], score - 1));
            }
            used[i] = false;
        }
        return top;
    }
}
