package atlas.capacity;

/** 1011. Capacity To Ship Packages Within D Days. */
public final class Q1011 {

    private Q1011() {
    }

    public static int shipWithinDays(int[] weights, int days) {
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
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (daysAt(weights, mid) <= days) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    static int daysAt(int[] weights, int capacity) {
        int days = 1;
        int load = 0;
        for (int weight : weights) {
            if (load + weight > capacity) {
                days++;
                load = weight;
            } else {
                load += weight;
            }
        }
        return days;
    }
}
