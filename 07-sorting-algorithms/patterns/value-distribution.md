# Value Distribution

[Sorting chapter](../README.md) | [Repository root](../../README.md) | [Bucket Sort](../notes/09-bucket-sort.md)

## Let magnitude choose an ordered region

The clue is a numeric key whose relative size can choose a coarse range. A useful bucket function is monotone. Two values in different buckets already have a known relative order. Two values in the same bucket may still need comparison. This is stronger than arbitrary hashing, which intentionally mixes magnitude and does not allow sorted concatenation.

![Diagram: value-distribution](../diagrams/value-distribution.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Inclusive int endpoints<br/>min 7, max 91, range 85"] --> B["Map floor((key-7) times 4 / 85)<br/>Widen arithmetic first"]
 B --> C["Counts: 3, 3, 0, 1"]
 C --> D["Boundaries: 0, 3, 6, 6, 7"]
 D --> E["Write cursors scatter positions<br/>1, 3, 5, 0, 2, 6, 4"]
 E --> F["Coarse order only<br/>42, 38, 30 still needs sorting"]
```

</details>

## Preconditions and template

First settle the accepted domain and endpoint convention. A fixed [0,1) interval gives floor(b*x). An inclusive integer interval gives floor((x-min)*b/(max-min+1)). The runnable [order template](../src/main/java/atlas/sorting/DistributionBuckets.java) validates bucket count, scans integer endpoints in widened arithmetic, counts membership, computes boundaries and scatters original positions. The normalized-double overload rejects invalid values instead of silently clamping them into the data set.

A proof needs monotonicity and an in-range result. In the integer formula, offset is nonnegative and strictly below range. Multiplying by b and dividing by range therefore yields an index from 0 through b-1. Increasing offset cannot decrease its quotient. Equal keys have identical offsets and enter the same bucket.

## Trace the slice boundaries

Use keys `[42,7,38,7,91,15,30]` with b=4. Bucket IDs are `[1,0,1,0,3,0,1]`. Counts are `[3,3,0,1]`. Exclusive boundaries are `[0,3,6,6,7]`. Bucket 0 owns output positions 0 through 2, bucket 1 owns 3 through 5, bucket 2 is empty and bucket 3 owns position 6. Write cursors begin at each slice start. Appending by input order produces original positions `[1,3,5,0,2,6,4]`.

Equal keys preserve input order because the earlier arrival gets the earlier cursor position. This does not sort the slice containing `[42,38,30]`. Read [Per-Bucket Sorting](per-bucket-sorting.md) for that second obligation.

## Cost and failure conditions

Distribution uses O(n+b) time and storage. That claim does not include local sorting. Many empty buckets still cost O(b). A larger bucket count trades header cost for potentially shorter local work. Observed min and max describe this sample, not the distribution from which future values arrive.

A modulo map is not ordered. With ten remainder buckets, 19 maps after 20, so concatenation is wrong. An overflowing subtraction can turn a valid nonnegative offset negative. An endpoint equal to 1 is outside the normalized half-open interval. NaN evades ordinary less-than checks unless explicitly rejected. These are correctness failures, not merely worse performance.

## Variants and practice

Range buckets can contain records by key, normalized real values, or min/max summaries. Equal-frequency boundaries can suit a known nonuniform distribution, but selecting and searching those boundaries has its own cost. Recursive bucketing is another algorithm, not a free fix for skew.

[Height Checker](../solutions/bucket-height-checker-1051.md) uses ordered height intervals. [Maximum Gap](../solutions/range-gap-164.md) retains only extremal summaries. [Contains Duplicate III](../solutions/window-buckets-220.md) uses signed fixed-width cells and a time window, not sorted concatenation. The practice is in recognizing which information the output actually requires.

## Revision questions

Why is a hash bucket number insufficient for ordering? Which endpoint belongs in the final interval? How can two identical keys carry different payloads without losing stability? When does a sparse map avoid O(b) headers, and how would ordered iteration then be obtained? Those answers determine whether this template fits.


## Template implementation

This exact excerpt comes from the compiled [DistributionBuckets library](../src/main/java/atlas/sorting/DistributionBuckets.java). It uses the domain checks and slice arrays explained above. Run the complete library and demo rather than this fragment alone.

```java
    private static int index(int key, int min, long range, int count) {
        // Both subtraction and multiplication happen in long, including the full int range.
        return (int) (((long) key - min) * count / range);
    }
```
