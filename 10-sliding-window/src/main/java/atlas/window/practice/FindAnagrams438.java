package atlas.window.practice;

import java.util.ArrayList;
import java.util.List;

public final class FindAnagrams438 {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> answer = new ArrayList<>();
        int width = p.length();
        if (width > s.length()) return answer;
        int[] need = new int[26];
        int[] have = new int[26];
        for (int i = 0; i < width; i++) need[p.charAt(i) - 'a']++;
        int equal = 0;
        for (int c = 0; c < 26; c++) if (need[c] == 0) equal++;
        for (int right = 0; right < s.length(); right++) {
            int incoming = s.charAt(right) - 'a';
            if (have[incoming] == need[incoming]) equal--;
            have[incoming]++;
            if (have[incoming] == need[incoming]) equal++;
            if (right >= width) {
                int outgoing = s.charAt(right - width) - 'a';
                if (have[outgoing] == need[outgoing]) equal--;
                have[outgoing]--;
                if (have[outgoing] == need[outgoing]) equal++;
            }
            if (right >= width - 1 && equal == 26) answer.add(right - width + 1);
        }
        return answer;
    }
}
