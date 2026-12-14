package atlas.hashing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/** Unique integer intersections. Inputs are not modified; null references are rejected. */
public final class CommonElements {
    private CommonElements() { }

    /** Baseline: preserve first-array order by scanning both membership and prior output. */
    public static int[] byNestedScan(int[] first, int[] second) {
        Objects.requireNonNull(first, "first");
        Objects.requireNonNull(second, "second");
        List<Integer> result = new ArrayList<>();
        for (int value : first) {
            boolean already = false;
            for (int seen : result) if (seen == value) { already = true; break; }
            if (already) continue;
            for (int other : second) if (other == value) { result.add(value); break; }
        }
        return array(result);
    }

    /** Hash the shorter input; emit each match at its first occurrence in the scanned input. */
    public static int[] byHashRemoval(int[] first, int[] second) {
        Objects.requireNonNull(first, "first");
        Objects.requireNonNull(second, "second");
        int[] stored = first.length <= second.length ? first : second;
        int[] scanned = first.length <= second.length ? second : first;
        Set<Integer> remaining = new HashSet<>();
        for (int value : stored) remaining.add(value);
        List<Integer> result = new ArrayList<>();
        for (int value : scanned) if (remaining.remove(value)) result.add(value);
        return array(result);
    }

    /** Sort detached copies, then compare without subtraction to handle extreme values. */
    public static int[] bySortedCopies(int[] first, int[] second) {
        Objects.requireNonNull(first, "first");
        Objects.requireNonNull(second, "second");
        int[] a = first.clone(), b = second.clone();
        Arrays.sort(a); Arrays.sort(b);
        List<Integer> result = new ArrayList<>();
        int i = 0, j = 0;
        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) i++;
            else if (a[i] > b[j]) j++;
            else {
                int value = a[i]; result.add(value);
                while (i < a.length && a[i] == value) i++;
                while (j < b.length && b[j] == value) j++;
            }
        }
        return array(result);
    }

    private static int[] array(List<Integer> values) {
        int[] out = new int[values.size()];
        for (int i = 0; i < out.length; i++) out[i] = values.get(i);
        return out;
    }
}
