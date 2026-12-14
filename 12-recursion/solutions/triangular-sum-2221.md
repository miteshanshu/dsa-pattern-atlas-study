# Solution: Find Triangular Sum of an Array (2221)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 2221](../diagrams/sum-of-array-solution-2221.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take the array of digits"] --> B
 B["If one item is left, return it"] --> C
 C["Build the sums of neighbors"] --> D
 D["Keep each sum modulo 10"] --> E
 E["Call on the shorter array"]
```

</details>

## Problem and contract

[Problem 2221](https://leetcode.com/problems/find-triangular-sum-of-an-array/) gives an array `nums` of digits. Repeat: if one item is left, stop, otherwise replace the array by a new array whose item `i` is `(nums[i] + nums[i + 1]) % 10`. Return the last item. Official examples: `[1,2,3,4,5]` gives 8, and `[5]` gives 5. Official constraints: `1 <= nums.length <= 1000` and `0 <= nums[i] <= 9`.

## Approach

One call is one round. If a single item is left, it is the answer. Otherwise the call builds the array of sums of neighbors modulo 10, which is one item shorter, and returns the answer of the same method on it. The input array is never changed, because each call builds a new one. Each call is shorter than its caller by one item, so the chain stops after at most 1000 calls.

## Native code

```java
/** Standalone solution: one call builds the array of sums of neighbors modulo 10, which is one item shorter, and calls itself on it until a single item is left, which is the answer. */
public final class TriangularSum {
    public int triangularSum(int[] nums) {
        if (nums.length == 1) return nums[0];
        int[] next = new int[nums.length - 1];
        for (int i = 0; i < next.length; i++) next[i] = (nums[i] + nums[i + 1]) % 10;
        return triangularSum(next);
    }
}
```

## Complexity

Time O(n^2), because the rounds work on arrays of length `n - 1`, `n - 2` and so on. Space O(n^2) in the worst case, because the arrays of the waiting calls are all alive at once, about 500,000 integers for 1000 items, with 1000 calls waiting. A loop with one array uses O(n).

## What was tested

The official examples above, an array of two zeros, 2000 random arrays of up to 40 digits against a row of Pascal's triangle modulo 10, and an array of 1000 digits, in the module tests, plus 30000 random cases from a separate harness (seed 1045), where the Pascal row is also checked against an exact binomial sum with big integers.

## Mistakes to avoid

- Changing the input array in place and then reading it again.
- Forgetting the modulo. The sums grow without it.
- Stopping at zero items. The process stops at one.
- Using the first item as the answer. The answer is the single item that is left.
