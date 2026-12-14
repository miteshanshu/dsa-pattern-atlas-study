/** Standalone native for problem 521: a string is a subsequence of itself, so the longer string wins when the two differ. */
public final class UncommonSubsequence {
    private UncommonSubsequence() { }

    public static int findLUSlength(String a, String b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("both strings are required");
        }
        if (a.equals(b)) {
            return -1;
        }
        return Math.max(a.length(), b.length());
    }
}
