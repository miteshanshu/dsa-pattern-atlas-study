import java.util.HashMap;
import java.util.Map;

/** Template: count the runs whose values sum to zero by keeping how often each prefix appeared. */
public final class ZeroSumFrequency {
    private ZeroSumFrequency() { }

    /** The number of non-empty subarrays of a whose values sum to zero. Values may be negative or zero. */
    public static long countZeroSum(int[] a) {
        Map<Long, Long> seen = new HashMap<>();
        seen.put(0L, 1L);
        long prefix = 0, count = 0;
        for (int i = 0; i < a.length; i++) {
            prefix += a[i];
            count += seen.getOrDefault(prefix, 0L);
            seen.merge(prefix, 1L, Long::sum);
        }
        return count;
    }
}
