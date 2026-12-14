/** Template: prefix count arrays keep a running count per category, so any range count is two cells subtracted. */
public final class PrefixCountTemplate {
    private PrefixCountTemplate() { }

    /** The table for lowercase letters: table[c][i] counts letter 'a' + c in s[0..i-1]. */
    public static int[][] letterTable(String s) {
        int[][] table = new int[26][s.length() + 1];
        for (int i = 0; i < s.length(); i++) {
            for (int c = 0; c < 26; c++) table[c][i + 1] = table[c][i];
            table[s.charAt(i) - 'a'][i + 1]++;
        }
        return table;
    }

    /** How many times letter 'a' + c appears in the inclusive range [l, r]. */
    public static int letterCount(int[][] table, int c, int l, int r) {
        return table[c][r + 1] - table[c][l];
    }

    /** One category as a single running count: prefix[i] counts characters equal to mark in s[0..i-1]. */
    public static int[] categoryPrefix(String s, char mark) {
        int[] prefix = new int[s.length() + 1];
        for (int i = 0; i < s.length(); i++) prefix[i + 1] = prefix[i] + (s.charAt(i) == mark ? 1 : 0);
        return prefix;
    }

    /** How many marked characters sit in the inclusive range [l, r]. */
    public static int rangeCount(int[] prefix, int l, int r) {
        return prefix[r + 1] - prefix[l];
    }
}
