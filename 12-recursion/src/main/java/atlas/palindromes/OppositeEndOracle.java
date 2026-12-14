package atlas.palindromes;

/** Loop and search oracles for the opposite-end lesson: the same answers without the recursion of the solutions. */
public final class OppositeEndOracle {
    private OppositeEndOracle() { }

    /** A palindrome test by comparing the text with its reverse. */
    public static boolean byReverse(String s) {
        return new StringBuilder(s).reverse().toString().equals(s);
    }

    /** The same test with two indices in a loop. */
    public static boolean byLoop(String s) {
        for (int i = 0, j = s.length() - 1; i < j; i++, j--) if (s.charAt(i) != s.charAt(j)) return false;
        return true;
    }

    /** The test after keeping only letters and digits in lower case. */
    public static boolean byFilter(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) if (Character.isLetterOrDigit(c)) sb.append(Character.toLowerCase(c));
        return byReverse(sb.toString());
    }

    /** The fewest removals of palindromic subsequences for a string of a and b, by testing the reverse. */
    public static int removalsByReverse(String s) {
        if (s.isEmpty()) return 0;
        return byReverse(s) ? 1 : 2;
    }

    /** The smallest non-palindrome reached by changing exactly one letter, by trying every position and letter. Empty when none exists. */
    public static String breakByTrying(String s) {
        String best = "";
        for (int i = 0; i < s.length(); i++) {
            for (char c = 'a'; c <= 'z'; c++) {
                if (c == s.charAt(i)) continue;
                String t = s.substring(0, i) + c + s.substring(i + 1);
                if (byReverse(t)) continue;
                if (best.isEmpty() || t.compareTo(best) < 0) best = t;
            }
        }
        return best;
    }

    /** The closest palindrome to n other than n, by scanning outward one step at a time. Only for small n. */
    public static String closestByScan(long n) {
        for (long d = 1; ; d++) {
            boolean below = n - d >= 0 && byReverse(Long.toString(n - d));
            if (below) return Long.toString(n - d);
            if (byReverse(Long.toString(n + d))) return Long.toString(n + d);
        }
    }
}
