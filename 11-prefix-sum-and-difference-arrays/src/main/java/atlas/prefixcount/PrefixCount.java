package atlas.prefixcount;

import java.util.Objects;

/** Prefix count arrays: one running count per category, so any range count is a subtraction of two cells. */
public final class PrefixCount {
    private PrefixCount() { }

    /** The table for lowercase letters: table[c][i] counts letter 'a' + c in s[0..i-1]. */
    public static int[][] letterTable(String s) {
        Objects.requireNonNull(s, "s");
        int[][] table = new int[26][s.length() + 1];
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch < 'a' || ch > 'z') throw new IllegalArgumentException("lowercase letters only");
            for (int c = 0; c < 26; c++) table[c][i + 1] = table[c][i];
            table[ch - 'a'][i + 1]++;
        }
        return table;
    }

    /** How many times letter 'a' + c appears in the inclusive range [l, r]. */
    public static int letterCount(int[][] table, int c, int l, int r) {
        Objects.requireNonNull(table, "table");
        if (c < 0 || c >= table.length) throw new IllegalArgumentException("category outside the table");
        int n = table[c].length - 1;
        if (l < 0 || r < l || r >= n) throw new IllegalArgumentException("range outside the string");
        return table[c][r + 1] - table[c][l];
    }

    /** How many letters appear an odd number of times in the inclusive range [l, r]. */
    public static int oddLetters(int[][] table, int l, int r) {
        int odd = 0;
        for (int c = 0; c < table.length; c++) odd += letterCount(table, c, l, r) & 1;
        return odd;
    }

    /** One category as a single running count: prefix[i] counts characters equal to mark in s[0..i-1]. */
    public static int[] categoryPrefix(String s, char mark) {
        Objects.requireNonNull(s, "s");
        int[] prefix = new int[s.length() + 1];
        for (int i = 0; i < s.length(); i++) prefix[i + 1] = prefix[i] + (s.charAt(i) == mark ? 1 : 0);
        return prefix;
    }

    /** How many marked characters sit in the inclusive range [l, r]. */
    public static int rangeCount(int[] prefix, int l, int r) {
        Objects.requireNonNull(prefix, "prefix");
        if (l < 0 || r < l || r + 1 >= prefix.length) throw new IllegalArgumentException("range outside the string");
        return prefix[r + 1] - prefix[l];
    }

    /** The exact worked example from the lesson, exposed for tests. */
    static int[] lessonPrefix() {
        return categoryPrefix("ab|ab|b", 'b');
    }

    static {
        if (!java.util.Arrays.equals(new int[] {0, 0, 1, 1, 1, 2, 2, 3}, lessonPrefix())) {
            throw new AssertionError("lesson drift");
        }
    }
}
