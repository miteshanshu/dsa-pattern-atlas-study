# Solution: Remove Palindromic Subsequences (1332)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1332](../diagrams/palindrome-solution-1332.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take the text of a and b"] --> B
 B["Compare the two ends"] --> C
 C["Call on the inner range"] --> D
 D["A palindrome answers 1"] --> E
 E["Otherwise the answer is 2"]
```

</details>

## Problem and contract

[Problem 1332](https://leetcode.com/problems/remove-palindromic-subsequences/) gives a string `s` of only the letters a and b. In one step remove one palindromic subsequence, and return the fewest steps to make the string empty. Official examples: `ababa` gives 1, `abb` gives 2 and `baabb` gives 2. Official constraints: `1 <= s.length <= 1000` and every item is `a` or `b`.

## Approach

All the a letters form one palindromic subsequence, and so do all the b letters, so two steps always suffice. One step suffices exactly when the whole string is a palindrome, because the only subsequence that leaves nothing is the whole string. The class tests that by comparing the two ends and calling on the range between them. An empty string, which the official limits do not allow, returns 0.

## Native code

```java
/** Standalone solution: a string of only a and b is removed in one step when it is a palindrome and in two steps otherwise, because all the a letters form one palindromic subsequence and all the b letters form another. The palindrome test is a recursion that compares the two ends and calls on the range between them. */
public final class RemovePalindromicSubsequences {
    public int removePalindromeSub(String s) {
        if (s.isEmpty()) return 0;
        return same(s, 0, s.length() - 1) ? 1 : 2;
    }

    private boolean same(String s, int left, int right) {
        if (left >= right) return true;
        if (s.charAt(left) != s.charAt(right)) return false;
        return same(s, left + 1, right - 1);
    }
}
```

## Complexity

Time O(n) for the comparison. Space O(n) for the calls, at most 500 waiting for a text of 1000 items.

## What was tested

The official examples above, a single item, 3000 random texts of up to 14 items against a reverse comparison, and a text of 500 a followed by 500 b and a text of 1000 a, in the module tests, plus 30000 random cases from a separate harness (seed 1044) that covers all three problems.

## Mistakes to avoid

- Treating a subsequence as contiguous. Remove a subsequence, not a substring, so two steps always suffice.
- Returning more than 2. The answer is at most 2 for any text of a and b.
- Stopping only at equal indices. An even length passes over it.
- Forgetting that a palindrome answers 1 and not 0. The string is not empty before the step.
