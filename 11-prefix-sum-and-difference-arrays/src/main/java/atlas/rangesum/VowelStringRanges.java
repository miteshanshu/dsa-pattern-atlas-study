package atlas.rangesum;

/** Standalone solution: prefix counts of words that start and end with a vowel, one subtraction per query. */
public final class VowelStringRanges {
    public int[] vowelStrings(String[] words, int[][] queries) {
        int[] count = new int[words.length + 1];
        for (int i = 0; i < words.length; i++) {
            String w = words[i];
            boolean ok = "aeiou".indexOf(w.charAt(0)) >= 0 && "aeiou".indexOf(w.charAt(w.length() - 1)) >= 0;
            count[i + 1] = count[i] + (ok ? 1 : 0);
        }
        int[] ans = new int[queries.length];
        for (int q = 0; q < queries.length; q++) ans[q] = count[queries[q][1] + 1] - count[queries[q][0]];
        return ans;
    }
}
