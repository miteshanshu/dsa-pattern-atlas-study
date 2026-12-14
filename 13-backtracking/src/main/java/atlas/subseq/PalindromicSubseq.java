package atlas.subseq;

/** Problem 1930: how many distinct palindromes of length three are subsequences of the string. */
public final class PalindromicSubseq {
    private PalindromicSubseq() { }

    public static int countPalindromicSubsequence(String s) {
        if (s == null) {
            throw new IllegalArgumentException("s is required");
        }
        int[] first = new int[26];
        int[] last = new int[26];
        for (int c = 0; c < 26; c++) {
            first[c] = -1;
            last[c] = -1;
        }
        for (int i = 0; i < s.length(); i++) {
            int letter = s.charAt(i) - 'a';
            if (first[letter] < 0) {
                first[letter] = i;
            }
            last[letter] = i;
        }
        int total = 0;
        for (int c = 0; c < 26; c++) {
            if (first[c] < 0 || last[c] - first[c] < 2) {
                continue;
            }
            boolean[] between = new boolean[26];
            for (int i = first[c] + 1; i < last[c]; i++) {
                between[s.charAt(i) - 'a'] = true;
            }
            for (int d = 0; d < 26; d++) {
                if (between[d]) {
                    total++;
                }
            }
        }
        return total;
    }
}
