package atlas.greedy;

import java.util.Arrays;

/**
 * Fills a capacity with the most value when an item may be taken in part.
 *
 * <p>Sorting the items by the value one unit of weight buys and taking them in that order is safe
 * because capacity is the only thing that runs out: an item that pays more per unit leaves no less
 * room for the rest than one that pays less, so an exchange of one for the other never lowers the
 * total. When an item does not fit whole, the reading takes the part that does and stops, because
 * everything left over pays no more per unit than what it has already taken.</p>
 *
 * <p>Taking the items whole is a different problem and the same sort does not answer it, which is
 * the point of the row: a greedy pass over whole items can leave capacity unusable.</p>
 */
public final class FractionalKnapsack {

    private FractionalKnapsack() {
    }

    /** The value taken and the number of items the reading looked at. */
    public static final class Run {

        private final double value;
        private final int steps;

        Run(double value, int steps) {
            this.value = value;
            this.steps = steps;
        }

        /** The value the reading took, fractions included. */
        public double value() {
            return value;
        }

        /** How many items the reading looked at. */
        public int steps() {
            return steps;
        }
    }

    /** Sorts by the value one unit of weight buys and fills the capacity in that order. */
    public static Run byRatio(int[][] items, int capacity) {
        int[][] byRatio = items.clone();
        Arrays.sort(byRatio, (one, other) -> Double.compare(
                (double) other[1] / other[0], (double) one[1] / one[0]));
        double taken = 0;
        int room = capacity;
        int steps = 0;
        for (int[] item : byRatio) {
            steps++;
            if (room == 0) {
                break;
            }
            int weight = item[0];
            if (weight <= room) {
                taken += item[1];
                room -= weight;
            } else {
                taken += (double) item[1] * room / weight;
                room = 0;
            }
        }
        return new Run(taken, steps);
    }

    /** Takes only whole items in the same order, which is the version that can waste capacity. */
    public static Run wholeOnly(int[][] items, int capacity) {
        int[][] byRatio = items.clone();
        Arrays.sort(byRatio, (one, other) -> Double.compare(
                (double) other[1] / other[0], (double) one[1] / one[0]));
        double taken = 0;
        int room = capacity;
        int steps = 0;
        for (int[] item : byRatio) {
            steps++;
            if (item[0] <= room) {
                taken += item[1];
                room -= item[0];
            }
        }
        return new Run(taken, steps);
    }

    /**
     * The best value any set of whole items plus a part of the rest can reach: every subset that
     * fits is taken whole, and what is left of the capacity is filled from the other items in ratio
     * order.
     */
    public static double bruteFractional(int[][] items, int capacity) {
        int n = items.length;
        double best = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            int weight = 0;
            double value = 0;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    weight += items[i][0];
                    value += items[i][1];
                }
            }
            if (weight > capacity) {
                continue;
            }
            int room = capacity - weight;
            int[] order = new int[n];
            int size = 0;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0) {
                    order[size++] = i;
                }
            }
            Integer[] boxed = new Integer[size];
            for (int i = 0; i < size; i++) {
                boxed[i] = order[i];
            }
            Arrays.sort(boxed, (one, other) -> Double.compare(
                    (double) items[other][1] / items[other][0],
                    (double) items[one][1] / items[one][0]));
            for (int i = 0; i < size && room > 0; i++) {
                int[] item = items[boxed[i]];
                if (item[0] <= room) {
                    value += item[1];
                    room -= item[0];
                } else {
                    value += (double) item[1] * room / item[0];
                    room = 0;
                }
            }
            best = Math.max(best, value);
        }
        return best;
    }

    /** The most whole items that fit in the capacity, trying every subset. */
    public static double bruteWholeOnly(int[][] items, int capacity) {
        int n = items.length;
        double best = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            int weight = 0;
            double value = 0;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    weight += items[i][0];
                    value += items[i][1];
                }
            }
            if (weight <= capacity) {
                best = Math.max(best, value);
            }
        }
        return best;
    }
}
