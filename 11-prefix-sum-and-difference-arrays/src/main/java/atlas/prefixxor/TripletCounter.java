package atlas.prefixxor;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Standalone solution: equal halves mean a zero XOR over the whole run, so equal prefix XORs close triplets. */
public final class TripletCounter {
    public int countTriplets(int[] arr) {
        Objects.requireNonNull(arr, "arr");
        Map<Integer, Integer> seen = new HashMap<>();
        Map<Integer, Long> positions = new HashMap<>();
        seen.put(0, 1);
        positions.put(0, 0L);
        int pre = 0;
        long count = 0;
        for (int r = 1; r <= arr.length; r++) {
            pre ^= arr[r - 1];
            int c = seen.getOrDefault(pre, 0);
            count += (long) c * (r - 1) - positions.getOrDefault(pre, 0L);
            seen.merge(pre, 1, Integer::sum);
            positions.merge(pre, (long) r, Long::sum);
        }
        return (int) count;
    }
}
