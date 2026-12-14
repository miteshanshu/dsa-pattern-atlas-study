[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 2002. Maximum Product of the Lengths of Two Palindromic Subsequences

Medium. Two disjoint subsequences of one text, both palindromes, with the largest product of their lengths. Disjoint means the two subsequences do not pick a character at the same position.

## The solution

Every position is given to the first subsequence, to the second, or to neither, so the search branches three ways per letter and checks the two built texts when the letters run out. Both must read the same forwards and backwards, and the product of their lengths is kept when it is larger than the best so far.

For the published example leetcodecom the best pair is ete and cdc, which gives three times three, so the answer is nine. The limit is twelve letters, so the search has at most three to the twelfth leaves, which is five hundred and thirty one thousand four hundred and forty one.

## What it costs

The work is the number of leaves, which is three to the n, and each leaf costs one read of each built text. The memory is the two builders plus the recursion, whose depth is the length of the text, so twelve frames at most.

## How it relates to the row

This is the row's branching shape without the cut. The row chooses the end of the next piece, so its choices are lengths over one text; this problem chooses an owner for each letter, so its choices are over positions. The palindrome test is the same test, and here it runs once at the end on the two texts that were built instead of on each piece as it is taken.

![Diagram: Maximum product](../diagrams/palindrome-partition-solution-2002.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One letter: three choices"] --> B["Give it to the first"]
 B --> C["Give it to the second"]
 C --> D["Give it to neither"]
 D --> E["Both read both ways"]
 E --> F["Keep the product"]
```

</details>

## The accepted source

```java
class Solution {
    public int maxProduct(String s) {
        return step(s, 0, new StringBuilder(), new StringBuilder());
    }

    private int step(String s, int index, StringBuilder first, StringBuilder second) {
        if (index == s.length()) {
            if (!reads(first) || !reads(second)) {
                return 0;
            }
            return first.length() * second.length();
        }
        char letter = s.charAt(index);
        int best = step(s, index + 1, first, second);
        first.append(letter);
        best = Math.max(best, step(s, index + 1, first, second));
        first.setLength(first.length() - 1);
        second.append(letter);
        best = Math.max(best, step(s, index + 1, first, second));
        second.setLength(second.length() - 1);
        return best;
    }

    private boolean reads(CharSequence text) {
        for (int i = 0; i < text.length() / 2; i++) {
            if (text.charAt(i) != text.charAt(text.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }
}
```
