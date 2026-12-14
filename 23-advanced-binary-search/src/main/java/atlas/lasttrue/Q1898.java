package atlas.lasttrue;

/**
 * 1898. Maximum Number of Removable Characters.
 *
 * <p>Removing more characters can only make the pattern harder to find, so the set of counts that still keep
 * the pattern as a subsequence is a prefix of the possible counts, and the answer is its last element. Each
 * test marks the first k removable positions, walks the string once and matches the pattern greedily.
 */
public final class Q1898 {
    private Q1898() { }

    public static int maximumRemovals(String s, String p, int[] removable) {
        return LastTrue.lastTrue(0, removable.length, k -> keeps(s, p, removable, k));
    }

    static boolean keeps(String s, String p, int[] removable, int k) {
        boolean[] gone = new boolean[s.length()];
        for (int i = 0; i < k; i++) {
            gone[removable[i]] = true;
        }
        int at = 0;
        for (int i = 0; i < s.length() && at < p.length(); i++) {
            if (!gone[i] && s.charAt(i) == p.charAt(at)) {
                at++;
            }
        }
        return at == p.length();
    }
}
