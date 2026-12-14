package atlas.split;

/** 410. Split Array Largest Sum. */
public final class Q410 {

    private Q410() {
    }

    public static int splitArray(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k < 1 || k > nums.length) {
            return -1;
        }
        long low = 0;
        long high = 0;
        for (int value : nums) {
            if (value > low) {
                low = value;
            }
            high += value;
        }
        while (low < high) {
            long mid = low + (high - low) / 2;
            if (piecesAt(nums, mid) <= k) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return (int) low;
    }

    static int piecesAt(int[] nums, long limit) {
        int pieces = 1;
        long load = 0;
        for (int value : nums) {
            if (load + value > limit) {
                pieces++;
                load = value;
            } else {
                load += value;
            }
        }
        return pieces;
    }
}
