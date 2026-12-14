package atlas.intervals;

/** LeetCode 392 Is Subsequence: one pointer per string, and only a match moves the shorter one. */
public final class Q392 {

    private Q392() {
    }

    /** Whether s is a subsequence of t. */
    public static boolean isSubsequence(String s, String t) {
        int wanted = 0;
        for (int i = 0; i < t.length() && wanted < s.length(); i++) {
            if (t.charAt(i) == s.charAt(wanted)) {
                wanted++;
            }
        }
        return wanted == s.length();
    }
}
