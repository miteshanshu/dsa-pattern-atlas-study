package atlas.rate;

/** 2594. Minimum Time to Repair Cars. */
public final class Q2594 {

    private Q2594() {
    }

    public static long repairCars(int[] ranks, int cars) {
        if (ranks == null || ranks.length == 0 || cars < 1) {
            return -1;
        }
        long slowest = ranks[0];
        for (int rank : ranks) {
            if (rank < slowest) {
                slowest = rank;
            }
        }
        long low = 1;
        long high = slowest * cars * cars;
        while (low < high) {
            long mid = low + (high - low) / 2;
            if (carsRepaired(ranks, mid) >= cars) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    static long carsRepaired(int[] ranks, long minutes) {
        long cars = 0;
        for (int rank : ranks) {
            cars += (long) Math.sqrt((double) minutes / rank);
        }
        return cars;
    }
}
