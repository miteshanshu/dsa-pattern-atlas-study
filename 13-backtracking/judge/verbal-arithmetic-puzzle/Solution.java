import java.util.ArrayList;
import java.util.List;

class Solution {
    public boolean isSolvable(String[] words, String result) {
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
            for (String word : words) {
                int at = word.length() - 1 - index;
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
            int at = result.length() - 1 - index;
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

    private boolean assign(List<List<Integer>> columns, int column, int position, int carry, int[] digit,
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
        int total = carry;
        for (String word : words) {
            int at = word.length() - 1 - column;
            if (at >= 0) {
                total += digit[word.charAt(at) - 'A'];
            }
        }
        int expected = digit[result.charAt(result.length() - 1 - column) - 'A'];
        if (expected < 0 || total % 10 != expected) {
            return false;
        }
        return assign(columns, column + 1, 0, total / 10, digit, used, leading, words, result);
    }
}
