package atlas.hashing.adapters.countwindow;

public class CountWindow76 {
    public String minWindow(String s, String t) {
        if (t.isEmpty()) return "";
        int[] deficit = new int[128];
        for (int i = 0; i < t.length(); i++) deficit[t.charAt(i)]++;
        int missing = t.length();
        int left = 0;
        int bestStart = 0;
        int bestLength = Integer.MAX_VALUE;
        for (int right = 0; right < s.length(); right++) {
            char added = s.charAt(right);
            if (deficit[added] > 0) missing--;
            deficit[added]--;
            while (missing == 0) {
                int length = right - left + 1;
                if (length < bestLength) {
                    bestStart = left;
                    bestLength = length;
                }
                char removed = s.charAt(left++);
                deficit[removed]++;
                if (deficit[removed] > 0) missing++;
            }
        }
        return bestLength == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLength);
    }
}
