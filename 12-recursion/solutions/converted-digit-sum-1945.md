# Solution: Sum of Digits of String After Convert (1945)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1945](../diagrams/sum-of-array-solution-1945.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take the letters of the text"] --> B
 B["Add the digits of each position"] --> C
 C["That is the first transform"] --> D
 D["Call again with k - 1"] --> E
 E["Stop at 0 and return the number"]
```

</details>

## Problem and contract

[Problem 1945](https://leetcode.com/problems/sum-of-digits-of-string-after-convert/) gives a string `s` of lowercase letters and an integer `k`. Convert each letter to its position in the alphabet and join them into a number, then replace the number by the sum of its digits, `k` times in all, and return the result. Official examples: `iiii` with `k = 1` gives 36, `leetcode` with `k = 2` gives 6, and `zbax` with `k = 2` gives 8. Official constraints: `1 <= s.length <= 100`, `1 <= k <= 10` and `s` has only lowercase letters.

## Approach

The converted number can have up to 200 digits, so the class does not build it. The first transform is the sum of all its digits, which is the sum over the letters of the digits of each position. That sum is at most 900. Each further transform is one call that replaces the number by its digit sum and counts `k` down. The digit sum is itself a recursion: the last digit plus the digit sum of the rest, with 0 as the base case.

## Native code

```java
/** Standalone solution: each letter becomes its position in the alphabet, the digits of all the positions are added to give the first transform, and each further transform is one recursive call that replaces the number with the sum of its digits and counts k down to 0. */
public final class ConvertedDigitSum {
    public int getLucky(String s, int k) {
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            int position = s.charAt(i) - 'a' + 1;
            total += position / 10 + position % 10;
        }
        return again(total, k - 1);
    }

    private int again(int n, int k) {
        if (k == 0) return n;
        return again(digitSum(n), k - 1);
    }

    private int digitSum(int n) {
        if (n == 0) return 0;
        return n % 10 + digitSum(n / 10);
    }
}
```

## Complexity

Time O(n + k) for the letters and the transforms, since each digit sum has at most 3 digits. Space O(k) for the calls, at most 10 waiting.

## What was tested

The official examples above, a single letter, 3000 random texts against an oracle that builds the converted number as text and sums its digits with big integers, and a text of 100 letters z with `k = 10`, in the module tests, plus 30000 random cases from a separate harness (seed 1045) that covers all three problems.

## Mistakes to avoid

- Building the whole number as an `int` or a `long`. It can have 200 digits.
- Counting the conversion as a transform. The first sum of digits is transform number 1, so only `k - 1` more remain.
- Stopping at 1. The count stops at 0.
- Forgetting that a position of 10 or more has two digits.
