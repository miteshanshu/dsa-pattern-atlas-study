package atlas.window;

/** Standalone solution under the official nonempty English-letter contract. */
public final class OccurrenceCover {
    public String minWindow(String s, String t) {
        int[] missing = new int[128];
        for (int i = 0; i < t.length(); i++) missing[t.charAt(i)]++;
        int needed = t.length(), left = 0, bestStart = 0, bestLength = Integer.MAX_VALUE;
        for (int right = 0; right < s.length(); right++) {
            char in = s.charAt(right);
            if (missing[in] > 0) needed--;
            missing[in]--;
            while (needed == 0) {
                int length = right + 1 - left;
                if (length < bestLength) { bestStart = left; bestLength = length; }
                char out = s.charAt(left++);
                if (++missing[out] > 0) needed++;
            }
        }
        return bestLength == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLength);
    }
}
