package atlas.dupback;

import java.util.Arrays;

/** Problem 2506: the number of pairs of words that hold the same letters. The letters of a word are sorted and the repeats dropped, so equal keys mean equal letter sets. */
public final class SimilarStrings {
    private SimilarStrings() { }

    /** The most words accepted by the official constraints. */
    public static final int LIMIT = 100;

    public static int count(String[] words) {
        if (words == null || words.length < 1 || words.length > LIMIT) throw new IllegalArgumentException("need 1 to 100 words");
        String[] keys = new String[words.length];
        for (int i = 0; i < words.length; i++) keys[i] = key(words[i]);
        int total = 0;
        for (int i = 0; i < keys.length; i++) {
            for (int j = i + 1; j < keys.length; j++) if (keys[i].equals(keys[j])) total++;
        }
        return total;
    }

    /** The sorted letters of a word with every repeat dropped. */
    static String key(String word) {
        if (word == null || word.isEmpty() || word.length() > 100) throw new IllegalArgumentException("need a word of 1 to 100 letters");
        char[] letters = word.toCharArray();
        for (char ch : letters) if (ch < 'a' || ch > 'z') throw new IllegalArgumentException("only lowercase letters");
        Arrays.sort(letters);
        StringBuilder key = new StringBuilder();
        for (int i = 0; i < letters.length; i++) {
            if (i == 0 || letters[i] != letters[i - 1]) key.append(letters[i]);
        }
        return key.toString();
    }
}
