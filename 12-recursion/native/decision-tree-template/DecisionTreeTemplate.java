import java.util.ArrayList;
import java.util.List;

/** Template: recursive decision tree exploration. A call fills one position of a word. It tries each letter of the alphabet in order, skips a letter that the rule forbids, adds the letter, makes one call for the next position, and takes the letter off again. A call that has filled every position records a copy of the word. */
public final class DecisionTreeTemplate {
    private DecisionTreeTemplate() { }

    /** Every word of length n over the letters of the alphabet, in alphabet order. When noRepeat is true, no two neighbouring letters are equal. A length of 0 gives one empty word. */
    public static List<String> words(String alphabet, int n, boolean noRepeat) {
        if (alphabet == null || alphabet.isEmpty()) throw new IllegalArgumentException("empty alphabet");
        if (n < 0) throw new IllegalArgumentException("negative length");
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
}
