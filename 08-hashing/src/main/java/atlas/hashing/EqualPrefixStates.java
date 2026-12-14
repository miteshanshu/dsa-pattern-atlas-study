package atlas.hashing;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/** Counts nonempty contiguous ranges. Inputs are never changed. */
public final class EqualPrefixStates {
    private EqualPrefixStates() {}

    public record Difference(int onesMinusZeros, int twosMinusZeros) {}

    public static long zeroSumByExtending(int[] values) {
        Objects.requireNonNull(values, "values");
        long answer = 0;
        for (int left = 0; left < values.length; left++) {
            long sum = 0;
            for (int right = left; right < values.length; right++) {
                sum += values[right];
                if (sum == 0) answer++;
            }
        }
        return answer;
    }

    public static long zeroSumByHashFrequency(int[] values) {
        return zeroSumByFrequency(values, new HashMap<>());
    }

    public static long zeroSumByOrderedFrequency(int[] values) {
        return zeroSumByFrequency(values, new TreeMap<>());
    }

    private static long zeroSumByFrequency(int[] values, Map<Long, Long> earlier) {
        Objects.requireNonNull(values, "values");
        earlier.put(0L, 1L); // Boundary zero is the empty prefix, not an empty answer.
        long prefix = 0;
        long answer = 0;
        for (int value : values) {
            prefix += value;
            long matches = earlier.getOrDefault(prefix, 0L);
            answer += matches; // Only earlier boundaries are eligible.
            earlier.put(prefix, matches + 1);
        }
        return answer;
    }

    public static long equalBinaryCounts(int[] values) {
        Objects.requireNonNull(values, "values");
        Map<Integer, Long> earlier = new HashMap<>();
        earlier.put(0, 1L);
        int balance = 0;
        long answer = 0;
        for (int value : values) {
            if (value != 0 && value != 1) throw new IllegalArgumentException("binary values required");
            balance += value == 0 ? -1 : 1;
            long matches = earlier.getOrDefault(balance, 0L);
            answer += matches;
            earlier.put(balance, matches + 1);
        }
        return answer;
    }

    public static long equalTernaryCounts(int[] values) {
        Objects.requireNonNull(values, "values");
        Map<Difference, Long> earlier = new HashMap<>();
        earlier.put(new Difference(0, 0), 1L);
        int zeros = 0, ones = 0, twos = 0;
        long answer = 0;
        for (int value : values) {
            switch (value) {
                case 0 -> zeros++;
                case 1 -> ones++;
                case 2 -> twos++;
                default -> throw new IllegalArgumentException("only 0, 1 and 2 are allowed");
            }
            Difference state = new Difference(ones - zeros, twos - zeros);
            long matches = earlier.getOrDefault(state, 0L);
            answer += matches;
            earlier.put(state, matches + 1);
        }
        return answer;
    }
}
