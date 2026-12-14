package atlas.greedy;

/**
 * Counts the splits of a string where the two sides have the same number of distinct characters.
 *
 * <p>One pass records how many distinct characters sit to the right of every position, and a second pass walks
 * the cut from left to right adding characters to the left side, so the comparison at each cut is a lookup
 * rather than a recount.</p>
 */
public final class Q1525 {

    private Q1525() {
    }

    /** How many splits have equal distinct counts on both sides. */
    public static int numSplits(String s) {
        int[] right = new int[26];
        int rightCount = 0;
        for (int i = 0; i < s.length(); i++) {
            if (right[s.charAt(i) - 'a']++ == 0) {
                rightCount++;
            }
        }
        int[] left = new int[26];
        int leftCount = 0;
        int splits = 0;
        for (int i = 0; i < s.length() - 1; i++) {
            int c = s.charAt(i) - 'a';
            if (left[c]++ == 0) {
                leftCount++;
            }
            if (--right[c] == 0) {
                rightCount--;
            }
            if (leftCount == rightCount) {
                splits++;
            }
        }
        return splits;
    }

    /** The same count by recounting both sides at every cut. */
    public static int brute(String s) {
        int splits = 0;
        for (int cut = 1; cut < s.length(); cut++) {
            if (distinct(s.substring(0, cut)) == distinct(s.substring(cut))) {
                splits++;
            }
        }
        return splits;
    }

    private static int distinct(String part) {
        boolean[] seen = new boolean[26];
        int count = 0;
        for (int i = 0; i < part.length(); i++) {
            if (!seen[part.charAt(i) - 'a']) {
                seen[part.charAt(i) - 'a'] = true;
                count++;
            }
        }
        return count;
    }
}
