package atlas.subseq;

/** Problem 521: the length of the longest subsequence that is a subsequence of exactly one of the two strings. */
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
