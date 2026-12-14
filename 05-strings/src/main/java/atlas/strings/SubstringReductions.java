package atlas.strings;

import java.util.Objects;

/** Two exact-matching reductions. These judge-facing methods require lowercase ASCII. */
public final class SubstringReductions {
    private SubstringReductions() { }
    private static void lowercase(String s) {
        Objects.requireNonNull(s, "input");
        for (int i = 0; i < s.length(); i++)
            if (s.charAt(i) < 'a' || s.charAt(i) > 'z')
                throw new IllegalArgumentException("expected lowercase English letters");
    }
    /** O(a.length+b.length) time, O(b.length) space; no repeated text allocation. */
    public static int repeatedStringMatch(String a, String b) {
        lowercase(a); lowercase(b);
        if (a.isEmpty() || b.isEmpty()) throw new IllegalArgumentException("nonempty inputs required");
        int[] pi = SubstringSearch.prefixFunction(b);
        int matched = 0;
        long limit = (long)a.length() + b.length() - 1;
        for (long i = 0; i < limit; i++) {
            char c = a.charAt((int)(i % a.length()));
            while (matched > 0 && c != b.charAt(matched)) matched = pi[matched - 1];
            if (c == b.charAt(matched)) matched++;
            if (matched == b.length()) return Math.toIntExact((i + 1 + a.length() - 1) / a.length());
        }
        return -1;
    }
    /** O(n) time and space, including the returned string. Empty input is allowed. */
    public static String shortestPalindrome(String s) {
        lowercase(s);
        if (s.isEmpty()) return s;
        int[] pi = SubstringSearch.prefixFunction(s);
        int matched = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            char c = s.charAt(i);
            while (matched > 0 && c != s.charAt(matched)) matched = pi[matched - 1];
            if (c == s.charAt(matched)) matched++;
        }
        int size = Math.addExact(s.length(), s.length() - matched);
        StringBuilder out = new StringBuilder(size);
        for (int i = s.length() - 1; i >= matched; i--) out.append(s.charAt(i));
        return out.append(s).toString();
    }
}
