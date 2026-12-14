# Solution: Break a Palindrome (1328)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1328](../diagrams/palindrome-solution-1328.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take the palindrome"] --> B
 B["Read only the first half"] --> C
 C["Find the first item not a"] --> D
 D["Change it to a"] --> E
 E["Else change the last item to b"]
```

</details>

## Problem and contract

[Problem 1328](https://leetcode.com/problems/break-a-palindrome/) gives a palindromic string `palindrome` of lowercase letters. Replace exactly one character so that the result is not a palindrome and is the smallest possible in dictionary order, and return it, or an empty string if that is impossible. Official examples: `abccba` gives `aaccba`, and `a` gives an empty string. Official constraints: `1 <= palindrome.length <= 1000` and the text has only lowercase letters.

## Approach

The result must be smaller than any other change, so change the earliest item that can become a smaller letter. In the first half, the first item that is not `a` becomes `a`. The result is not a palindrome, because the mirror item is the old letter, which is not `a`. Only the first half is read, because a change at a later position gives a larger text than a change at an earlier one. The middle item of an odd length is left out, because changing it keeps the text a palindrome. If every item of the first half is `a`, then the whole text is `a` apart from at most the middle item, and the last item becomes `b`. A text of one item cannot be broken, so it returns an empty string.

## Native code

```java
/** Standalone solution: in a palindrome the second half mirrors the first, so only the first half is read. The first letter there that is not a is changed to a. If the first half is all a, the last letter is changed to b. A single letter cannot be broken. */
public final class BreakPalindrome {
    public String breakPalindrome(String palindrome) {
        int n = palindrome.length();
        if (n == 1) return "";
        int at = firstNotA(palindrome, 0, n / 2);
        char[] chars = palindrome.toCharArray();
        if (at < 0) chars[n - 1] = 'b';
        else chars[at] = 'a';
        return new String(chars);
    }

    private int firstNotA(String s, int i, int half) {
        if (i >= half) return -1;
        if (s.charAt(i) != 'a') return i;
        return firstNotA(s, i + 1, half);
    }
}
```

## Complexity

Time O(n) to copy the text and scan half of it. Space O(n), with at most 500 calls waiting. The scan is a plain recursion with one index, so it is a loop in disguise.

## What was tested

The official examples above, `aa` giving `ab`, `aba` giving `abb`, 3000 random palindromes of up to 11 items against a search that tries every position and every letter, and a text of 1000 `a`, in the module tests, plus 30000 random cases from a separate harness (seed 1044).

## Mistakes to avoid

- Changing the middle of an odd length. It leaves a palindrome.
- Reading the whole text. The first half is enough, and the second half only has larger changes.
- Changing to `b` too early. Do that only when the first half is all `a`.
- Forgetting the text of one item, which has no answer.
