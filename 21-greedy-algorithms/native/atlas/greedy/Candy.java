package atlas.greedy;

import java.util.Arrays;

/**
 * Hands out the fewest sweets that satisfy both neighbours, by reading the ratings once from each side.
 *
 * <p>Every child needs one sweet, and a child rated higher than a neighbour needs more than that neighbour.
 * One reading from the left fixes the lower bound the left neighbour alone demands, and one reading from the
 * right fixes the bound the right neighbour alone demands. The answer at each child is the larger of the two
 * bounds, because both demands have to be met and neither pass sees the other side.</p>
 *
 * <p>The two passes are not a choice between two answers: each one alone is wrong on its own, which is the
 * whole reason there are two. A child in the middle of a rising run is pushed up by the left pass, a child in
 * the middle of a falling run by the right pass, and a child at the top of a peak by both.</p>
 */
public final class Candy {

    private Candy() {
    }

    /** The sweets handed out, the sum of the two passes, and how many children each pass read. */
    public static final class Run {

        private final int total;
        private final int steps;
        private final int[] sweets;

        Run(int total, int steps, int[] sweets) {
            this.total = total;
            this.steps = steps;
            this.sweets = sweets;
        }

        /** The fewest sweets that satisfy both neighbours. */
        public int total() {
            return total;
        }

        /** How many children the two passes looked at between them. */
        public int steps() {
            return steps;
        }

        /** The sweets each child receives, in order. */
        public int[] sweets() {
            return sweets.clone();
        }
    }

    /** Reads the ratings from the left and then from the right, and takes the larger bound. */
    public static Run minimum(int[] ratings) {
        int size = ratings.length;
        int[] sweets = new int[size];
        Arrays.fill(sweets, 1);
        int steps = 0;
        for (int at = 1; at < size; at++) {
            steps++;
            if (ratings[at] > ratings[at - 1]) {
                sweets[at] = sweets[at - 1] + 1;
            }
        }
        int total = sweets[size - 1];
        for (int at = size - 2; at >= 0; at--) {
            steps++;
            if (ratings[at] > ratings[at + 1] && sweets[at] <= sweets[at + 1]) {
                sweets[at] = sweets[at + 1] + 1;
            }
            total += sweets[at];
        }
        return new Run(total, steps, sweets);
    }

    /** The lower bound the left neighbour alone demands at every child. */
    public static int[] fromTheLeft(int[] ratings) {
        int[] sweets = new int[ratings.length];
        Arrays.fill(sweets, 1);
        for (int at = 1; at < ratings.length; at++) {
            if (ratings[at] > ratings[at - 1]) {
                sweets[at] = sweets[at - 1] + 1;
            }
        }
        return sweets;
    }

    /** The lower bound the right neighbour alone demands at every child. */
    public static int[] fromTheRight(int[] ratings) {
        int[] sweets = new int[ratings.length];
        Arrays.fill(sweets, 1);
        for (int at = ratings.length - 2; at >= 0; at--) {
            if (ratings[at] > ratings[at + 1]) {
                sweets[at] = sweets[at + 1] + 1;
            }
        }
        return sweets;
    }

    /** The fewest sweets found by trying every assignment the constraints allow, for small inputs. */
    public static int brute(int[] ratings) {
        int size = ratings.length;
        if (size == 0) {
            return 0;
        }
        int most = size;
        int[] best = new int[most + 1];
        int[] next = new int[most + 1];
        Arrays.fill(best, Integer.MAX_VALUE);
        for (int sweet = 1; sweet <= most; sweet++) {
            best[sweet] = sweet;
        }
        for (int at = 1; at < size; at++) {
            Arrays.fill(next, Integer.MAX_VALUE);
            for (int sweet = 1; sweet <= most; sweet++) {
                if (best[sweet] == Integer.MAX_VALUE) {
                    continue;
                }
                for (int other = 1; other <= most; other++) {
                    if (!fits(ratings[at - 1], ratings[at], sweet, other)) {
                        continue;
                    }
                    int candidate = best[sweet] + other;
                    if (candidate < next[other]) {
                        next[other] = candidate;
                    }
                }
            }
            int[] swap = best;
            best = next;
            next = swap;
        }
        int answer = Integer.MAX_VALUE;
        for (int sweet = 1; sweet <= most; sweet++) {
            if (best[sweet] < answer) {
                answer = best[sweet];
            }
        }
        return answer;
    }

    private static boolean fits(int leftRating, int rightRating, int leftSweet, int rightSweet) {
        if (leftRating > rightRating) {
            return leftSweet > rightSweet;
        }
        if (leftRating < rightRating) {
            return leftSweet < rightSweet;
        }
        return true;
    }
}
