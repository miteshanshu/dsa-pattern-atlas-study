package atlas.window;

/** Standalone solution: count substrings made only of vowels that hold all five vowels. */
public final class VowelSubstringsWindow {
    private static boolean vowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }

    /** Substrings of word[from, to) that use at most four distinct vowels. */
    private int atMostFour(String word, int from, int to) {
        int[] freq = new int[26];
        int distinct = 0, left = from, total = 0;
        for (int right = from; right < to; right++) {
            if (freq[word.charAt(right) - 'a']++ == 0) distinct++;
            while (distinct > 4) {
                if (--freq[word.charAt(left++) - 'a'] == 0) distinct--;
            }
            total += right - left + 1;
        }
        return total;
    }

    public int countVowelSubstrings(String word) {
        int total = 0, n = word.length(), i = 0;
        while (i < n) {
            if (!vowel(word.charAt(i))) { i++; continue; }
            int j = i;
            while (j < n && vowel(word.charAt(j))) j++;
            int len = j - i;
            total += len * (len + 1) / 2 - atMostFour(word, i, j);
            i = j;
        }
        return total;
    }
}
