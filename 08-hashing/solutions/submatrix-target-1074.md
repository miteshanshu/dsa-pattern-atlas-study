# 1074: count rectangles through row bands

[Hashing](../README.md) | [Repository](../../README.md) | [Practice](../problem-sets/prefix-count-practice.md) | [Official problem](https://leetcode.com/problems/number-of-submatrices-that-sum-to-target/)

![Diagram: submatrix target 1074](../diagrams/submatrix-target-1074.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Matrix rows: 1,-1 and -1,1<br/>Target zero"] --> B["Top 0, bottom 0<br/>Strip 1,-1 contributes 1"]
 B --> C["Top 0, bottom 1<br/>Strip 0,0 contributes 3"]
 C --> D["Top 1, bottom 1<br/>Strip -1,1 contributes 1"]
 D --> E["Total 5 rectangles<br/>Fresh prefix map for every band"]
```

</details>

The one-dimensional count becomes useful after fixing two rectangle boundaries. Choose the top and bottom row. For each column, sum the values in that band. Every rectangle with those row boundaries is now one contiguous interval of column totals.

## Contract and direct baseline

The official matrix is rectangular and nonempty, each dimension 1..100, entries -1000..1000, target magnitude at most 100000000. Two rectangles are different if any boundary differs. The local method rejects null, empty/ragged rows, sizes above 100 and values outside the official entry range. It accepts any int target safely and preserves every input row.

A direct baseline chooses top, bottom, left, right and sums every included cell. There are O(R squared C squared) rectangles and each can contain O(RC) cells, so this direct-cell method costs O(R cubed C cubed) time and O(1) auxiliary space. A two-dimensional prefix table can reduce the per-rectangle sum to O(1), giving O(R squared C squared) time and O(RC) storage. Neither needs the same hash scan, which makes direct cells a useful independent tiny-matrix oracle.

## Build and count one band

For each top row, create a zeroed long array strip of C columns. Extend bottom downward. Adding matrix [bottom][column] updates each strip entry to the sum from top through bottom at that column. Count target-sum contiguous intervals in strip with a fresh map. Seed 0 once, query prefix-target, then record the current prefix. Reuse the strip as bottom extends, but never reuse the frequency map between bands. Old band prefixes describe different rectangles.

For [[1,-1],[-1, 1]], target 0, band rows 0..0 has strip [1,-1]and contributes 1. Band 0..1 has strip [0, 0]and contributes 3. Band 1..1 has strip [-1, 1]and contributes 1. Total 5. These include two horizontal rectangles, two vertical rectangles and the full matrix. The 1D count within the zero band includes both singleton columns and their combined width.

## Why the reduction is exact

Fix top and bottom. The sum of a rectangle spanning columns [left, right) is the sum of strip [left..right), since both add precisely the same cells. The one-dimensional map therefore counts all valid column intervals for this row pair. Each rectangle has exactly one top/bottom pair and one nonempty column interval, so summing across row pairs counts it once and cannot merge distinct rectangles. No positivity assumption is used.

```java
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

class Solution {
    public int numSubmatrixSumTarget(int[][] matrix, int target) {
        Objects.requireNonNull(matrix, "matrix");
        if (matrix.length == 0) throw new IllegalArgumentException("nonempty matrix required");
        Objects.requireNonNull(matrix[0], "row");
        int columns = matrix[0].length;
        if (columns == 0) throw new IllegalArgumentException("nonempty rows required");
        for (int[] row : matrix) {
            Objects.requireNonNull(row, "row");
            if (row.length != columns) throw new IllegalArgumentException("rectangular matrix required");
        }
        // Official bounds keep every strip sum and total rectangle count in range.
        if (matrix.length > 100 || columns > 100) {
            throw new IllegalArgumentException("at most 100 rows and columns");
        }
        for (int[] row : matrix) for (int value : row) {
            if (value < -1000 || value > 1000) {
                throw new IllegalArgumentException("values must be within -1000..1000");
            }
        }
        long count = 0;
        for (int top = 0; top < matrix.length; top++) {
            long[] strip = new long[columns];
            for (int bottom = top; bottom < matrix.length; bottom++) {
                for (int column = 0; column < columns; column++) {
                    strip[column] += matrix[bottom][column];
                }
                Map<Long, Long> earlier = new HashMap<>();
                earlier.put(0L, 1L);
                long prefix = 0;
                for (long value : strip) {
                    prefix += value;
                    count += earlier.getOrDefault(prefix - target, 0L);
                    earlier.put(prefix, earlier.getOrDefault(prefix, 0L) + 1);
                }
            }
        }
        return Math.toIntExact(count);
    }
}
```

## Cost, arithmetic and alternatives

Validation scans all RC cells. There are R(R+1)/2 row bands. Each extension updates C totals and scans C prefixes. Under HashMap's dispersion assumption, total expected time is O(R squared C), including all-zero input where every rectangle matches. The strip and fresh map use O(C) peak auxiliary space; they are discarded or reused between bands. The full input is not copied or modified. The scalar result uses O(1) storage.

The largest possible rectangle count is (R(R+1)/2)*(C(C+1)/2). At 100 by 100 this is 25502500, fitting int. Every strip prefix has magnitude at most 10000000. Long keys and counts make intermediate arithmetic explicit; target subtraction remains safe for every int target. Math.toIntExact checks the required return conversion. The shape/value bounds are validated rather than inferred from a generic Java matrix.

Pairing the smaller dimension can reduce work to O(min(R, C) squared times max(R, C)) with an orientation-aware implementation. This version always pairs rows for a simpler contract. Do not claim the smaller-dimension bound for code that never switches orientation. Binary search or a positive-sum window is not justified by the signed entry domain.

## Independent checks and revision

Tests exhaust all ternary matrices through 2 by 3, compare every target-2..2 with direct cell enumeration, and check 1000 random shapes, examples, one-row/one-column cases within exhaustive coverage, invalid shapes, input preservation and 100 by 100 zeros. Separate native random harnesses enumerate rectangles directly. No online acceptance is claimed.

Explain why the map resets for every band, why strip does not reset when only bottom changes, and why each rectangle has a unique band. Compare the known-boundary [303 solution](prefix-range-303.md), the [1D invariant](../patterns/ordered-prefix-frequency-contract.md) and [main note](../notes/07-subarray-sum-equals-k.md). The matrix extension does not complete future source rows by itself.
