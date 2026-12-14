# Staircase rectangle elimination

[Arrays](../04-arrays/README.md) | [Repository root](../README.md) | [Main lesson](../04-arrays/notes/29-search-in-matrix.md)

## Central idea and recognition clues

The matrix has sorted rows and sorted columns, but row value ranges may overlap. I cannot search one reading-order list. Instead, I keep a rectangle of candidates and look at a corner that gives opposite ordering directions. Top right is the largest cell in its active row and the smallest in its active column.

On an unequal comparison I can therefore discard a whole row or a whole column. Each move makes progress without revisiting eliminated cells. This is often called staircase or saddleback search. The name describes the boundary followed, not a requirement to visit a diagonal.

## Preconditions and typical problems

Every row has a common width. Rows and columns are both nondecreasing. Equality is allowed. The query is membership, with no first-occurrence promise. Input stays unchanged during the query. The general checked helper allows empty dimensions and shared row references. The ordinary 240 adapter relies on the nonempty rectangular input guaranteed by its statement.

Only sorted rows are insufficient. In `[[10,20],[1,2]]`, searching for 1 from the top right discards both columns in the first row and misses the target below. Only sorted columns are also insufficient for the symmetric reason. Sorting rows to force a promise would mutate the input and can break column order; it is not this algorithm.

## Proof through a shrinking candidate rectangle

Before each comparison, every possible match is in rows row..m-1 and columns 0..column. Initially that is the whole matrix. If corner value v exceeds the target, every active cell below v in its column is at least v and cannot match. Removing the column preserves all candidates. If v is smaller, every active cell left of it in its row is at most v and cannot match. Removing the row is safe. Equality is handled before either move, so duplicates do not lose a match.

The measure (m-row)+(column+1) drops by one after every unequal comparison. The loop stops when row reaches m or column becomes negative. There are then no candidate cells. A path in a nonempty m by n rectangle visits at most m+n-1 cells. Separate Java shape checks do not change the O(m+n) bound, but they do prevent a constant-time whole-helper best case.

## Pattern diagram and detailed dry run

![Diagram: staircase rectangle elimination](diagrams/staircase-rectangle-elimination.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A["Rows: 1 4 7 / 2 5 8; target 6"] --> B["Top right 0,2 is 7"]
  B --> C["Too large: discard column 2"]
  C --> D["Cell 0,1 is 4; too small, discard row 0"]
  D --> E["Cell 1,1 is 5; too small, discard row 1"]
  E --> F["No candidate rows remain: return false"]
```

</details>

Editable [diagram](diagrams/staircase-rectangle-elimination.mmd).

Use `[[1,4,7],[2,5,8]]`. Target 4 visits (0,2)=7, then (0,1)=4. Target 6 visits (0,2)=7 and discards column 2, then (0,1)=4 and discards row 0, then (1,1)=5 and discards row 1. No candidates remain, so false is correct. The absent target lies between existing values, which is a useful check against an over-eager success condition.

The eliminated column contains 7 and 8, both too large for 6. The eliminated rows contain no remaining value larger than the inspected corner. These are active-region claims, not claims about every cell in the original row or column.

## Template implementation

```java
package atlas.arrays.adapters.searchmatrixii;

/** Ordinary 240 interface. The statement guarantees sorted rows and sorted columns. */
public class Solution {
  public boolean searchMatrix(int[][] matrix, int target) {
    int row = 0, column = matrix[0].length - 1;
    while (row < matrix.length && column >= 0) {
      int value = matrix[row][column];
      if (value == target) return true;
      if (value > target) column--;
      else row++;
    }
    return false;
  }
}
```

The loop compares signed values directly and never subtracts target from the cell. Neither row nor column needs multiplication, and all pointers remain within their Java int bounds until the exit condition. The method does not change cell contents, row references or the outer reference.

## Complexity and strengths

The query uses O(m+n) time and O(1) auxiliary state. It avoids a search restart for each row and has a short correctness proof under partial order. A match at the starting corner takes one cell comparison. For the checked helper, all row shapes are validated first, so that case still costs O(m) overall.

For a square, the linear side-length bound matches the usual worst-case comparison lower bound under this order promise. It is not universally optimal for every rectangular aspect ratio. A single sorted row can be searched in logarithmic rather than linear time. Per-row binary search can be better for a very wide matrix with few rows; per-column binary is the symmetric option. Compare the dimension-aware bounds instead of calling every logarithm automatically faster.

## Variants, limitations and common mistakes

Bottom left works too. A too-large value moves up; a too-small value moves right. Top left can immediately reject a target below the minimum, but for a larger target it cannot safely pick just right or down. Bottom right has the dual problem. Those corners do not support the same two-way elimination proof.

Counting entries below a threshold can follow a related boundary while adding the number of discarded qualifying cells. That variant needs its own accumulation invariant and is not identical to membership. Finding every duplicate or a particular coordinate also changes the output contract.

Do not reset the column to n-1 on every row. That loses the shared-boundary work and can become a full scan. Do not move diagonally on every mismatch, because one comparison generally justifies removing only one active row or column. Do not call row/column monotone input a globally sorted list.

## Practice and related patterns

[240 Search a 2D Matrix II](https://leetcode.com/problems/search-a-2d-matrix-ii/) is currently Medium and free. The local ordinary-interface assembly checks both official examples without claiming online acceptance. [Practice](../problem-sets/matrix-membership-search.md) separates increasing hints from the complete solution.

Compare [virtual row-major binary search](virtual-row-major-binary-search.md), [matrix ordering contracts](../comparisons/matrix-search-order-contracts.md) and [four-boundary traversal](../04-arrays/notes/27-spiral-matrix.md). Spiral traversal controls visit order without relying on cell values; staircase discards candidates because of order. They are not substitutes.
