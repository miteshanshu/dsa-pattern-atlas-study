import java.math.BigInteger;

/** Prevalidated nondecreasing int input. Count four-position sums strictly below a long target. */
public final class TwoAnchorBoundary {
    private TwoAnchorBoundary() {}
    public static BigInteger countBelow(int[] sorted, long target) {
        BigInteger count = BigInteger.ZERO;
        for (int first = 0; first < sorted.length - 3; first++) {
            for (int second = first + 1; second < sorted.length - 2; second++) {
                int left = second + 1, right = sorted.length - 1;
                while (left < right) {
                    long sum = (long) sorted[first] + sorted[second] + sorted[left] + sorted[right];
                    if (sum < target) {
                        count = count.add(BigInteger.valueOf(right - left));
                        left++;
                    } else right--;
                }
            }
        }
        return count;
    }
}
