package atlas.choices;

import java.util.ArrayList;
import java.util.List;

/** Recursive decision tree exploration. A call fills one position of a word. It tries each letter of the alphabet in order. It skips a letter that the rule forbids, adds the letter to the word, makes one call for the next position, and takes the letter off again. A call for the position n has chosen every letter and records a copy of the word. */
public final class DecisionTree {
    private DecisionTree() { }

    /** Every word of length n over the letters of the alphabet, in alphabet order. When noRepeat is true, no two neighbouring letters are equal. A length of 0 gives one empty word. */
    public static List<String> words(String alphabet, int n, boolean noRepeat) {
        check(alphabet, n);
        List<String> found = new ArrayList<>();
        fill(alphabet, n, noRepeat, new StringBuilder(), found);
        return found;
    }

    private static void fill(String alphabet, int n, boolean noRepeat, StringBuilder word, List<String> found) {
        if (word.length() == n) {
            found.add(word.toString());
            return;
        }
        for (int i = 0; i < alphabet.length(); i++) {
            char c = alphabet.charAt(i);
            if (noRepeat && word.length() > 0 && word.charAt(word.length() - 1) == c) continue;
            word.append(c);
            fill(alphabet, n, noRepeat, word, found);
            word.setLength(word.length() - 1);
        }
    }

    /** The number of calls that the same search makes, counted by running it. The first call is for position 0, and a letter that the rule forbids makes no call. */
    public static long callsByRunning(String alphabet, int n, boolean noRepeat) {
        check(alphabet, n);
        long[] calls = new long[1];
        count(alphabet, n, noRepeat, new StringBuilder(), calls);
        return calls[0];
    }

    private static void count(String alphabet, int n, boolean noRepeat, StringBuilder word, long[] calls) {
        calls[0]++;
        if (word.length() == n) return;
        for (int i = 0; i < alphabet.length(); i++) {
            char c = alphabet.charAt(i);
            if (noRepeat && word.length() > 0 && word.charAt(word.length() - 1) == c) continue;
            word.append(c);
            count(alphabet, n, noRepeat, word, calls);
            word.setLength(word.length() - 1);
        }
    }

    private static void check(String alphabet, int n) {
        if (alphabet == null || alphabet.isEmpty()) throw new IllegalArgumentException("empty alphabet");
        if (n < 0) throw new IllegalArgumentException("negative length");
    }
}
