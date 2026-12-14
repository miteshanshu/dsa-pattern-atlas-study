import java.util.Objects;




/** Exact first occurrence in UTF-16 code units, with String.indexOf empty semantics. */
final class SubstringSearch {
    private SubstringSearch() { }
    private static void validate(String text, String pattern) {
        Objects.requireNonNull(text, "text");
        Objects.requireNonNull(pattern, "pattern");
    }
    private static boolean equalAt(String text, String pattern, int start) {
        for (int j = 0; j < pattern.length(); j++)
            if (text.charAt(start + j) != pattern.charAt(j)) return false;
        return true;
    }
    public static int bruteForce(String text, String pattern) {
        validate(text, pattern);
        if (pattern.isEmpty()) return 0;
        for (int start = 0; start <= text.length() - pattern.length(); start++)
            if (equalAt(text, pattern, start)) return start;
        return -1;
    }
    /** Longest proper border at every ending position. O(m) time and space. */
    public static int[] prefixFunction(String pattern) {
        Objects.requireNonNull(pattern, "pattern");
        int[] pi = new int[pattern.length()];
        for (int i = 1; i < pattern.length(); i++) {
            int j = pi[i - 1];
            while (j > 0 && pattern.charAt(i) != pattern.charAt(j)) j = pi[j - 1];
            if (pattern.charAt(i) == pattern.charAt(j)) j++;
            pi[i] = j;
        }
        return pi;
    }
    public static int kmp(String text, String pattern) {
        validate(text, pattern);
        if (pattern.isEmpty()) return 0;
        if (pattern.length() > text.length()) return -1;
        int[] pi = prefixFunction(pattern);
        int matched = 0;
        for (int i = 0; i < text.length(); i++) {
            while (matched > 0 && text.charAt(i) != pattern.charAt(matched))
                matched = pi[matched - 1];
            if (text.charAt(i) == pattern.charAt(matched)) matched++;
            if (matched == pattern.length()) return i - matched + 1;
        }
        return -1;
    }
    /** z[0]=0 by convention; other cells count agreement with the whole prefix. */
    public static int[] zFunction(String value) {
        Objects.requireNonNull(value, "value");
        int[] units = new int[value.length()];
        for (int i = 0; i < units.length; i++) units[i] = value.charAt(i);
        return zUnits(units);
    }
    private static int[] zUnits(int[] units) {
        int[] z = new int[units.length];
        int left = 0, right = 0;
        for (int i = 1; i < units.length; i++) {
            if (i < right) z[i] = Math.min(right - i, z[i - left]);
            while (z[i] < units.length - i && units[z[i]] == units[i + z[i]]) z[i]++;
            if (i + z[i] > right) { left = i; right = i + z[i]; }
        }
        return z;
    }
    public static int zSearch(String text, String pattern) {
        validate(text, pattern);
        int m = pattern.length();
        if (m == 0) return 0;
        if (m > text.length()) return -1;
        int total = Math.addExact(Math.addExact(m, 1), text.length());
        int[] joined = new int[total];
        for (int i = 0; i < m; i++) joined[i] = pattern.charAt(i);
        joined[m] = -1; // Impossible UTF-16 unit, unlike any chosen char delimiter.
        for (int i = 0; i < text.length(); i++) joined[m + 1 + i] = text.charAt(i);
        int[] z = zUnits(joined);
        for (int i = m + 1; i < total; i++) if (z[i] >= m) return i - m - 1;
        return -1;
    }
    public static int rabinKarp(String text, String pattern) {
        return rabinKarpWithModulus(text, pattern, 1_000_000_007L);
    }
    // Small moduli let tests force collisions. Every candidate is verified exactly.
    static int rabinKarpWithModulus(String text, String pattern, long modulus) {
        validate(text, pattern);
        if (modulus < 2 || modulus > 1_000_000_007L)
            throw new IllegalArgumentException("unsupported modulus");
        int m = pattern.length(), n = text.length();
        if (m == 0) return 0;
        if (m > n) return -1;
        long base = 65_537L, power = 1, target = 0, window = 0;
        for (int i = 1; i < m; i++) power = power * base % modulus;
        for (int i = 0; i < m; i++) {
            target = (target * base + pattern.charAt(i) + 1L) % modulus;
            window = (window * base + text.charAt(i) + 1L) % modulus;
        }
        for (int start = 0; start <= n - m; start++) {
            if (target == window && equalAt(text, pattern, start)) return start;
            if (start < n - m) {
                long outgoing = (text.charAt(start) + 1L) * power % modulus;
                window = (window - outgoing + modulus) % modulus;
                window = (window * base + text.charAt(start + m) + 1L) % modulus;
            }
        }
        return -1;
    }
}

class Solution { public int strStr(String haystack, String needle) { return SubstringSearch.kmp(haystack,needle); } }
