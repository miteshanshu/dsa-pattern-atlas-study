package atlas.atminstack;

import java.util.HashMap;
import java.util.Map;

/**
 * 2671. Frequency Tracker: one map holds the count of each number and a second
 * holds how many numbers have each count, so a frequency question is a lookup
 * instead of a scan.
 */
public final class Q2671 {
    private final Map<Integer, Integer> countOf = new HashMap<>();
    private final Map<Integer, Integer> numbersWith = new HashMap<>();

    public void add(int number) {
        int before = countOf.getOrDefault(number, 0);
        if (before > 0) {
            numbersWith.merge(before, -1, Integer::sum);
        }
        countOf.put(number, before + 1);
        numbersWith.merge(before + 1, 1, Integer::sum);
    }

    public void deleteOne(int number) {
        int before = countOf.getOrDefault(number, 0);
        if (before == 0) {
            return;
        }
        numbersWith.merge(before, -1, Integer::sum);
        if (before == 1) {
            countOf.remove(number);
        } else {
            countOf.put(number, before - 1);
            numbersWith.merge(before - 1, 1, Integer::sum);
        }
    }

    public boolean hasFrequency(int frequency) {
        return numbersWith.getOrDefault(frequency, 0) > 0;
    }
}
