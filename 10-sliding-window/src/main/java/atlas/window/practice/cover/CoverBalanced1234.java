package atlas.window.practice.cover;

public class CoverBalanced1234 {
    public int balancedString(String s) {
        int[] need = new int[128], have = new int[128];
        for (int i = 0; i < s.length(); i++) need[s.charAt(i)]++;
        int required = 0, quota = s.length() / 4;
        for (int c = 0; c < need.length; c++) {
            need[c] = Math.max(0, need[c] - quota);
            if (need[c] > 0) required++;
        }
        if (required == 0) return 0;
        int formed = 0, left = 0, best = s.length();
        for (int right = 0; right < s.length(); right++) {
            int c = s.charAt(right);
            if (++have[c] == need[c]) formed++;
            while (formed == required) {
                best = Math.min(best, right + 1 - left);
                c = s.charAt(left++);
                if (have[c]-- == need[c]) formed--;
            }
        }
        return best;
    }
}
