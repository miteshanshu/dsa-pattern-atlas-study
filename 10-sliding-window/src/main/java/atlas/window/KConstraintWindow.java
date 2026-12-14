package atlas.window;

/** Standalone solution: count binary substrings with at most k zeros or at most k ones. */
public final class KConstraintWindow {
    public int countKConstraintSubstrings(String s, int k) {
        int[] seen = new int[2];
        int left = 0, total = 0;
        for (int right = 0; right < s.length(); right++) {
            seen[s.charAt(right) - '0']++;
            while (seen[0] > k && seen[1] > k) seen[s.charAt(left++) - '0']--;
            total += right - left + 1;
        }
        return total;
    }
}
