# Search in Matrix

[Arrays](../README.md) | [Repository root](../../README.md)

## Topic introduction

A matrix being "sorted" does not tell me enough to choose an algorithm. I need to know which pairs of cells can be compared from the promise alone. One matrix is one sorted sequence written across rows. Another has sorted rows and sorted columns, but the end of one row can be larger than the start of the next. Those are different search problems.

The source row maps this subtopic to **Binary Search** and **Staircase Search**. This lesson explains both, plus a scan baseline and a per-row binary alternative. Neither technique replaces the ordering conditions of the other. The result is membership, not the first occurrence, a count or a sorted copy.

## Why this concept exists

A full scan works without ordering, but it ignores useful structure. If all cells form one sorted reading order, a comparison can remove half of the virtual positions. If only rows and columns are sorted, a corner comparison can remove a complete active row or column instead. The useful question is what a comparison proves about cells I have not visited.

This matters when a problem changes one sentence about ordering. Reusing a familiar binary-search loop without rereading that sentence can return false for a target that is present. An apparently faster answer is not an optimization if its proof assumes a stronger input.

## Prerequisites and terminology

Read [array traversal](01-array-traversal.md), [matrix traversal](26-matrix-traversal.md), [integer types](../../01-programming-fundamentals/README.md) and [complexity](../../02-time-and-space-complexity/README.md). The dedicated [virtual binary pattern](../../patterns/virtual-row-major-binary-search.md) derives half-open intervals. The [staircase pattern](../../patterns/staircase-rectangle-elimination.md) derives the shrinking rectangle.

Let `m` be the row count and `n` the common column count. Nondecreasing allows equal neighbors. Reading order visits row zero left to right, then row one and so on. Row/column monotone means each row and each column is nondecreasing, not that rows occupy disjoint value ranges. An active region is the part that could still contain the target after earlier comparisons.

## Ordering contracts before code

1. With no ordering, scan. Even a column-sorted or row-sorted appearance in one example proves nothing about other input.
2. With sorted rows only, binary-search every row. Row order itself may be arbitrary.
3. With nondecreasing reading order, search virtual offsets. Each row must be sorted and each nonempty row's first value must be at least the previous row's last value. The general helper allows equality across boundaries. Official problem 74 gives the stronger, strict boundary condition.
4. With sorted rows and columns, staircase is valid even when row ranges overlap. Reading-order binary is not generally valid under this weaker promise.

`[[1,4,7],[2,5,8]]` has sorted rows and columns. Its reading sequence is `1,4,7,2,5,8`, which is not sorted. Our binary loop happens to find some targets here, but misses 4. A successful example is not evidence that its precondition holds.

## Visual explanation

The diagram lists separate contract choices in reading order. Its arrows do not mean running every algorithm in sequence.

![Diagram: 29 search in matrix](../diagrams/29-search-in-matrix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A["What order is guaranteed?"] --> B["No order: scan all cells"]
  B --> C["Only sorted rows: search each row"]
  C --> D["Sorted reading order: virtual binary search"]
  D --> E["Sorted rows and columns: staircase"]
  E --> F["Each choice needs its own proof"]
  F --> G["Shape-check cost stays explicit"]
```

</details>

Editable [diagram](../diagrams/29-search-in-matrix.mmd).

## Brute-force approach

Visit every cell and compare it with the target. If a match exists, the scan eventually reaches it. If every cell differs, returning false is justified. This is the baseline when there is no order and the independent oracle used in the tests.

The loop takes at most `m*n` cell comparisons, O(1) auxiliary state and can stop on its first cell. Our public helper first checks all row references and lengths, so even an immediate cell match has O(m) shape-validation work. Its full bound is O(m + mn), including a zero-width matrix with many rows. The input is never sorted or changed.

## Binary search, step by step

For reading-order input, pretend that there are `m*n` positions without allocating a flattened array. Position `k` is `matrix[k/n][k%n]`. Search a half-open interval `[low, high)`, initially `[0, m*n)`.

1. Compute `middle = low + (high-low)/2`.
2. Read that virtual cell.
3. On equality return true.
4. If the cell is smaller than the target, all earlier virtual cells are too small, so set `low = middle+1`.
5. Otherwise all later virtual cells are too large, so set `high = middle`.
6. An empty interval means no candidate remains.

The active interval always contains every possible match. Each unequal comparison preserves that fact and strictly reduces its length. This proves both correctness and termination. `long` holds the product and virtual positions. Only the individual row and column indices are narrowed, after division/remainder places them within Java array bounds.

A separate per-row binary loop uses the same argument inside each sorted row. It needs no ordering between rows and no column sorting, but can perform a search in every row. It is an alternative, not a way to make invalid flattening safe.

## Staircase search, step by step

Start at the top-right cell. The candidate area is rows `row..m-1` and columns `0..column`.

1. If the corner equals the target, return true.
2. If it is larger, every candidate below it in the same column is at least as large and therefore also too large. Drop that column with `column--`.
3. If it is smaller, every candidate to its left in the same row is at most as large and therefore also too small. Drop that row with `row++`.
4. If the rectangle becomes empty, return false.

Only active cells matter to this argument. Earlier eliminated rows or columns need not be revisited. Equality is checked before discarding anything, so duplicates do not break the reasoning. There are at most `m+n-1` visited cells for nonempty dimensions. Bottom-left works with the directions reversed. Top-left and bottom-right cannot support both elimination choices in the same way.

## Optimized implementation and ownership

`MatrixSearches` checks rectangular shape before any cell comparison. A null outer array or null row throws `NullPointerException`; unequal row lengths throw `IllegalArgumentException`. Empty outer arrays and rectangular zero-width arrays return false. Every row is checked even when the first row is empty. Shared row references are allowed because all queries are read-only. The caller must keep the matrix unchanged during a query.

The helper does not verify ordering. Scanning all adjacent values to prove the ordering is O(mn) work, which would hide the point of logarithmic queries. Ordering is a caller precondition. The statement of an ordinary judge problem supplies that precondition and rectangularity. The [practice adapters](../../problem-sets/matrix-membership-search.md) therefore omit a full shape scan, preserving problem 74's required logarithmic time.

```java
package atlas.arrays;

import java.util.Objects;

/** Read-only membership searches. Ordering is a caller precondition, not validated. */
public final class MatrixSearches {
  private MatrixSearches() {}

  /** No ordering needed. Shape validation O(rows), scan O(rows * columns). */
  public static boolean scan(int[][] matrix, int target) {
    int columns = rectangularColumns(matrix);
    for (int[] row : matrix) {
      for (int column = 0; column < columns; column++) {
        if (row[column] == target) return true;
      }
    }
    return false;
  }

  /** Sorted rows only. O(rows + rows * log(columns + 1)), O(1) extra state. */
  public static boolean eachRowBinary(int[][] matrix, int target) {
    int columns = rectangularColumns(matrix);
    for (int[] row : matrix) {
      int low = 0, high = columns;
      while (low < high) {
        int middle = low + (high - low) / 2;
        if (row[middle] == target) return true;
        if (row[middle] < target) low = middle + 1;
        else high = middle;
      }
    }
    return false;
  }

  /** Reading order must be nondecreasing, including every row boundary. */
  public static boolean flattenedBinary(int[][] matrix, int target) {
    int columns = rectangularColumns(matrix);
    // Shape checks add O(rows); only the search loop is logarithmic.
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

  /** Both rows and columns must be nondecreasing. O(rows + columns), O(1) space. */
  public static boolean staircase(int[][] matrix, int target) {
    int columns = rectangularColumns(matrix);
    int row = 0, column = columns - 1;
    while (row < matrix.length && column >= 0) {
      int value = matrix[row][column];
      if (value == target) return true;
      if (value > target) column--;
      else row++;
    }
    return false;
  }

  private static int rectangularColumns(int[][] matrix) {
    Objects.requireNonNull(matrix, "matrix");
    if (matrix.length == 0) return 0;
    int columns = Objects.requireNonNull(matrix[0], "row").length;
    for (int[] row : matrix) {
      Objects.requireNonNull(row, "row");
      if (row.length != columns) throw new IllegalArgumentException("rectangular matrix required");
    }
    return columns;
  }
}
```

## Detailed dry runs

For `[[1,3,5,7],[10,11,16,20],[23,30,34,60]]`, virtual positions are 0 through 11. Searching 16 starts with `[0,12)`, middle 6, row 1, column 2, value 16. It returns true immediately. Searching 13 follows these states.

1. Active [0,12), middle 6, cell (1,2), value 16. Set high to 6.
2. Active [0,6), middle 3, cell (0,3), value 7. Set low to 4.
3. Active [4,6), middle 5, cell (1,1), value 11. Set low to 6.
4. Active [6,6). No cell is inspected. Return false.

For `[[1,4,7],[2,5,8]]`, target 4 visits (0,2)=7, drops column 2, then visits (0,1)=4 and returns true. Target 6 visits 7, 4, 5, then leaves the bottom. The last rectangle is empty; 8 was in the discarded column and is too large. Nothing requires the walk to visit every value near the target.

## Runnable example

```java
package atlas.arrays;

public final class MatrixSearchDemo {
  private MatrixSearchDemo() {}

  public static void main(String[] args) {
    int[][] readingOrder = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
    int[][] overlapping = {{1, 4, 7}, {2, 5, 8}};
    int[][] rowsOnly = {{10, 20}, {1, 2}};
    System.out.println("reading-order 16: " + MatrixSearches.flattenedBinary(readingOrder, 16));
    System.out.println("reading-order 13: " + MatrixSearches.flattenedBinary(readingOrder, 13));
    System.out.println("overlapping staircase 4: " + MatrixSearches.staircase(overlapping, 4));
    System.out.println("overlapping flattened 4 (invalid precondition): "
        + MatrixSearches.flattenedBinary(overlapping, 4));
    System.out.println("rows-only binary 1: " + MatrixSearches.eachRowBinary(rowsOnly, 1));
    System.out.println("rows-only staircase 1 (invalid precondition): "
        + MatrixSearches.staircase(rowsOnly, 1));
  }
}
```

After compiling, run `java -cp 04-arrays/target/classes atlas.arrays.MatrixSearchDemo`. The actual output is retained below after execution. The deliberately invalid calls show concrete failed preconditions, not supported uses of those methods.

```text
reading-order 16: true
reading-order 13: false
overlapping staircase 4: true
overlapping flattened 4 (invalid precondition): false
rows-only binary 1: true
rows-only staircase 1 (invalid precondition): false
```

## Complexity analysis

**Scan.** Search-loop worst case O(mn). Including shape checks, O(m + mn). Auxiliary state O(1).

**Per-row binary.** Search-loop worst case O(m log(n+1)). Including shape checks, O(m + m log(n+1)). Auxiliary state O(1).

**Flattened binary.** Search-loop worst case O(log(mn+1)). Including shape checks, O(m + log(mn+1)). Auxiliary state O(1).

**Staircase.** Search-loop worst case O(m+n). Including shape checks, still O(m+n). Auxiliary state O(1).

For a nonempty matrix the search loops can stop at their first inspected cell. A checked helper still validates m rows first. For zero columns it returns after those checks. Space means auxiliary state, not the caller's matrix storage.

Staircase is not automatically fastest for every aspect ratio. A single sorted row can be binary-searched in O(log n), while a staircase walk can take O(n). A column-wise binary alternative gives the symmetric observation. The comparison guide explains why an O(m+n) method and an O(m log(n+1)) method cannot be ranked without dimensions and order promises. No claim of universally optimal rectangular search is made.

## Pattern recognition and failure conditions

When the statement says each row begins after the previous row ends, I can reason about one total reading order. When it says each row and each column is sorted, I can reason about a moving rectangle. If it only says rows are sorted, the safe narrowing happens inside a row. With no usable order, the scan remains correct.

Do not confuse this with binary search on the answer. Here a binary comparison selects positions in a known sorted sequence. Finding a kth value by counting cells below a candidate is a different problem and is not completed by this lesson. Likewise, later source rows remain unfinished even when they reuse this diagram or matrix representation.

## Edge cases and common mistakes

Empty outer input has no accessible first row. Zero-width rectangles must not divide by zero, but the virtual interval is empty and the loop is skipped. A null later row must not be hidden by an early matching first cell in checked helpers. Jagged rows invalidate the common-column indexing. Shared rows are harmless for a read-only query if their values meet the stated order.

Duplicate values affect which matching cell is found, not membership. Negative values and both signed integer extremes work because comparisons do not subtract values. Cast before multiplying dimensions; assigning an already-overflowed int product into long is too late. A wide virtual-size test uses shared constant rows to exceed the int product without allocating billions of distinct cells.

A top-right walk moves left for too-large values and down for too-small values. Reversing either direction discards candidates without proof. A binary half-open loop sets `high=middle`, not `middle-1`. Mixing inclusive and exclusive conventions can skip values or fail to terminate.

## Practice problems

Both verified problems are Medium. [74 Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) practices virtual row-major binary search. [240 Search a 2D Matrix II](https://leetcode.com/problems/search-a-2d-matrix-ii/) practices corner elimination under the weaker ordering. No unrelated Easy or Hard label is invented to fill a category. The [practice guide](../../problem-sets/matrix-membership-search.md) has increasing hints and separate original implementations.

## Revision notes

The order promise selects the proof. Flattening is a view, not an allocation. Staircase discards one active row or column on each unequal comparison. Validate shape costs separately from query work. Read-only membership does not promise first occurrence. Long virtual offsets avoid int product overflow.

## Interview questions and model answers

**Why can I not flatten every row/column-sorted matrix?** Rows can overlap in value, so reading order can drop at a row boundary. Binary search then has no valid sorted-interval invariant. `[[1,4,7],[2,5,8]]` is a small counterexample.

**Why top right?** It is the largest remaining cell in its active row and the smallest in its active column. A comparison therefore rules out a whole row or column. At top left, a target greater than the corner does not tell me which direction contains it.

**Is your general binary helper O(log(mn))?** Its search loop is. The full public helper checks all m row shapes first, so it is O(m + log(mn+1)). The ordinary 74 adapter relies on statement guarantees and is logarithmic.

**What changes if I need the first occurrence?** Membership code can stop at any equal cell. A row-major lower bound under a total reading order, or a separate specified search under partial order, needs a different contract and proof.

**Can I validate sorting once and reuse it?** Yes, if ownership or immutability ensures values and row references cannot change afterward. Otherwise a remembered validation can become false. This helper stores no such persistent validation state.

## Related concepts and source notes

See [matrix rotation](28-matrix-rotation.md), [ordering comparison](../../comparisons/matrix-search-order-contracts.md), [virtual binary pattern](../../patterns/virtual-row-major-binary-search.md) and [staircase pattern](../../patterns/staircase-rectangle-elimination.md). Current official statements and academic proofs are recorded in the source ledger. This lesson is original teaching and code, not copied editorial material.
