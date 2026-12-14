# Solution: Range Addition II (598)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 598](../diagrams/diff2d-solution-598.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Every op paints from the origin"] --> B
 B["Corner block covered by all ops"] --> C
 C["Maximum is ops.length"] --> D
 D["Count is min a times min b"]
```

</details>


## Problem and contract

[Problem 598](https://leetcode.com/problems/range-addition-ii/) gives an `m x n` zero matrix and operations, each incrementing the rectangle `[0, a) x [0, b)`, and asks for the count of the maximum integers after all operations. Official examples: `m = 3, n = 3` with ops `[[2, 2], [3, 3]]` gives 4, the twelve-op list gives 4, and the empty list gives 9. Official constraints: `1 <= m, n <= 4 * 10^4`, `0 <= ops.length <= 10^4`, `1 <= a <= m`, `1 <= b <= n`.

## Approach

This is a rectangle-update problem whose grid cannot be built: at the limits the matrix holds over 10^9 cells. The coverage view of this row still answers it. Every operation covers the origin, so the coverage of a cell is the number of operations with `a > r` and `b > c`, which falls as the cell moves right or down. The cells covered by every operation are exactly `r < min a` and `c < min b`, a corner block of `min a * min b` cells holding the maximum `ops.length`, and no cell can beat `ops.length` because only that many operations exist. The answer is the product of the two minima, computed in `long` since the product passes 10^9 at the limits. The empty list keeps the minima at `m` and `n`, so every cell holds the maximum zero and the answer is `m * n`. The code uses this collapsed form; the difference array is the argument, not the implementation, and this page says so.

## Native code

```java
/** Standalone solution: every op covers the corner rectangle [0, min a) x [0, min b), so the maximum count is the product of the minima. */
public final class MaxCountAfterAddition {
    public int maxCount(int m, int n, int[][] ops) {
        long a = m, b = n;
        for (int[] op : ops) {
            a = Math.min(a, op[0]);
            b = Math.min(b, op[1]);
        }
        return (int) (a * b);
    }
}
```

## Complexity

O(ops) time and O(1) space: two running minima and one product.

## What was tested

The official examples above. Against a direct walk that builds the grid cell by cell and scans for the maximum and its count, on 30000 random small cases from a separate harness and on 2000 random small grids inside the module tests, and on structured full-limit runs with 10^4 operations against the main class.

## Mistakes to avoid

- Building the grid: at 4 * 10^4 rows and columns the matrix holds over 10^9 cells and cannot be materialized.
- Multiplying in `int`: the minima reach 4 * 10^4 each and their product passes 10^9, which still fits an `int` here, but the habit that survives the row is `long` for a product of two bounds.
- Forgetting the empty list: with no operations the minima stay at `m` and `n`, every cell is a maximum, and the answer is `m * n`.
