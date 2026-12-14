package atlas.sudoku;

import java.util.ArrayList;
import java.util.List;

/**
 * Verbal Arithmetic Puzzle (LeetCode 1307): assign a digit to every letter so that the words add up
 * to the result. The search assigns letters column by column from the right, and after every complete
 * column it checks the sum and the carry, which is the constraint that keeps the search small.
 */
public final class VerbalArithmetic {
    private VerbalArithmetic() { }

    public static boolean isSolvable(String[] words, String result) {
        if (words == null || words.length == 0 || result == null || result.isEmpty()) {
            throw new IllegalArgumentException("words and a result are needed");
        }
        for (String word : words) {
            if (word == null || word.isEmpty()) {
                throw new IllegalArgumentException("every word needs at least one letter");
            }
        }
        int width = result.length();
        for (String word : words) {
            if (word.length() > width) {
                return false;
            }
        }
        boolean[] leading = new boolean[26];
        List<List<Integer>> columns = new ArrayList<>();
        for (int index = 0; index < width; index++) {
            columns.add(new ArrayList<>());
        }
        for (int index = 0; index < width; index++) {
            int fromRight = index;
            for (String word : words) {
                int at = word.length() - 1 - fromRight;
                if (at >= 0) {
                    int letter = word.charAt(at) - 'A';
                    if (at == 0) {
                        leading[letter] = true;
                    }
                    if (!columns.get(index).contains(letter)) {
                        columns.get(index).add(letter);
                    }
                }
            }
            int at = result.length() - 1 - fromRight;
            int letter = result.charAt(at) - 'A';
            if (at == 0) {
                leading[letter] = true;
            }
            if (!columns.get(index).contains(letter)) {
                columns.get(index).add(letter);
            }
        }
        int[] digit = new int[26];
        for (int index = 0; index < 26; index++) {
            digit[index] = -1;
        }
        return assign(columns, 0, 0, 0, digit, new boolean[10], leading, words, result);
    }

    private static boolean assign(List<List<Integer>> columns, int column, int position, int carry, int[] digit,
            boolean[] used, boolean[] leading, String[] words, String result) {
        if (column == columns.size()) {
            return carry == 0;
        }
        List<Integer> letters = columns.get(column);
        if (position < letters.size()) {
            int letter = letters.get(position);
            if (digit[letter] >= 0) {
                return assign(columns, column, position + 1, carry, digit, used, leading, words, result);
            }
            for (int value = 0; value <= 9; value++) {
                if (used[value] || (value == 0 && leading[letter])) {
                    continue;
                }
                digit[letter] = value;
                used[value] = true;
                if (assign(columns, column, position + 1, carry, digit, used, leading, words, result)) {
                    return true;
                }
                used[value] = false;
                digit[letter] = -1;
            }
            return false;
        }
        int total = 0;
        for (String word : words) {
            int at = word.length() - 1 - column;
            if (at >= 0) {
                total += digit[word.charAt(at) - 'A'];
            }
        }
        total += carry;
        int expected = digit[result.charAt(result.length() - 1 - column) - 'A'];
        if (expected < 0 || total % 10 != expected) {
            return false;
        }
        return assign(columns, column + 1, 0, total / 10, digit, used, leading, words, result);
    }
}
