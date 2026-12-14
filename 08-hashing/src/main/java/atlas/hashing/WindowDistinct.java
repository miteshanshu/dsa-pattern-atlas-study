package atlas.hashing;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/** Counts equality classes in each fixed-width window without changing input. */
public final class WindowDistinct {
    private WindowDistinct() {}

    private static int outputLength(int[] values, int width) {
        Objects.requireNonNull(values, "values");
        if (width <= 0) throw new IllegalArgumentException("width must be positive");
        return width > values.length ? 0 : values.length - width + 1;
    }

    /** Independent baseline: only the first occurrence inside each window counts. */
    public static int[] byPairScan(int[] values, int width) {
        int[] answer = new int[outputLength(values, width)];
        for (int start = 0; start < answer.length; start++) {
            for (int at = start; at < start + width; at++) {
                boolean first = true;
                for (int previous = start; previous < at; previous++) {
                    if (values[previous] == values[at]) {
                        first = false;
                        break;
                    }
                }
                if (first) answer[start]++;
            }
        }
        return answer;
    }

    /** Rebuild a set for every candidate instead of retaining overlap. */
    public static int[] byRebuiltSet(int[] values, int width) {
        int[] answer = new int[outputLength(values, width)];
        for (int start = 0; start < answer.length; start++) {
            Set<Integer> seen = new HashSet<>();
            for (int at = start; at < start + width; at++) seen.add(values[at]);
            answer[start] = seen.size();
        }
        return answer;
    }

    /** Expected linear time under normal hash dispersion; map stores positive counts only. */
    public static int[] byFrequency(int[] values, int width) {
        return slide(values, width, new HashMap<>());
    }

    /** Deterministic O(n log(width + 1)) upper bound using ordered-map operations. */
    public static int[] byOrderedFrequency(int[] values, int width) {
        return slide(values, width, new TreeMap<>());
    }

    private static int[] slide(int[] values, int width, Map<Integer, Integer> live) {
        int[] answer = new int[outputLength(values, width)];
        if (answer.length == 0) return answer;
        for (int at = 0; at < width; at++) {
            int value = values[at];
            live.put(value, live.getOrDefault(value, 0) + 1);
        }
        answer[0] = live.size();
        for (int right = width; right < values.length; right++) {
            int outgoing = values[right - width];
            int remaining = live.get(outgoing) - 1;
            if (remaining == 0) live.remove(outgoing);
            else live.put(outgoing, remaining);
            int incoming = values[right];
            live.put(incoming, live.getOrDefault(incoming, 0) + 1);
            answer[right - width + 1] = live.size();
        }
        return answer;
    }
}
