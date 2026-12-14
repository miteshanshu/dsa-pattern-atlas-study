package atlas.subsequences;

/** Standalone solution: one call decides one word, either leaves it out or picks it when the letters left can spell it, and the call returns the best score of the words that are decided from there on. The count of each letter is spent when a word is picked and given back when the call returns. */
public final class WordScore {
    public int maxScoreWords(String[] words, char[] letters, int[] score) {
        int[] left = new int[26];
        for (char c : letters) left[c - 'a']++;
        return best(words, score, left, 0);
    }

    private int best(String[] words, int[] score, int[] left, int index) {
        if (index == words.length) return 0;
        int skip = best(words, score, left, index + 1);
        int gain = 0;
        boolean fits = true;
        for (char c : words[index].toCharArray()) {
            left[c - 'a']--;
            gain += score[c - 'a'];
            if (left[c - 'a'] < 0) fits = false;
        }
        int pick = fits ? gain + best(words, score, left, index + 1) : 0;
        for (char c : words[index].toCharArray()) left[c - 'a']++;
        return Math.max(skip, pick);
    }
}
