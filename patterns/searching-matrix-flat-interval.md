# Flattened matrix search is an interval over virtual offsets

[Lesson](../06-searching-algorithms/notes/13-search-in-2d-matrix.md) | [Searching](../06-searching-algorithms/README.md) | [Repository](../README.md)

![Diagram: Flattened matrix search is an interval over virtual offsets](diagrams/searching-matrix-flat-interval.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2 5 9 / 12 14 18 / 23 28 31\nTarget 18; active offsets [0,9)"] --> B["mid 4: value 14\nlow becomes 5"]
 B --> C["mid 7: value 28\nhigh becomes 7"]
 C --> D["mid 6: value 23\nhigh becomes 6"]
 D --> E["mid 5: value 18\nreturn row 1, column 2"]
```

</details>

I use this pattern when rows form one nondecreasing reading order. It is not enough that each row and each column is sorted. The gap between two rows must also respect the virtual order. No flattened copy is needed. The result contract here is any matching coordinate, not the first duplicate.

## Preconditions and the map

Let m and n be stable dimensions. For nonempty input, offset k in `[0,m*n)` maps to row `k/n` and column `k%n`. The remainder is in `[0,n)` and the quotient is below m. Zero width gives an empty range, so the loop never divides by zero. Cast before multiplying the dimensions. Narrow the quotient/remainder to int only after their bounds follow from k.

The [MatrixOrderSearch](../06-searching-algorithms/src/main/java/atlas/searching/MatrixOrderSearch.java) generic API can search a borrowed view, a checked snapshot or a synthetic Matrix. All need stable O(1) reads. A borrowed view validates shape in O(m), not order. A checked snapshot copies and validates all order in O(m+mn). The query itself must not quietly redo either preparation.

## Invariant, update and termination

Every possible equal offset stays in `[low,high)`. The initial range covers all cells. For value below target, all earlier offsets are no larger, so low becomes middle+1. For value above target, all later offsets are no smaller, so high becomes middle. Equality ends the query. Each mismatch shortens high-low and never removes an equal candidate under the order promise. An empty interval proves absence.

The exact standalone implementation for official 74 is below. That statement already guarantees nonempty rectangular input, nondecreasing rows and strictly separated row boundaries. A prevalidation scan would defeat its required logarithmic query bound.

## Template implementation

```java
class Solution {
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

## A complete trace

Use `[[2,5,9],[12,14,18],[23,28,31]]` and target 18. Start `[0,9)`, middle 4 maps to `(1,1)=14`. Keep `[5,9)`. Middle 7 maps to `(2,1)=28`. Keep `[5,7)`. Middle 6 maps to `(2,0)=23`. Keep `[5,6)`. Middle 5 maps to `(1,2)=18`, so return true. The generic trace returns that coordinate and every interval/probe. For target 19 the same initial path ends after value 18 raises low to 6 and `[6,6)` becomes empty.

## Complexity and choices

The query needs O(log(mn+1)) reads and O(1) retained state. A trace needs that many stored records. For one row, ordinary row binary search is the same kind of reduction. For separated row ranges, a two-stage search first chooses one row then searches it, also logarithmic. Searching every row is valid under a weaker promise but costs O(m log(n+1)). Physically copying and sorting the matrix would add work, storage and possibly change coordinate meaning.

Do not use int multiplication for mn, decode by m instead of n, mix inclusive/high-exclusive updates, or claim sorted axes imply sorted reading order. On `[[1,4,7],[2,5,8]]`, target 4 is present but this loop returns false. The [corner pattern](searching-matrix-corner-candidates.md) works there. Descending order requires different comparisons. Jagged rows need separate row searches or a separately derived offset map.

[74 practice](../problem-sets/searching-matrix-contract-practice.md) includes verified constraints, hints and a separate solution. [Probe ledger](../worked-examples/searching-matrix-probe-ledger.md) shows exact code outputs. The earlier [Arrays virtual-index guide](virtual-row-major-binary-search.md) remains unchanged and provides another absent-target example.
