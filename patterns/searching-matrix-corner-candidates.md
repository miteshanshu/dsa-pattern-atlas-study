# Staircase search keeps a shrinking candidate rectangle

[Lesson](../06-searching-algorithms/notes/13-search-in-2d-matrix.md) | [Searching](../06-searching-algorithms/README.md) | [Repository](../README.md)

![Diagram: Staircase search keeps a shrinking candidate rectangle](diagrams/searching-matrix-corner-candidates.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2 5 9 / 4 8 13 / 7 11 16\nTarget 11; begin at top right"] --> B["0,2 is 9: discard row 0"]
 B --> C["1,2 is 13: discard column 2"]
 C --> D["1,1 is 8: discard row 1"]
 D --> E["2,1 is 11: return match"]
 E --> F["Each mismatch removes one side\nNever remove both without proof"]
```

</details>

When both axes are nondecreasing but row ranges overlap, I cannot discard half a flattened list. A top-right corner has a useful asymmetry. It is largest in its active row and smallest in its active column. One comparison can therefore remove one complete side of the candidate rectangle.

## The rectangle is the invariant

Before a probe at `(r,c)`, every possible match is in rows r..m-1 and columns 0..c. If value exceeds target, every active cell below it is at least that large, so remove column c. If value is below target, every active cell to its left is at most that small, so remove row r. Test equality first. This argument permits duplicates; it does not require strict increases.

The measure `(m-r)+(c+1)` drops by one on every mismatch. There are at most m+n-1 cell reads for a nonempty rectangle. Exit through row m or column -1 leaves no cells. Plain queries use constant extra state. A retained trace uses O(m+n) storage. The generic shape-checked view costs O(m) to create, but a query on an existing Matrix does not scan every row first.

## Exact implementation and trace

Official 240 guarantees a nonempty rectangular matrix with ascending rows and columns. This exact standalone does not add expensive domain scans.

## Template implementation

```java
class Solution {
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

Use `[[2,5,9],[4,8,13],[7,11,16]]`, target 11. At `(0,2)=9`, every active value to its left is below 11, so remove row 0. At `(1,2)=13`, every active value below it in column 2 is too large, so remove column 2. At `(1,1)=8`, remove row 1. `(2,1)=11` matches. Never reset c to the right edge after moving down. That would forget the earlier eliminated column and can repeat work.

Bottom left is symmetric: too large moves up; too small moves right. Top left is not symmetric because right and down both increase, so a larger target gives no single safe choice. Moving diagonally on every mismatch removes more candidates than the proof supports. Sorted rows alone are insufficient: `[[10,20],[1,2]]` misses 1 from top right.

## Counting needs a different output invariant

For official 1351 both axes are non-increasing and the result is the number of negative cells. Start bottom left. If the current value is negative, every cell to its right in that row is also negative. Add `n-column` and move up. Otherwise every cell above in that column is nonnegative, so move right. The count contains exactly the negative cells already removed from consideration, each once. Zero is not negative.

For `[[4,1,-1],[2,-1,-3]]`, `(1,0)=2` removes column 0 from consideration. `(1,1)=-1` contributes 2 and moves up. `(0,1)=1` moves right. `(0,2)=-1` contributes 1 and moves up. The result 3 matches a full scan. The generic count uses long because an abstract Matrix can contain more than Integer.MAX_VALUE cells; the official 100 by 100 domain safely uses int. Do not negate cell values to reuse increasing-order code, because negating Integer.MIN_VALUE overflows.

## Limits and alternatives

O(m+n) is a useful side-length bound, not a universal optimum for every rectangle. A single row can be searched in logarithmic time. Per-row binary search may be preferable for very wide data; per-column binary is symmetric. Fully row-major order supports [flattened binary search](searching-matrix-flat-interval.md). Arbitrary order needs a scan. Locating every duplicate or the first coordinate requires another contract and proof.

See [Easy 1351 and Medium 240 practice](../problem-sets/searching-matrix-contract-practice.md), [separate solutions](../solutions/searching-matrix-74-240-1351.md), and the unchanged earlier [Arrays rectangle guide](staircase-rectangle-elimination.md). The source-quality ledger records why distinct-only claims and an invalid duplicate example from an external tutorial are not copied into this lesson.
