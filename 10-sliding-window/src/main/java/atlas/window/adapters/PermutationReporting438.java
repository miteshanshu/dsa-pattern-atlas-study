package atlas.window.adapters;

import java.util.ArrayList;
import java.util.List;

public final class PermutationReporting438 {
    public List<Integer> findAnagrams(String s, String p) {
        int width = p.length();
        List<Integer> starts = new ArrayList<>();
        if (width > s.length()) return starts;
        int[] balance = new int[26];
        for (int i = 0; i < width; i++) balance[p.charAt(i) - 'a']++;
        int missing = width;
        for (int right = 0; right < s.length(); right++) {
            int entering = s.charAt(right) - 'a';
            if (balance[entering] > 0) missing--;
            balance[entering]--;
            if (right >= width) {
                int leaving = s.charAt(right - width) - 'a';
                balance[leaving]++;
                if (balance[leaving] > 0) missing++;
            }
            if (right >= width - 1 && missing == 0) starts.add(right - width + 1);
        }
        return starts;
    }
}
