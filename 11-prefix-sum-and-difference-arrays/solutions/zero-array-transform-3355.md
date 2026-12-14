# Solution: Zero Array Transformation I (3355)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 3355](../diagrams/diffarray-solution-3355.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Coverage of each index"] --> B
 B["Index i can fall cover[i] times"] --> C
 C["First shortfall answers false"] --> D
 D["All reached: true"]
```

</details>


## Problem and contract

[Problem 3355](https://leetcode.com/problems/zero-array-transformation-i/) gives an array and queries, each query able to decrement any chosen covered indices by one, and asks whether the array can become a zero array. Official examples: `[1, 0, 1]` with queries `[[0, 2]]` gives `true`, and `[4, 3, 2, 1]` with queries `[[1, 3], [0, 2]]` gives `false`. Official constraints: `1 <= nums.length <= 10^5`, `0 <= nums[i] <= 10^5`, `1 <= queries.length <= 10^5`, each query an inclusive `[l, r]` inside the array.

## Approach

A query can lower an index only if its span covers the index, so index `i` can fall at most `cover[i]` times, and that bound is reachable by using every covering query on it. Each index's demand is independent of the others, so the whole array can become zero exactly when `cover[i] >= nums[i]` everywhere. The coverage is one difference-array batch: two marks per query, one prefix walk, then one comparison per index. The running total is kept in `long`, since a single index can be covered by all 10^5 queries.

## Native code

```java
/** Standalone solution: an index can fall to zero exactly when its coverage reaches its value. */
public final class ZeroArrayTransform {
    public boolean isZeroArray(int[] nums, int[][] queries) {
        int n = nums.length;
        long[] diff = new long[n + 1];
        for (int[] q : queries) {
            diff[q[0]]++;
            diff[q[1] + 1]--;
        }
        long run = 0;
        for (int i = 0; i < n; i++) {
            run += diff[i];
            if (run < nums[i]) return false;
        }
        return true;
    }
}
```

## Complexity

O(n + q) time for the batch, the walk and the comparison, and O(n) space for the marks.

## What was tested

The official examples above. Against a direct walk that counts coverage index by index, on 30000 random cases from a separate harness and on 2000 random batches inside the module tests, and on a full input of length 10^5 with 10^5 queries against the main class.

## Mistakes to avoid

- Simulating the decrements query by query: at 10^5 queries over 10^5 cells that walk does not finish; the coverage comparison is the answer, not a sketch of one.
- Comparing in `int` without thinking: a coverage count fits an `int` here, but the habit that survives the row is `long` everywhere a running total lives.
- Answering after the first comparison without reading the whole span: the first shortfall settles `false`, but a `true` requires every index checked.
