package atlas.atmaskdp;

/** Tries every arrangement outright, which is the answer the table must reach. */
public final class MaskDpOracle {

    private MaskDpOracle() {
    }

    public static long assign(int[][] cost) {
        int size = cost.length;
        boolean[] used = new boolean[size];
        return cheapest(cost, used, 0, size);
    }

    private static long cheapest(int[][] cost, boolean[] used, int row, int size) {
        if (row == size) {
            return 0;
        }
        long best = Long.MAX_VALUE;
        for (int column = 0; column < size; column++) {
            if (used[column]) {
                continue;
            }
            used[column] = true;
            best = Math.min(best, cost[row][column] + cheapest(cost, used, row + 1, size));
            used[column] = false;
        }
        return best;
    }

    public static boolean canPartition(int[] values, int groups) {
        int total = 0;
        for (int value : values) {
            total += value;
        }
        if (total % groups != 0) {
            return false;
        }
        int[] buckets = new int[groups];
        return place(values, buckets, 0, total / groups);
    }

    private static boolean place(int[] values, int[] buckets, int item, int target) {
        if (item == values.length) {
            for (int bucket : buckets) {
                if (bucket != target) {
                    return false;
                }
            }
            return true;
        }
        for (int bucket = 0; bucket < buckets.length; bucket++) {
            if (buckets[bucket] + values[item] > target) {
                continue;
            }
            buckets[bucket] += values[item];
            if (place(values, buckets, item + 1, target)) {
                return true;
            }
            buckets[bucket] -= values[item];
            if (buckets[bucket] == 0) {
                break;
            }
        }
        return false;
    }
}
