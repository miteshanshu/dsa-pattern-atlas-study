package atlas.hashing;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Counts nonempty contiguous ranges. Every int bit pattern and target is valid. */
public final class SubarrayXorCounts {
    private SubarrayXorCounts() {}

    public static long byExtendingStarts(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        long answer = 0;
        for (int start = 0; start < values.length; start++) {
            int range = 0;
            for (int end = start; end < values.length; end++) {
                range ^= values[end];
                if (range == target) answer++;
            }
        }
        return answer;
    }

    public static long byPrefixPairs(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        int[] prefix = new int[Math.addExact(values.length, 1)];
        for (int i = 0; i < values.length; i++) prefix[i + 1] = prefix[i] ^ values[i];
        long answer = 0;
        for (int end = 1; end < prefix.length; end++) {
            for (int start = 0; start < end; start++) {
                if ((prefix[end] ^ prefix[start]) == target) answer++;
            }
        }
        return answer;
    }

    public static long byEarlierFrequencies(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        Map<Integer, Long> earlier = new HashMap<>();
        earlier.put(0, 1L);
        int prefix = 0;
        long answer = 0;
        for (int value : values) {
            prefix ^= value;
            // Query strictly earlier boundaries. Inserting first counts empties for target zero.
            answer += earlier.getOrDefault(prefix ^ target, 0L);
            earlier.put(prefix, earlier.getOrDefault(prefix, 0L) + 1L);
        }
        return answer;
    }
}
