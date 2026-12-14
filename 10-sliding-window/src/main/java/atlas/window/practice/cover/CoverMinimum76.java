package atlas.window.practice.cover;

public class CoverMinimum76 {
    public String minWindow(String s, String t) {
        int[] need = new int[128], have = new int[128];
        int required = 0;
        for (int i = 0; i < t.length(); i++) if (need[t.charAt(i)]++ == 0) required++;
        int formed = 0, left = 0, bestStart = -1, bestLength = Integer.MAX_VALUE;
        for (int right = 0; right < s.length(); right++) {
            int c = s.charAt(right);
            if (++have[c] == need[c]) formed++;
            while (formed == required) {
                if (right + 1 - left < bestLength) { bestStart = left; bestLength = right + 1 - left; }
                c = s.charAt(left++);
                if (have[c]-- == need[c]) formed--;
            }
        }
        return bestStart < 0 ? "" : s.substring(bestStart, bestStart + bestLength);
    }
}
