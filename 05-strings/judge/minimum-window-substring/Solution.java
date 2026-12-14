import java.util.HashMap;
import java.util.Map;

class Solution {
    public String minWindow(String s, String t) {
        Map<Character, Integer> deficit = new HashMap<>();
        for (int i = 0; i < t.length(); i++) deficit.merge(t.charAt(i), 1, Integer::sum);
        int missing = t.length(), left = 0, start = -1, size = Integer.MAX_VALUE;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            Integer count = deficit.get(c);
            if (count != null) {
                if (count > 0) missing--;
                deficit.put(c, count - 1);
            }
            while (missing == 0) {
                if (right - left + 1 < size) { start = left; size = right - left + 1; }
                c = s.charAt(left++);
                count = deficit.get(c);
                if (count != null) {
                    deficit.put(c, count + 1);
                    if (count == 0) missing++;
                }
            }
        }
        return start < 0 ? "" : s.substring(start, start + size);
    }
}
