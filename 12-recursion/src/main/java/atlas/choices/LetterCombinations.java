package atlas.choices;

import java.util.ArrayList;
import java.util.List;

/** Standalone solution: a call fills the position of one digit. It tries each letter of that digit in order, adds it to the word, makes one call for the next digit and takes the letter off again. A call past the last digit records a copy of the word. */
public final class LetterCombinations {
    private static final String[] KEYS = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public List<String> letterCombinations(String digits) {
        List<String> found = new ArrayList<>();
        if (digits.isEmpty()) return found;
        fill(digits, 0, new StringBuilder(), found);
        return found;
    }

    private void fill(String digits, int position, StringBuilder word, List<String> found) {
        if (position == digits.length()) {
            found.add(word.toString());
            return;
        }
        String keys = KEYS[digits.charAt(position) - '0'];
        for (int i = 0; i < keys.length(); i++) {
            word.append(keys.charAt(i));
            fill(digits, position + 1, word, found);
            word.setLength(word.length() - 1);
        }
    }
}
