package atlas.window.practice.uniquesubstring;

import java.util.HashSet;
import java.util.Set;

public class Unique3 {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> live = new HashSet<>();
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            char incoming = s.charAt(right);
            while (live.contains(incoming)) live.remove(s.charAt(left++));
            live.add(incoming);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
