# Virtual row-major binary search

[Arrays](../04-arrays/README.md) | [Repository root](../README.md) | [Main lesson](../04-arrays/notes/29-search-in-matrix.md)

## Central idea and recognition clues

A rectangular matrix can be one sorted list without being stored as one array. If every row is nondecreasing and each row starts at or above the previous row's end, reading order is nondecreasing. That is the promise I need. "Sorted rows and sorted columns" by itself is weaker and does not establish it.

The virtual offset k maps to row k/n and column k%n. There is no copied array, no sort and no mutation. Membership asks whether any equal cell exists. It does not ask for the first equal position or a coordinate with a specified tie rule.

## Preconditions and failure conditions

Every row must have the same width n. Empty dimensions are supported by the general helper. A nonempty search must have n greater than zero. All reading-order neighbors, including row boundaries, must be nondecreasing. The matrix must stay unchanged for the duration of a search. Shared row references are permitted when their repeated values still satisfy this order.

`[[1,4,7],[2,5,8]]` violates the row-boundary condition. The half-open loop searching for 4 probes 2, then 8, then 5 and reports false. The target is at (0,1). This is not an obscure off-by-one error. The input does not satisfy the proof's premise. The [staircase pattern](staircase-rectangle-elimination.md) is valid there.

## Why it works

Keep the invariant that every possible matching offset is in [low,high). Initially that interval covers all cells. On a comparison with a value smaller than the target, nondecreasing reading order proves all offsets through middle are too small. On a larger value, all offsets from middle onward are too large. Equality ends the query. The next interval is strictly shorter on every unequal comparison, so the loop terminates.

The number of active positions is high-low, not high-low+1. That detail fixes both the midpoint and the boundary updates. Empty input begins with [0,0), so the loop never divides by a zero width. An offset is always less than m*n before it is decoded, making the derived row and column valid under the rectangularity precondition.

## Pattern diagram and worked example

Use `[[1,3,5,7],[10,11,16,20],[23,30,34,60]]`. The diagram follows one complete absent-target execution.

![Diagram: virtual row major binary search](diagrams/virtual-row-major-binary-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A["3 by 4 reading-order matrix; target 13"] --> B["Active offsets 0 to 12, upper end excluded"]
  B --> C["mid 6: cell 1,2 is 16; high becomes 6"]
  C --> D["mid 3: cell 0,3 is 7; low becomes 4"]
  D --> E["mid 5: cell 1,1 is 11; low becomes 6"]
  E --> F["Active offsets 6 to 6: empty, return false"]
```

</details>

Editable [diagram](diagrams/virtual-row-major-binary-search.mmd).

For target 13 in the example, the active intervals are [0,12), [0,6), [4,6), [6,6). The values examined are 16, 7 and 11. The final empty interval proves absence. For target 16, the first probe is already equal. A shorter successful trace does not change the worst-case bound.

## Template implementation

This ordinary 74 adapter receives a nonempty rectangle with the stronger strict row-boundary guarantee. It deliberately does not scan all row shapes. The general checked implementation lives in [MatrixSearches](../04-arrays/src/main/java/atlas/arrays/MatrixSearches.java) and adds O(m) shape checks.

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

`long high = (long) matrix.length * columns` casts before multiplication. The product of two nonnegative Java array lengths fits in long, even when it exceeds int. middle/columns is less than the row count and middle%columns is less than the column count, so those two results can be narrowed safely. Comparing cell values directly avoids subtraction overflow for signed extremes.

## Complexity and practical alternatives

With guaranteed shape and order, the loop takes O(log(mn+1)) time and O(1) auxiliary state. For nonempty dimensions this is the expected O(log(mn)) query bound. The checked helper takes O(m + log(mn+1)) because it visits every row reference first. Full sortedness validation would take O(mn), which is a separate cost, not hidden in the logarithmic claim.

A two-stage variant first locates the candidate row by its separated value range and then searches that row. It has the same logarithmic order under the strong promise, but it is not valid for overlapping row ranges. Binary search in every row needs only row sorting and costs O(m log(n+1)) query work. A scan works with no order. Building a flattened copy adds O(mn) time and storage and is unnecessary here.

For many queries, validate once only when ownership or immutability keeps the promise true afterward. This implementation does not cache validation and does not defend against concurrent mutation.

## Common variants and mistakes

A lower-bound loop can return the first matching virtual offset, but it keeps searching after equality and needs a separate final equality check. Membership code can stop immediately. A descending reading order needs reversed comparisons. A jagged matrix needs a different index mapping or independent row searches, not division by one common width.

Do not use n for the virtual length, physically allocate the flattened sequence, cast after an int multiplication, or mix high-inclusive and high-exclusive updates. Do not claim that a successful call on one partially ordered example makes flattening generally valid.

## Practice and related patterns

[74 Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) is currently Medium and free. Its two official examples pass the local ordinary-interface assembly. No online acceptance is claimed. Increasing hints and the full separate solution are in [practice](../problem-sets/matrix-membership-search.md).

Compare [staircase elimination](staircase-rectangle-elimination.md), [matrix ordering contracts](../comparisons/matrix-search-order-contracts.md) and [matrix traversal](../04-arrays/notes/26-matrix-traversal.md). Binary search on the answer and kth selection are different workflows, not covered source rows here.
