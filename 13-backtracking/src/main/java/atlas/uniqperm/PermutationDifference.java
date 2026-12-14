package atlas.uniqperm;

/**
 * Permutation Difference between Two Strings (LeetCode 3146): two strings that hold the same
 * letters once each, and the answer is the total distance every letter travels between them.
 */
public final class PermutationDifference {
    private PermutationDifference() { }

    /** The sum over the letters of the distance between their positions in s and in t. */
    public static int permutationDifference(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) {
            throw new IllegalArgumentException("s and t must have the same length");
        }
        int[] at = new int[26];
        for (int index = 0; index < t.length(); index++) {
            at[t.charAt(index) - 'a'] = index;
        }
        int total = 0;
        for (int index = 0; index < s.length(); index++) {
            total += Math.abs(index - at[s.charAt(index) - 'a']);
        }
        return total;
    }
}
