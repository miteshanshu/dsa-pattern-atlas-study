import java.util.HashMap;
import java.util.Map;

/** Template: count the runs whose sum is a multiple of k by keeping how often each prefix residue appeared. */
public final class ModuloFrequency {
    private ModuloFrequency() { }

    /** The number of non-empty subarrays of a whose values sum to a multiple of k. Values may be negative or zero. */
    public static long countDivisible(int[] a, int k) {
        Map<Long, Long> seen = new HashMap<>();
        seen.put(0L, 1L);
        long prefix = 0, count = 0;
        for (int i = 0; i < a.length; i++) {
            prefix = ((prefix + a[i]) % k + k) % k;
            count += seen.getOrDefault(prefix, 0L);
            seen.merge(prefix, 1L, Long::sum);
        }
        return count;
    }
}
