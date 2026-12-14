# Modified Merge Sort, count cross pairs while merging

[Arrays](../04-arrays/README.md) | [Count Inversions](../04-arrays/notes/32-count-inversions.md) | [Root](../README.md)

## Central idea and recognition clues

The array has a positional pair condition: an earlier value must be strictly greater than a later value. I divide contiguous positions, recursively settle within-half pairs, then use sorted halves to count all cross pairs without enumerating them. Sorting is a useful intermediate result, not the requested output.

Look for static pair counting, i < j, and a comparison that becomes monotone once each half is sorted. This exact template requires greater-than, not every possible pair predicate. If a transformed threshold is involved, first prove where the qualifying region begins or ends. Reusing the count step blindly is unsafe.

## Why it works and preconditions

Every eligible pair falls into exactly one of three groups: both indices left, both right, or first left and second right. The groups do not overlap. Recursive calls return sorted halves and their correct internal counts. During merge, rightValue < leftValue means every unmerged left value is greater than that right value. Add mid-left, then consume the right value. When leftValue <= rightValue, consume left without a count. Future right values cannot be smaller than that left value.

This counts a cross pair exactly once, at its right member's consumption. The merged range is sorted, establishing the parent's precondition. Range length decreases on recursion and every merge iteration consumes one item, so both levels terminate. Null is rejected; empty ranges are valid. This implementation uses a private clone, not caller mutation.

These exact methods belong inside [InversionCounts](../04-arrays/src/main/java/atlas/arrays/InversionCounts.java), which imports Objects. They are not a standalone file. One work buffer is reused through all recursive calls.

## Template implementation

```java
    public static long byMergeSort(int[] input) {
        Objects.requireNonNull(input, "input");
        int[] values = input.clone();
        return sortAndCount(values, new int[values.length], 0, values.length);
    }

    private static long sortAndCount(int[] a, int[] work, int lo, int hi) {
        if (hi - lo < 2) return 0;
        int mid = lo + (hi - lo) / 2;
        long count = sortAndCount(a, work, lo, mid)
                + sortAndCount(a, work, mid, hi);
        int left = lo;
        int right = mid;
        int out = lo;
        while (left < mid && right < hi) {
            if (a[left] <= a[right]) {
                // Equal values do not form strict inversions.
                work[out++] = a[left++];
            } else {
                work[out++] = a[right++];
                count += mid - left;
            }
        }
        while (left < mid) work[out++] = a[left++];
        while (right < hi) work[out++] = a[right++];
        System.arraycopy(work, lo, a, lo, hi - lo);
        return count;
    }
```

## Worked example and step-by-step dry run

For [3,1,2,1], left [3,1] contributes one and becomes [1,3]. Right [2,1] contributes one and becomes [1,2]. The final equal 1 comparison takes the left item. The right 1 then pairs with 3, adding one. The right 2 also pairs with 3, adding one. Append 3. Four total inversions, sorted working result [1,1,2,3], untouched original input.

![Diagram: merge-cross-inversions](diagrams/merge-cross-inversions.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted left 1, 3<br/>Sorted right 1, 2"] --> B["Equal front values 1 and 1<br/>Take left; add zero"]
 B --> C["Right 1 is smaller than left 3<br/>One left value remains: add 1"]
 C --> D["Right 2 is smaller than left 3<br/>Again add 1"]
 D --> E["Append left 3<br/>Cross count 2; internal counts 1 and 1"]
 E --> F["Total 4<br/>Every pair belongs to exactly one group"]
```

</details>

[Editable source](diagrams/merge-cross-inversions.mmd).

## Complexity

Each level merges n items in total. The number of levels is logarithmic because the index range halves. Time is O(n log(n+1)), with O(n) arrays and O(log(n+1)) stack. The wrapper's clone and work allocation still cost linear time/space even when data is already sorted. Returning just one long does not remove those private arrays.

## Variants and alternatives

The same pair partition supports a separate cross-count pass for other monotone comparisons, followed by an ordinary merge. Reverse-pair doubled thresholds need long multiplication and their own pointer proof. Minimum adjacent swaps to increasing order equals strict inversions, but arbitrary swaps do not. Per-index right-smaller counts can instead carry original indices through a merge; this implementation returns only a total. [Fenwick counting](fenwick-inversion-counting.md) is a natural alternative when each position's contribution is useful.

## Common mistakes and failure conditions

Taking right on equality and adding remaining-left counts overcounts duplicates. Counting only adjacent descending pairs misses nonadjacent inversions. Sorting the entire input before partitioning loses the original relation. A merge routine that does not copy its sorted result back breaks its parent's assumptions. A subtraction-based comparator can overflow on MIN_VALUE and MAX_VALUE. A total int can overflow even for a small-valued descending permutation.

This static method does not update an existing result after arbitrary edits. It also does not output the actual inversion pairs. There can be quadratic output size if pair listing is required.

## Practice and related patterns

The [direct inversion practice](../problem-sets/inversion-counts-and-right-smaller.md) includes increasing hints and an original complete input/output adapter. See the [worked trace](../worked-examples/inversions-halves-and-ranks.md) and [comparison](../comparisons/merge-count-vs-fenwick.md). The quadratic oracle remains useful for testing, not large judge inputs.


## Sources

The [TU Delft lecture](https://ocw.tudelft.nl/wp-content/uploads/Algoritmiek_Counting_Inversions.pdf) and [Stanford CS161 notes](https://web.stanford.edu/class/archive/cs/cs161/cs161.1138/programming/Week_3.pdf) support the disjoint-pair partition and remaining-left argument. This template, proof and duplicate-aware trace are independently written. See the source ledger for pseudocode caveats.
