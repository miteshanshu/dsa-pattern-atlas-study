package atlas.prefixcount;

/** Standalone solution: count words by smallest-letter frequency, then suffix sums answer each query. */
public final class CompareFrequencies {
    private static int smallestFrequency(String w) {
        int[] freq = new int[26];
        for (int i = 0; i < w.length(); i++) freq[w.charAt(i) - 'a']++;
        for (int c = 0; c < 26; c++) if (freq[c] > 0) return freq[c];
        throw new IllegalArgumentException("empty word");
    }

    public int[] numSmallerByFrequency(String[] queries, String[] words) {
        int[] byFrequency = new int[12];
        for (String w : words) byFrequency[smallestFrequency(w)]++;
        int[] greater = new int[12];
        for (int f = 10; f >= 0; f--) greater[f] = greater[f + 1] + byFrequency[f + 1];
        int[] answer = new int[queries.length];
        for (int q = 0; q < queries.length; q++) answer[q] = greater[smallestFrequency(queries[q])];
        return answer;
    }
}
