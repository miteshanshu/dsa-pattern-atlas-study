package atlas.sorting.adapters.frequencytext;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class Solution {
    public String frequencySort(String s) {
        Map<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < s.length(); i++) counts.merge(s.charAt(i), 1, Integer::sum);
        List<Character> keys = new ArrayList<>(counts.keySet());
        keys.sort((a, b) -> {
            int byCount = Integer.compare(counts.get(b), counts.get(a));
            return byCount != 0 ? byCount : Character.compare(a, b);
        });
        StringBuilder result = new StringBuilder(s.length());
        for (char key : keys)
            for (int i = 0; i < counts.get(key); i++) result.append(key);
        return result.toString();
    }
}
