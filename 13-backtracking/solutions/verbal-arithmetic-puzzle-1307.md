# 1307 Verbal Arithmetic Puzzle

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

The input is a list of words and a result. The answer is true when every letter can take a digit from zero to nine so that the words add up to the result, with different letters on different digits and no word or result starting with a zero.

![Diagram: Finish a column, check it](../diagrams/sudoku-solution-1307.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Letters of the words and the result"] --> B["Work from the rightmost column"]
 B --> C["Assign a digit to each letter of the column"]
 C --> D["Add the column with the carry"]
 D --> E["A wrong column is refused at once"]
 E --> F["The last carry must be zero"]
```

</details>

## Approach

The search assigns letters column by column, starting at the rightmost. When every letter of a column has a digit, the column is added with the carry from the right and the last digit of that sum must equal the digit of the result's letter in the same column. The carry goes on to the next column, and the search succeeds when the columns run out with a carry of zero.

The column check is what keeps the search small. A sudoku can only refuse a digit that clashes; this problem can refuse a whole column as soon as its letters are assigned, which cuts the tree far earlier. The letters of a column are ordered as they appear from the words and then the result, so a letter that appears twice in the column is assigned once.

Two rules are checked at assignment time: a letter that starts a word or the result may not take zero, and no digit may be used twice.

```java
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
```

## Cost

The work is the number of partial assignments the search walks, which the column check keeps far below ten factorial for the official limits of five words and a result of at most seven letters. The memory is one digit per letter and one flag per digit.

## What the tests check

The official cases of SEND and MORE against MONEY which can be solved, SIX, SEVEN and SEVEN against TWENTY which can, and LEET and CODE against POINT which cannot, a single letter sum, a word longer than the result which cannot be solved, a rejected empty list of words and a rejected empty result, and forty random small cases compared with a permutation search that assigns every letter and evaluates the whole equation at the end. The practice page says the column check is the row's constraint read one column at a time.
