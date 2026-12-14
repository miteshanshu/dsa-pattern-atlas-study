# Solution: Sum of Subsequence Widths (891)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 891](../diagrams/power-calculation-solution-891.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort a copy of the array"] --> B
 B["Item i ends 2 to the i as the max"] --> C
 C["Item i starts 2 to the n - 1 - i as the min"] --> D
 D["Weigh by the difference"] --> E
 E["Add modulo 10^9 + 7"]
```

</details>

## Problem and contract

[Problem 891](https://leetcode.com/problems/sum-of-subsequence-widths/) defines the width of a sequence as its largest item minus its smallest item. Given an array `nums`, return the sum of the widths of all non-empty subsequences, modulo `10^9 + 7`. Official examples: `[2,1,3]` gives 6, and `[2]` gives 0. Official constraints: `1 <= nums.length <= 10^5` and `1 <= nums[i] <= 10^5`.

## Approach

The order of the array does not change which items a subsequence holds, so the class sorts a copy. In the sorted array the item at index `i` is the largest of every subsequence that takes it and any subset of the `i` smaller positions, which is `2^i` subsequences. It is the smallest of every subsequence that takes it and any subset of the `n - 1 - i` larger positions, which is `2^(n - 1 - i)`. Equal items are separated by their positions, so each subsequence has one largest position and one smallest position. The sum of widths is the sum over `i` of the item times `2^i - 2^(n - 1 - i)`. Each power is computed by a call that asks for the half exponent once and squares it. The difference is made non-negative with the modulus before it is multiplied by the item.

## Native code

```java
/** Standalone solution: after sorting, the item at index i is the largest of 2 to the power i subsequences and the smallest of 2 to the power n - 1 - i, so the answer adds each item times the difference of those two powers modulo 10^9 + 7, and each power is computed by a call that solves the half exponent once. */
public final class SubsequenceWidths {
    private static final long MOD = 1_000_000_007L;

    public int sumSubseqWidths(int[] nums) {
        int[] sorted = nums.clone();
        java.util.Arrays.sort(sorted);
        int n = sorted.length;
        long answer = 0;
        for (int i = 0; i < n; i++) {
            long difference = (power(2, i) - power(2, n - 1 - i) + MOD) % MOD;
            answer = (answer + sorted[i] * difference) % MOD;
        }
        return (int) answer;
    }

    private long power(long base, int exponent) {
        if (exponent == 0) return 1;
        long half = power(base, exponent / 2);
        long result = half * half % MOD;
        if (exponent % 2 == 1) result = result * base % MOD;
        return result;
    }
}
```

## Complexity

Time O(n log n), for the sort and for two powers of about 17 calls each per item. Space O(n) for the sorted copy and O(log n) for the calls. A table of powers would make the second part O(n), so the power calls are a teaching choice here and not the fastest form.

## What was tested

The official examples above, 1500 random arrays of up to 12 items against a list of every subsequence, 100 arrays of up to 300 items and the largest array of 100000 items against a sorted formula with exact big integers, and a check that the input is not changed, in the module tests, plus 30000 random cases from a separate harness (seed 1046), where the oracle adds the width of every pair of sorted positions times a power of two for the gap, and one case in fifty also uses a list of every subsequence. The big integer check for the large arrays shares the sorted formula with the solution, so it is not independent of that idea. The list of every subsequence checks the formula for small arrays.

## Mistakes to avoid

- Not sorting. The weights depend on the position in sorted order.
- Letting the difference of two powers go negative before the modulus is added back.
- Multiplying the item by a difference that is not reduced, which can pass the range of a `long`.
- Sorting the caller's array in place.
