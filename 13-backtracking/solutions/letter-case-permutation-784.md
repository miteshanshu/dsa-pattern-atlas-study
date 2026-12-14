# 784 Letter Case Permutation

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

Given a text of letters and digits, return every string that can be made by changing each letter to lowercase or uppercase. The text has 1 to 12 characters. The order of the answer is not fixed.

Example 1: a1b2 gives a1b2, a1B2, A1b2 and A1B2.
Example 2: 3z4 gives 3z4 and 3Z4.

![Diagram: 784 Letter Case Permutation](../diagrams/generate-all-subsets-solution-784.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read one character"] --> B
 B["A letter has two forms"] --> C
 C["A digit has one form"] --> D
 D["Fill the place and recurse"] --> E
 E["After the last character"] --> F
 F["Keep the built string"]
```

</details>

## Hints

<details>
<summary>Hint 1</summary>

Each position of the text contributes one character to the answer, so the recursion walks the positions from left to right.

</details>

<details>
<summary>Hint 2</summary>

A letter has two possible characters and a digit has one. That is a pick or not pick choice, with a single branch for a digit.

</details>

<details>
<summary>Hint 3</summary>

Build the answer in a character array of the same length, so a complete answer is one copy of that array.

</details>

<details>
<summary>Hint 4</summary>

At the end of the text the array holds one complete string, so keep a copy of it.

</details>

<details>
<summary>Hint 5</summary>

The two forms of a letter can be found by adding or subtracting the distance between a lowercase letter and its uppercase form.

</details>

<details>
<summary>Hint 6</summary>

Use the lowercase form first if the answer should come out in the order of the examples.

</details>

<details>
<summary>Hint 7</summary>

The number of answers is 2 to the number of letters, so a text of 12 letters gives 4096 strings.

</details>

<details>
<summary>Hint 8</summary>

Digits do not branch, so a text of digits only has exactly one answer.

</details>

<details>
<summary>Hint 9</summary>

A text of 12 characters needs 13 calls on one path, so the stack is safe.

</details>

## The solution

```java
import java.util.ArrayList;
import java.util.List;

/** Exact judge adapter: every letter is a pick or not pick choice between its lowercase and uppercase form, and a digit has one branch. */
class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> out = new ArrayList<>();
        walk(s, 0, new char[s.length()], out);
        return out;
    }

    private void walk(String s, int i, char[] current, List<String> out) {
        if (i == s.length()) {
            out.add(new String(current));
            return;
        }
        char ch = s.charAt(i);
        if (Character.isLetter(ch)) {
            current[i] = Character.toLowerCase(ch);
            walk(s, i + 1, current, out);
            current[i] = Character.toUpperCase(ch);
            walk(s, i + 1, current, out);
        } else {
            current[i] = ch;
            walk(s, i + 1, current, out);
        }
    }
}
```

## Why it is correct

The recursion fills the positions from left to right, and at each position it tries every allowed character for that position. A complete answer is therefore a text of the same length in which every letter is in one of its two forms and every digit is unchanged. Two different choices differ at some position, so they give different strings, and every allowed string is one path. So the answer holds every allowed string exactly once.

## Cost

With L letters the recursion makes 2 to the L complete answers and copies a string of n characters for each, so the time is O(2 to the L times n) and the space beyond the answer is the depth, which is n. The lesson calls this the pick or not pick form with a single branch for a digit, which is why the count is 2 to the L and not 2 to the n.

## The honest edges

There is no table and no memoization here, because every answer is a different string and each is produced once. The answer itself is the list of strings, so the memory is the size of the answer.
