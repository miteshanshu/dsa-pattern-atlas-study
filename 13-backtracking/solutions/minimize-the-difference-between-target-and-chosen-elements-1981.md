[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 1981. Minimize the Difference Between Target and Chosen Elements

Medium. One number is chosen from each row of a matrix, and the sum of the chosen numbers has to land as close to a target as possible. The answer is the smallest distance between a reachable sum and the target.

## The examples

- The matrix one two three, four five six, seven eight nine with target thirteen answers zero: six plus seven is thirteen.
- The matrix one, two, three with target one hundred answers ninety four, because the largest sum is six.
- The single row one two nine eight seven with target six answers one: five is the closest single number.

## The solution

Sort each row and drop its repeated numbers, because two equal numbers in the same row lead to the same sums. Then walk one row at a time, keeping the sum so far and the best distance found.

Two cuts are added to the plain walk. The sum only grows as rows are added, so a branch whose sum is already past the target by at least the best distance cannot improve on it, and the walk stops there. And a sum that has already been tried at the same row is skipped, because what is left to decide depends on the row and the sum only.

## What it costs

The numbers are at most seventy and there are at most seventy rows, so every sum lies between seventy and four thousand nine hundred. Each row therefore holds at most four thousand nine hundred distinct sums, and the walk is bounded by the rows times the sums times the width of a row, which is far below the plain walk over every choice. The recursion is as deep as the number of rows, at most seventy, which Java handles without any change to the default stack.

## How it relates to the row

The row teaches a search that keeps its best answer and cuts a branch that cannot beat it. Here the best answer is a distance, not a value, and the bound is a distance that can only grow: once the sum is past the target, adding more rows only makes the miss larger. The row's second lever, the order of the choices, is not used here, because every number in a row has to be considered and the cut depends on the sum rather than on the order.

![Diagram: Closest sum](../diagrams/branch-and-bound-solution-1981.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One row at a time"] --> B["Sum only grows"] --> C["Past the target: cut"] --> D["Repeated sum skipped"] --> E["Closest distance"]
```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

The sum only ever grows as you move down the rows. Ask what that says about a sum that is already past the target.

</details>

<details>
<summary>Hint 2</summary>

Two ways of reaching the same sum at the same row have the same future. Ask what you can skip once you have seen a sum at a row.

</details>

<details>
<summary>Hint 3</summary>

Sort each row and remove its repeats before the walk, then keep the best distance in a field and compare every branch against it.

</details>

## The accepted source

The class is kept in the chapter at native/target-diff-1981/TargetDiff.java, and the judge adapter is judge/minimize-the-difference-between-target-and-chosen-elements/Solution.java.

```java
import java.util.Arrays;
import java.util.HashSet;

class Solution {
    private int best;
    private int target;
    private int[][] rows;
    private HashSet<Long>[] seen;

    public int minimizeTheDifference(int[][] mat, int target) {
        this.target = target;
        rows = new int[mat.length][];
        for (int r = 0; r < mat.length; r++) {
            int[] sorted = mat[r].clone();
            Arrays.sort(sorted);
            int keep = 0;
            for (int i = 0; i < sorted.length; i++) {
                if (i == 0 || sorted[i] != sorted[i - 1]) {
                    sorted[keep++] = sorted[i];
                }
            }
            rows[r] = Arrays.copyOf(sorted, keep);
        }
        best = Integer.MAX_VALUE;
        seen = new HashSet[rows.length];
        for (int r = 0; r < rows.length; r++) {
            seen[r] = new HashSet<>();
        }
        walk(0, 0);
        return best;
    }

    private void walk(int row, int sum) {
        if (sum - target >= best) {
            return;
        }
        if (row == rows.length) {
            best = Math.min(best, Math.abs(sum - target));
            return;
        }
        if (!seen[row].add((long) sum)) {
            return;
        }
        for (int value : rows[row]) {
            walk(row + 1, sum + value);
        }
    }
}
```
