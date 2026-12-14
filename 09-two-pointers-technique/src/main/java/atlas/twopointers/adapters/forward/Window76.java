package atlas.twopointers.adapters.forward;

public final class Window76 {
    public String minWindow(String s, String t) {
        if (t.isEmpty() || s.length() < t.length()) return "";
        int[] deficit = new int[128];
        for (int i = 0; i < t.length(); i++) deficit[t.charAt(i)]++;
        int missing = t.length(), left = 0, bestStart = 0, bestLength = Integer.MAX_VALUE;
        for (int right = 0; right < s.length(); right++) {
            if (deficit[s.charAt(right)]-- > 0) missing--;
            while (missing == 0) {
                int length = right - left + 1;
                if (length < bestLength) { bestStart = left; bestLength = length; }
                if (++deficit[s.charAt(left++)] > 0) missing++;
            }
        }
        return bestLength == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLength);
    }
}
