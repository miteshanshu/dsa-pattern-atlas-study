# Solution: Count Substrings That Satisfy K-Constraint I (3258)

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 3258: a binary string satisfies the k-constraint when it has at most `k` zeros or at most `k` ones. Count the substrings of `s` that satisfy it. Official limits: `1 <= s.length <= 50`, `1 <= k <= s.length`, and every character is `0` or `1`.

![Diagram: Solution: Count Substrings That Satisfy K-Constraint I (3258)](../diagrams/at-most-solution-3258.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Add right: bump its digit count"] --> B
 B["Both counts above k? Move left"] --> C
 C["Window ok for this right"] --> D
 D["Add right minus left plus one"]
```

</details>

[Editable diagram](../diagrams/at-most-solution-3258.mmd).

## Approach

A substring satisfies the rule when at least one of the two counts is at most `k`. Taking characters away from the left can only lower both counts, so if a window satisfies the rule, every shorter window that ends at the same place does too. That is the same monotone shape as the lesson. Keep the two digit counts of `[left, right]`. After adding `right`, move `left` forward while both counts are above `k`. Then every start from `left` to `right` is valid, and the loop adds `right - left + 1`. With `k >= 1` the window is never empty, because a single character has one count equal to 0.

## Native code

```java
/** Standalone solution: count binary substrings with at most k zeros or at most k ones. */
public final class KConstraintWindow {
    public int countKConstraintSubstrings(String s, int k) {
        int[] seen = new int[2];
        int left = 0, total = 0;
        for (int right = 0; right < s.length(); right++) {
            seen[s.charAt(right) - '0']++;
            while (seen[0] > k && seen[1] > k) seen[s.charAt(left++) - '0']--;
            total += right - left + 1;
        }
        return total;
    }
}
```

## Complexity

Time O(n) for a string of length `n`, since `left` and `right` only move forward. Space O(1) for two counters. The official limit is 50, so a check of every substring would also pass. I keep the linear scan because it is the lesson, and because the tests compare it with the quadratic check.

## What was tested

The native class returns 12, 25 and 15 on the three official examples. It matches a direct count over every substring on 2000 random strings of length 1 to 16 with `k` from 1 to the length, in the JUnit class `AtMostOddPracticeTest`. A separate harness compares the standalone native with its own oracle on 30000 random cases (seed 1017) and printed `ok 30000 seed 1017`.

## Mistakes to avoid

Counting a window as valid only when both counts are at most `k`. The rule is "or", so the loop shrinks only when both are above `k`. Using the length of the longest valid window instead of adding every start. Forgetting that equal substrings at different positions count separately.

## A dry run on 10101 with k = 1

Official example 1 answers 12.

- **right 0, digit 1.** Zeros 0, ones 1. Left 0. Added 1. Total 1.
- **right 1, digit 0.** Zeros 1, ones 1. Added 2. Total 3.
- **right 2, digit 1.** Zeros 1, ones 2. Zeros are at most 1, so it stays valid. Added 3. Total 6.
- **right 3, digit 0.** Zeros 2, ones 2. Both are above 1. Remove index 0, a one. Left 1. Zeros 2, ones 1. Added 3. Total 9.
- **right 4, digit 1.** Zeros 2, ones 3. Both are above 1. Remove index 1, a zero. Left 2. Zeros 1, ones 3. Added 3. Total 12.

The official explanation lists the three substrings that fail, `1010`, `10101` and `0101`. 15 minus 3 is 12.

## Why this is the at-most pattern

The rule is the union of two at-most rules, one for zeros and one for ones. A window that passes the zero rule stays passing when shortened from the left, and so does a window that passes the one rule. So the union is monotone too, and one pair of counters is enough. For `11111` with `k = 1` the zero count stays 0, the loop never shrinks, and the total is 1 + 2 + 3 + 4 + 5 = 15.
