# Solution: Check if All the Integers in a Range Are Covered (1893)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1893](../diagrams/diffarray-solution-1893.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["diff over values 1 to 50"] --> B
 B["Each range adds one, ends one"] --> C
 C["Prefix gives coverage"] --> D
 D["Scan left to right for a zero"]
```

</details>


## Problem and contract

[Problem 1893](https://leetcode.com/problems/check-if-all-the-integers-in-a-range-are-covered/) gives inclusive ranges and asks whether every integer from `left` to `right` is covered by at least one range. Official examples: ranges `[[1, 2], [3, 4], [5, 6]]` with `left = 2, right = 5` give `true`, and ranges `[[1, 10], [10, 20]]` with `left = 21, right = 21` give `false`. Official constraints: `1 <= ranges.length <= 50`, every range inside `1` to `50`, and `1 <= left <= right <= 50`.

## Approach

Coverage is a count of updates. Treat each range as a `+1` update over its span, mark its start and the cell past its end in a marks array over the universe `1` to `50`, and rebuild the coverage with one prefix walk. The answer is a scan of the asked span for a zero coverage. The universe is fixed and small, so the marks array has a constant size; the shape is the same one the larger problems of this row scale up.

## Native code

```java
/** Standalone solution: every integer of [left, right] covered, from a difference array over the fifty values. */
public final class CoveredRanges {
    public boolean isCovered(int[][] ranges, int left, int right) {
        int[] diff = new int[52];
        for (int[] range : ranges) {
            diff[range[0]]++;
            diff[range[1] + 1]--;
        }
        int run = 0;
        int[] cover = new int[51];
        for (int x = 1; x <= 50; x++) {
            run += diff[x];
            cover[x] = run;
        }
        for (int x = left; x <= right; x++) {
            if (cover[x] == 0) return false;
        }
        return true;
    }
}
```

## Complexity

O(U + R) time, where `U` is the universe of 51 values and `R` is the number of ranges, and O(U) space for the marks. Both are constants here.

## What was tested

The official examples above. Against a direct check that tests every integer against every range, on 30000 random cases from a separate harness and on 2000 random batches inside the module tests, against the main class and the oracle on the full universe.

## Mistakes to avoid

- Ending a range at `diff[end]`: the update must survive cell `end`, so its end mark sits at `diff[end + 1]`, and a range ending at 50 needs the marks array to reach index 51.
- Reading `diff` as coverage before the prefix walk: the marks are changes, not counts.
- Forgetting the span can be one integer, as in the second example: the scan still works, since it only asks whether one value is covered.
