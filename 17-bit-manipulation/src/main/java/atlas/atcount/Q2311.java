package atlas.atcount;

/** 2311. Longest Binary Subsequence Less Than or Equal to K. */
public final class Q2311 {

    private Q2311() {
    }

    /** The longest subsequence of a binary string whose value is at most k. */
    public static int longestSubsequence(String s, int k) {
        if (s == null || s.isEmpty()) {
            throw new IllegalArgumentException("a binary string is required");
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c != '0' && c != '1') {
                throw new IllegalArgumentException("the string is made of zeros and ones");
            }
        }
        if (k < 0) {
            throw new IllegalArgumentException("k is zero or more");
        }
        int zeros = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '0') {
                zeros++;
            }
        }
        int taken = zeros;
        long value = 0;
        long place = 1;
        for (int i = s.length() - 1; i >= 0 && place <= k; i--) {
            if (s.charAt(i) == '1') {
                if (value + place > k) {
                    break;
                }
                value += place;
                taken++;
            }
            place <<= 1;
        }
        return taken;
    }
}
