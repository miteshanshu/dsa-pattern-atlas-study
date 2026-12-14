import java.util.HashMap;
import java.util.Map;

/** Template: count the subarrays whose XOR equals k with one running XOR and a frequency map of earlier boundaries. */
public final class PrefixXorMapTemplate {
    private PrefixXorMapTemplate() { }

    /** The number of subarrays of arr whose XOR equals k. */
    public static long countSubarraysXorK(int[] arr, int k) {
        Map<Integer, Long> seen = new HashMap<>();
        seen.put(0, 1L);
        int pre = 0;
        long count = 0;
        for (int v : arr) {
            pre ^= v;
            count += seen.getOrDefault(pre ^ k, 0L);
            seen.merge(pre, 1L, Long::sum);
        }
        return count;
    }
}
