package atlas.atdailytemp;

/** The references: plain loops and a search that share no code with any of the compiled routes. */
public final class TempOracle {
    private TempOracle() {
    }

    public static int[] waits(int[] temperatures) {
        int[] waits = new int[temperatures.length];
        for (int i = 0; i < temperatures.length; i++) {
            for (int j = i + 1; j < temperatures.length; j++) {
                if (temperatures[j] > temperatures[i]) {
                    waits[i] = j - i;
                    break;
                }
            }
        }
        return waits;
    }

    /** Every subarray tried for removal, which is the statement of 1574 read literally. */
    public static int shortestRemoval(int[] arr) {
        if (sortedWithout(arr, 0, -1)) {
            return 0;
        }
        int best = arr.length;
        for (int left = 0; left < arr.length; left++) {
            for (int right = left; right < arr.length; right++) {
                if (sortedWithout(arr, left, right) && right - left + 1 < best) {
                    best = right - left + 1;
                }
            }
        }
        return best;
    }

    private static boolean sortedWithout(int[] arr, int left, int right) {
        int previous = -1;
        for (int i = 0; i < arr.length; i++) {
            if (i >= left && i <= right) {
                continue;
            }
            if (previous >= 0 && arr[previous] > arr[i]) {
                return false;
            }
            previous = i;
        }
        return true;
    }

    /** Every set of at most k subarrays tried in turn, which is the statement of 2818 read literally. */
    public static int maxScore(int[] nums, int k) {
        int n = nums.length;
        int[] scores = Q2818.primeScores(nums);
        int[] chosen = new int[n * n];
        for (int l = 0; l < n; l++) {
            for (int r = l; r < n; r++) {
                int pick = l;
                for (int i = l + 1; i <= r; i++) {
                    if (scores[i] > scores[pick]) {
                        pick = i;
                    }
                }
                chosen[l * n + r] = nums[pick];
            }
        }
        long best = 1;
        for (int first = 0; first < n * n; first++) {
            if (first / n > first % n) {
                continue;
            }
            long single = chosen[first];
            best = Math.max(best, single);
            if (k < 2) {
                continue;
            }
            for (int second = first + 1; second < n * n; second++) {
                if (second / n > second % n) {
                    continue;
                }
                best = Math.max(best, single * chosen[second]);
            }
        }
        return (int) (best % Q2818.MOD);
    }
}
