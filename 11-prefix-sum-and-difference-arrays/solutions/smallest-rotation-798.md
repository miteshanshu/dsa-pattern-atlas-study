# Solution: Smallest Rotation with Highest Score (798)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 798](../diagrams/imos-solution-798.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count points lost per rotation"] --> B
 B["Element x at i loses on a cyclic range"] --> C
 C["Split the range at the wrap"] --> D
 D["Lowest loss, smallest k"]
```

</details>

## Problem and contract

[Problem 798](https://leetcode.com/problems/smallest-rotation-with-highest-score/) gives an array. Rotating by `k` makes `[nums[k], ..., nums[n - 1], nums[0], ..., nums[k - 1]]`, and afterwards every entry less than or equal to its index is worth one point. Return the rotation `k` with the highest score, and the smallest such `k` on ties. Official examples: `[2, 3, 1, 4, 0]` gives `3`, and `[1, 3, 0, 2, 4]` gives `0`. Official constraints: `1 <= nums.length <= 10^5`, `0 <= nums[i] < nums.length`.

## Approach

Count the points lost instead of the points won. After rotation `k`, the element `x` at original index `i` sits at position `(i - k) mod n` and loses its point when that position is below `x`. The rotations that do this are the cyclic range from `(i - x + 1) mod n` up to `i`. An element with `x = 0` never loses, and `x < n` keeps every range shorter than the circle. When the start is after the end, the range wraps, and it splits into `[start, n - 1]` and `[0, end]`. Mark each range on a marks array of `n + 1` cells, sweep the `n` rotations, and keep the first rotation that reaches the lowest running loss. The score is `n` minus that loss, so the lowest loss is the highest score.

## Native code

```java
/** Standalone solution: the smallest highest-scoring rotation, from one cyclic Imos range mark per element. */
public final class SmallestRotation {
    public int bestRotation(int[] nums) {
        int n = nums.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            if (x == 0) continue;
            int l = (i - x + 1 + n) % n, r = i;
            if (l <= r) {
                diff[l]++;
                diff[r + 1]--;
            } else {
                diff[l]++;
                diff[n]--;
                diff[0]++;
                diff[r + 1]--;
            }
        }
        int best = 0, run = 0, bestLose = Integer.MAX_VALUE;
        for (int k = 0; k < n; k++) {
            run += diff[k];
            if (run < bestLose) { bestLose = run; best = k; }
        }
        return best;
    }
}
```

## Complexity

O(n) time and O(n) space.

## What was tested

Both official examples, 2000 random arrays against a direct rotate-and-score oracle in the module tests, 30000 random cases from a separate harness, and one full-limit run with `n = 10^5` that checks the returned rotation is in range. The class method `addCyclic` is tested apart, against a two-sided membership oracle on 3000 random circles.

## Mistakes to avoid

- Writing a wrapped range as one range: the points between the end and the start would be marked instead of the points outside them.
- Using `<` for the tie: keeping the first rotation that reaches the lowest loss is what returns the smallest index.
- Marking a range for `x = 0`: the range would start one past `i` and mark a full circle.
