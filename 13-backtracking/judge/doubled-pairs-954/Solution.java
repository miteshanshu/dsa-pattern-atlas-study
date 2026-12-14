import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** Exact judge adapter: count the values, visit them from the smallest absolute value, and let each value consume as many copies of its double as it has. */
class Solution {
    public boolean canReorderDoubled(int[] arr) {
        Map<Integer, Integer> times = new TreeMap<>();
        for (int value : arr) times.merge(value, 1, Integer::sum);
        List<Integer> values = new ArrayList<>(times.keySet());
        values.sort(Comparator.comparingInt(Math::abs));
        for (int value : values) {
            int have = times.get(value);
            if (have == 0) continue;
            if (value == 0) {
                if (have % 2 != 0) return false;
                times.put(0, 0);
                continue;
            }
            Integer partner = times.get(2 * value);
            if (partner == null || partner < have) return false;
            times.put(2 * value, partner - have);
            times.put(value, 0);
        }
        return true;
    }
}
