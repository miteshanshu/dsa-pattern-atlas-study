# The contract of the OppositeEndComparison class and the practice classes

[Recursion](../README.md) | [Repository root](../../README.md)

## What OppositeEndComparison promises

In `OppositeEndComparison`, `isPalindrome(text)` returns true when the text reads the same from both ends, for a length from 0 to `2000`. The empty text and a single item are palindromes. The input is not changed. It throws an `IllegalArgumentException` for a longer text.

For an array, `isPalindrome(values)` gives the same answer for numbers, with the same limit.

Also there, `isPalindromeIgnoringOthers(text)` compares only letters and digits and ignores their case. A text with no letter or digit is a palindrome. It accepts the same lengths.

Also there, `firstMismatch(text)` returns `none` for a palindrome, or `mismatch i j` for the first pair of positions, counting from the outside, whose items differ.

Also there, `compareTrace(text)` returns the comparisons in the order they happen, as `compare i j`, ending with the first one that fails. The method `callCount(length)` returns `length / 2 + 1`, the calls on a palindrome. Both reject a length below 0 or above `2000`.

## What the problem classes promise

- In `RemovePalindromicSubsequences`, `removePalindromeSub(s)` returns 0 for an empty text, 1 for a palindrome and 2 otherwise, for a text of only a and b, at most 1000 items by the official limit.
- In `BreakPalindrome`, `breakPalindrome(palindrome)` returns the smallest text that can be reached by changing exactly one letter so that it is no longer a palindrome, or an empty text if that cannot be done. The input is a palindrome of 1 to 1000 lowercase letters by the official limit.
- In `ClosestPalindrome`, `nearestPalindromic(n)` returns the closest palindrome to the number in the text, other than the number itself, and the smaller one on a tie. The text has 1 to 18 digits and no leading zero by the official limit.

The three standalone classes do not call the module class. Each carries its own recursion, so each can be pasted into a judge on its own.

![Diagram: the contract](../diagrams/palindrome-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Reject lengths above the limit"] --> B
 B["Compare the two end items"] --> C
 C["Stop false at the first mismatch"] --> D
 D["Call on the inner range"] --> E
 E["Stop true when the pointers meet"]
```

</details>

## What the classes do not promise

- They do not make a long text safe. A chain of tens of thousands of calls would overflow the stack, so the module class stops at `2000` items.
- They do not skip anything unless the method says so. Only the ignoring method skips items, and then the chain can be as long as the text.
- They do not compare numbers as numbers. `ClosestPalindrome` works on the digits of the text and on a number that fits in a long, which holds because the official limit is 18 digits.
- The trace is a list of strings for teaching. It is not a fast way to count comparisons.
