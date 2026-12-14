# Solution: Letter Combinations of a Phone Number (17)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 17](../diagrams/multiple-recursive-choices-solution-17.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start at the first digit"] --> B
 B["Past the last digit: record"] --> C
 C["Take the letters of this key"] --> D
 D["Add a letter, call for the next digit"] --> E
 E["Take the letter off again"]
```

</details>

## Problem and contract

[Problem 17](https://leetcode.com/problems/letter-combinations-of-a-phone-number/) gives a string of digits from 2 to 9 and asks for all letter combinations that the number could represent, in any order. The digits map to letters as on a telephone: 2 is `abc`, 3 is `def`, 4 is `ghi`, 5 is `jkl`, 6 is `mno`, 7 is `pqrs`, 8 is `tuv` and 9 is `wxyz`. Official examples: `23` gives the nine words `ad`, `ae`, `af`, `bd`, `be`, `bf`, `cd`, `ce` and `cf`, and `2` gives the three words `a`, `b` and `c`. Official constraints: 1 to 4 digits, each from 2 to 9.

## Approach

A call fills the place of one digit. It looks up the letters of that key and loops over them in order. For each letter it adds the letter to the shared word, makes one call for the next digit and takes the letter off. A call past the last digit records a copy of the word. This is the lesson with the letters of a key as the choices. The calls are `1 + k1 + k1 * k2 + ...` for the letters per key, at most 341 for 4 digits by the official limit, and the depth is at most 5. The solution returns an empty list for an empty string, which the official limits do not allow.

## Native code

```java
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
```

## Complexity

Time O(4^n * n) for `n` digits, since there are at most `4^n` words and each is copied. Space O(n) for the calls and the word, plus the answer.

## What was tested

The official examples above, the empty string, digits 7 and 9 with 16 words, four 7s with 256 words, and 800 random digit strings against a queue that adds one digit at a time, in the module tests, plus 6000 random strings from a separate harness (seed 1054) against the same kind of queue. The oracle is a different method from the recursion. It is not a submission to an online judge.

## Mistakes to avoid

- Recording the word and not a copy.
- Forgetting to take the letter off, so the next branch starts from a longer word.
- Treating 7 and 9 like the keys with three letters.
- Returning a list with one empty word for an empty string.
- Looping over the digits and not over the letters of the key.
