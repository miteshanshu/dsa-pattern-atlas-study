# Matrix membership practice

[Arrays](../04-arrays/README.md) | [Repository root](../README.md) | [Main lesson](../04-arrays/notes/29-search-in-matrix.md)

## Recognition before implementation

Read exactly what is sorted. A matrix example with increasing rows does not prove globally separated ranges. These two current official problems are both Medium and free. There is no invented Easy or Hard problem here to fill a label. The solutions below are original, runnable Java ordinary-interface adapters. Local checks are not online accepted submissions.

The diagram lists separate contract choices in reading order. Its arrows do not mean running every algorithm in sequence.

![Diagram: matrix membership search](diagrams/matrix-membership-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A["Read the ordering guarantee first"] --> B["74 has separated row ranges"]
  B --> C["74: binary-search virtual positions"]
  C --> D["240 has sorted rows and columns only"]
  D --> E["240: shrink the rectangle from top right"]
  E --> F["Both use searchMatrix for membership"]
  F --> G["Test present and absent; keep input unchanged"]
```

</details>

Editable [diagram](diagrams/matrix-membership-search.mmd).

## Medium, 74 Search a 2D Matrix

[Official problem](https://leetcode.com/problems/search-a-2d-matrix/). Each row is nondecreasing, and the first value of a row exceeds the previous row's last value. It asks for membership in O(log(mn)) time. Both dimensions are between 1 and 100, values and target are between -10000 and 10000. Required concepts are rectangular indexing, a sorted total reading order and binary-search invariants.

### Hints in increasing detail

1. Imagine reading every row in sequence. What does the row-boundary promise imply about that sequence?
2. Do not allocate that sequence. Find the row and column corresponding to a virtual offset k.
3. Keep [low,high) over long virtual offsets. Update low to middle+1 when the inspected value is smaller and high to middle otherwise.

### Separate original solution

The row-boundary promise makes virtual order nondecreasing. The active interval contains all possible equal offsets. A smaller probe rules out its entire prefix; a larger probe rules out its suffix. Equality returns true. Strict shrinking proves termination. The nonempty rectangular statement guarantees let this adapter avoid O(m) shape checks, unlike the checked teaching helper.

```java
package atlas.arrays.adapters.searchmatrix;

/** Ordinary 74 interface. The statement guarantees a nonempty reading-order rectangle. */
public class Solution {
  public boolean searchMatrix(int[][] matrix, int target) {
    int columns = matrix[0].length;
    long low = 0, high = (long) matrix.length * columns;
    while (low < high) {
      long middle = low + (high - low) / 2;
      int value = matrix[(int) (middle / columns)][(int) (middle % columns)];
      if (value == target) return true;
      if (value < target) low = middle + 1;
      else high = middle;
    }
    return false;
  }
}
```

### Dry run and complexity

Official example one searches 3 in `[[1,3,5,7],[10,11,16,20],[23,30,34,60]]`. Half-open states [0,12), [0,6), [0,3) probe 16, 7 and 3, then return true. Example two searches 13, probes 16, 7 and 11, and reaches [6,6), returning false. Query work is O(log(mn)) for the nonempty promised dimensions, O(1) extra space. No flattening storage is allocated. long offsets avoid multiplication overflow in broader valid rectangles too.

## Medium, 240 Search a 2D Matrix II

[Official problem](https://leetcode.com/problems/search-a-2d-matrix-ii/). Rows are sorted left to right and columns top to bottom. No global row separation is guaranteed. Dimensions are between 1 and 300; values and target are between -1000000000 and 1000000000. Required concepts are a partial order, an active rectangle and corner elimination.

### Hints in increasing detail

1. Why is a row-wise flattened binary search not justified by these two promises alone?
2. Pick a corner with smaller values in one direction and larger values in the other.
3. From top right, move left when too large and down when too small. Equality must be handled before removing a candidate row or column.

### Separate original solution

The active rectangle initially covers every cell. A too-large top-right cell rules out its active column below; a too-small cell rules out its active row to the left. A match is never removed. Each move reduces one rectangle dimension, and an empty rectangle proves absence.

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

### Dry run and complexity

For the official five-by-five example and target 5, the visited values are 15, 11, 7, 4, 5. Their coordinates are (0,4), (0,3), (0,2), (0,1), (1,1). For target 20, the visited values are 15, 19, 22, 16, 17, 26, 23, 21, 18, then the row exits. No match exists. The loop visits at most m+n-1 cells and uses O(1) auxiliary state. It never changes the matrix.

## Edge cases, checks and what is not claimed

A one-cell target may match or not. Duplicates do not break membership, but this code does not locate a first occurrence. Signed values use direct comparisons, not subtraction. General checked helpers also test empty input, zero-width rows, null rows, jagged rows, shape validation before early matches and shared row identities. Those cases extend the helper contract; the ordinary adapters rely on their statement guarantees.

The test suite compares searches against a full cell-scan oracle on exhaustive ternary rectangles, seeded row/column-monotone matrices and sorted reading-order matrices. It separately keeps counterexamples where a weaker promise does not justify another search. Both ordinary adapters are checked on all four official examples and on many valid generated rectangles. Standalone ordinary-interface assembly results are retained during final validation, not asserted from compilation alone.

## Related concepts

Read the [main lesson](../04-arrays/notes/29-search-in-matrix.md), [virtual binary pattern](../patterns/virtual-row-major-binary-search.md), [staircase pattern](../patterns/staircase-rectangle-elimination.md) and [ordering comparison](../comparisons/matrix-search-order-contracts.md). Practice identity, current difficulty, free status, examples and Java interfaces were checked on 23 November 2026 and are recorded in the source ledger. Later matrix source rows remain unfinished.
