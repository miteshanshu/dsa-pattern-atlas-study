package atlas.capacity;

/**
 * Minimum feasible capacity: packages are loaded in the given order, one day at a time, and the
 * days a capacity needs are counted by filling each day as far as that capacity allows.
 */
public final class Capacity {

    private Capacity() {
    }

    /** Days needed to ship every package at this capacity, or -1 when a package cannot fit. */
    public static int daysNeeded(int[] weights, int capacity) {
        if (weights == null || weights.length == 0) {
            return 0;
        }
        if (capacity < 1) {
            return -1;
        }
        int days = 1;
        int load = 0;
        for (int weight : weights) {
            if (weight > capacity) {
                return -1;
            }
            if (load + weight > capacity) {
                days++;
                load = weight;
            } else {
                load += weight;
            }
        }
        return days;
    }

    /** The load each day carries at this capacity, in order, or null when a package cannot fit. */
    public static int[] loadsEach(int[] weights, int capacity) {
        if (weights == null || weights.length == 0 || capacity < 1) {
            return null;
        }
        int days = daysNeeded(weights, capacity);
        if (days == -1) {
            return null;
        }
        int[] loads = new int[days];
        int day = 0;
        for (int weight : weights) {
            if (loads[day] + weight > capacity) {
                day++;
            }
            loads[day] += weight;
        }
        return loads;
    }

    /** True when every package ships within the days allowed at this capacity. */
    public static boolean feasible(int[] weights, int days, int capacity) {
        int needed = daysNeeded(weights, capacity);
        return needed != -1 && needed <= days;
    }

    /** The smallest capacity that ships every package in time, or -1 when no capacity can. */
    public static int minimiseCapacity(int[] weights, int days) {
        if (weights == null || weights.length == 0 || days < 1 || days > weights.length) {
            return -1;
        }
        int low = 0;
        int high = 0;
        for (int weight : weights) {
            if (weight > low) {
                low = weight;
            }
            high += weight;
        }
        int answer = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (feasible(weights, days, mid)) {
                answer = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return answer;
    }
}
