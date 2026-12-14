# Solution: Remove Boxes (546)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 546](../diagrams/reverse-array-solution-546.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["State: range left to right, k boxes waiting"] --> B
 B["Join equal neighbors at the start into one run"] --> C
 C["Option 1: remove the run now"] --> D
 D["Option 2: clear the boxes before a later equal box"] --> E
 E["Store the best score for the state"]
```

</details>

## Problem and contract

[Problem 546](https://leetcode.com/problems/remove-boxes/) gives boxes with colors as positive numbers. In each round remove some continuous boxes of the same color, `k` of them, for `k * k` points, until no box is left, and return the largest total. Official examples: `[1,3,2,2,2,3,4,3,1]` gives `23`, `[1,1,1]` gives `9`, and `[1]` gives `1`. Official constraints: `1 <= boxes.length <= 100` and `1 <= boxes[i] <= 100`.

## Approach

The state is the range from `left` to `right` and `waiting`, the number of boxes of the same color as the first box that are already waiting on its left. First join the equal neighbors at the start of the range into one run, which adds to `waiting`. Then there are two options. Remove the run now for `(run + waiting)` squared and add the best for the rest. Or pick a later box of the same color, clear the boxes between the run and that box, and continue from that box with the run added to the waiting count. The best of those options is stored for the state. Every call is on a shorter range than its caller, so the calls stop.

## Native code

```java
/** Standalone solution: the state is the range of boxes left and the number of boxes of the first color already waiting on its left, a call either removes the first color now or joins it to a later box of the same color after clearing the boxes between, and a table keeps each state. */
public final class RemoveBoxes {
    public int removeBoxes(int[] boxes) {
        int n = boxes.length;
        return best(boxes, 0, n - 1, 0, new int[n][n][n]);
    }

    private int best(int[] b, int left, int right, int waiting, int[][][] memo) {
        if (left > right) return 0;
        if (memo[left][right][waiting] != 0) return memo[left][right][waiting];
        int low = left, extra = waiting;
        while (low + 1 <= right && b[low + 1] == b[low]) {
            low++;
            extra++;
        }
        int result = (extra + 1) * (extra + 1) + best(b, low + 1, right, 0, memo);
        for (int m = low + 1; m <= right; m++) {
            if (b[m] == b[low]) result = Math.max(result, best(b, low + 1, m - 1, 0, memo) + best(b, m, right, extra + 1, memo));
        }
        memo[left][right][waiting] = result;
        return result;
    }
}
```

## Complexity

At most `n^3` states, each trying up to `n` later boxes, so O(n^4) time in the worst case, about `10^8` simple steps for `n = 100`. Space O(n^3) for the table, `10^6` integers for `n = 100`, and at most about 100 calls waiting.

## What was tested

The official examples above, 600 random lists of 1 to 8 boxes with 3 colors against an exhaustive search over every removal, and a list of 100 equal boxes, 100 different boxes and an alternating list of 100 boxes with known answers 10000, 100 and 2550, in the module tests, plus 30000 random cases from a separate harness (seed 1043). The harness table is built from the same idea of joining a box to a later equal box, but by range length and without the join of runs, so it is not independent of the idea, and one case in 50 is also checked against the exhaustive search.

## Mistakes to avoid

- Removing the biggest run first. The first example shows a lone box that is better kept until its neighbors join it.
- Dropping the waiting count from the state. Two ranges with different waiting boxes have different best scores.
- Using the original left index in the table after joining the run. The table key is the range as it was called, and the work uses the joined index.
- Forgetting that the table starts at 0, which is safe only because every score is at least 1.
