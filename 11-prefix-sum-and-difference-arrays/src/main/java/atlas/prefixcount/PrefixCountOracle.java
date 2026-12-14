package atlas.prefixcount;

import java.util.Objects;

/** Direct scan oracle for prefix count arrays: walk the range and count, no table. */
public final class PrefixCountOracle {
    private PrefixCountOracle() { }

    /** How many times letter 'a' + c appears in s[l..r], by scanning the range. */
    public static int letterCount(String s, int c, int l, int r) {
        Objects.requireNonNull(s, "s");
        if (l < 0 || r < l || r >= s.length()) throw new IllegalArgumentException("range outside the string");
        int count = 0;
        for (int i = l; i <= r; i++) if (s.charAt(i) - 'a' == c) count++;
        return count;
    }

    /** How many letters appear an odd number of times in s[l..r], by scanning the range. */
    public static int oddLetters(String s, int l, int r) {
        int odd = 0;
        for (int c = 0; c < 26; c++) odd += letterCount(s, c, l, r) & 1;
        return odd;
    }

    /** How many marked characters sit in s[l..r], by scanning the range. */
    public static int rangeCount(String s, char mark, int l, int r) {
        Objects.requireNonNull(s, "s");
        if (l < 0 || r < l || r >= s.length()) throw new IllegalArgumentException("range outside the string");
        int count = 0;
        for (int i = l; i <= r; i++) if (s.charAt(i) == mark) count++;
        return count;
    }
}
