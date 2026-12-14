package atlas.window.adapters;

public final class PermutationCover76 {
    public String minWindow(String s, String t) {
        if (t.length() > s.length()) return "";
        int[] deficit = new int[128];
        for (int i = 0; i < t.length(); i++) deficit[t.charAt(i)]++;
        int missing = t.length();
        int left = 0;
        int bestStart = -1;
        int bestWidth = Integer.MAX_VALUE;
        for (int right = 0; right < s.length(); right++) {
            char added = s.charAt(right);
            if (deficit[added] > 0) missing--;
            deficit[added]--;
            while (missing == 0) {
                int width = right - left + 1;
                if (width < bestWidth) {
                    bestWidth = width;
                    bestStart = left;
                }
                char removed = s.charAt(left++);
                deficit[removed]++;
                if (deficit[removed] > 0) missing++;
            }
        }
        return bestStart < 0 ? "" : s.substring(bestStart, bestStart + bestWidth);
    }
}
