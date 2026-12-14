# Quick Sort Pivot Selection

![Diagram: 05-quick-pivot-selection](../07-sorting-algorithms/diagrams/05-quick-pivot-selection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Pivot policy alternatives: choose one"]
 N1["First value: simple deterministic baseline"]
 N2["Median of three: cheap sampling heuristic"]
 N3["Random index: expected balance"]
 N4["Plain quicksort still has quadratic worst time"]
 N0 --- N1
 N1 --- N2
 N2 --- N3
 N3 --- N4
```

</details>

A pivot policy controls how much unfinished work a partition leaves. It does not change the partition invariant. I separate the two decisions so a correct partition is not blamed for a poor sequence of pivot values.

## Recognition and preconditions

An active range contains at least two values. Select a value from that range. First-position selection is useful for a transparent baseline and repeatable worst-case demonstrations. Sampling first, middle and last often avoids the obvious ordered-input trap, but three observations cannot certify the median of the whole range. A uniformly random active index gives an expected-time argument over random choices for a fixed input.

## Template implementation and dry run

The complete policy code lives in [PivotPartition](../07-sorting-algorithms/src/main/java/atlas/sorting/PivotPartition.java), embedded in the [main note](../07-sorting-algorithms/notes/05-quick-sort.md). FIRST returns `a[lo]`. RANDOM returns `a[lo+random.nextInt(hi-lo)]`. MEDIAN_OF_THREE orders two sampled values, reduces the candidate with the third, and compares once more. It always makes three key comparisons and does not rearrange sample slots.

```java
private static int choose(int[] a, int lo, int hi, Policy policy, Random r, Counter c) {
        if (policy == Policy.FIRST) return a[lo];
        if (policy == Policy.RANDOM) return a[lo + r.nextInt(hi - lo)];
        int x = a[lo], y = a[lo + (hi - lo) / 2], z = a[hi - 1];
        if (compare(x, y, c) > 0) { int hold = x; x = y; y = hold; }
        if (compare(y, z, c) > 0) { y = z; }
        return compare(x, y, c) > 0 ? x : y;
    }
```

This exact method is part of the complete tested class linked above. Policy, Counter and compare are defined there. compare uses Integer.compare and increments the comparison counter.

For `[9,1,5,3,7]`, the samples are 9,5,7. First compare 9 and 5 and put the smaller into x. The candidates are now 5 and 9. Since 9 is above 7, replace y with 7. The last comparison chooses 7. That is a sample median; the complete array's median is 5. The distinction is visible even in five values.

The [template](../07-sorting-algorithms/src/main/java/atlas/sorting/PivotPartitionTemplates.java) uses a midpoint value for a short deterministic example. It inherits the quadratic worst-case warning. Do not attach the RANDOM policy's expected guarantee to that template.

## Why randomization helps, and its limit

For distinct keys, two ranks are compared only when one of them is the first chosen pivot among their intervening ranks. Summing those probabilities gives the familiar harmonic expected O(n log n) bound. A bad run of extreme pivots is still possible. Three-way grouping also removes all equal values together, so duplicates can improve the work substantially.

A fixed seed is useful for a reproducible example and tests. Those measurements describe that execution, not an average over all seeds or a timing benchmark. The Java generator is not a security primitive. Median-of-three is not introsort. A production hybrid can switch algorithms after a depth budget; this lesson does not implement that fallback.

## Cost, mistakes and alternatives

FIRST and RANDOM do O(1) selection work per partition. The sampled policy adds three key comparisons here. `keyComparisons` reports that cost separately from actual examined partition values through its formula. Avoid overflow from adding lo and hi or subtracting two keys. Avoid reading a pivot slot after swaps. Never write that randomization guarantees O(n log n) worst-case time.

If a worst-case bound matters, compare merge sort or a suitable heap-based/hybrid sort. If stability matters, this swapping quicksort is the wrong tool regardless of pivot quality. A nearly sorted small input can favor insertion sort; pivot policy is not a universal answer to every sorting requirement.

## Revision, practice and sources

Can a sample median differ from the true median? Can logarithmic stack coexist with quadratic time? Does a seed prove an expected bound? Use [quick sort's tests](../07-sorting-algorithms/src/test/java/atlas/sorting/PivotPartitionTest.java) and [worked ledger](../worked-examples/quick-partition-ledger.md). [75](https://leetcode.com/problems/sort-colors/) shows that fixed labels do not need randomized pivot selection at all. [315](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) uses a different stable partition to preserve index order.

Sources [Princeton](https://algs4.cs.princeton.edu/23quicksort/), [its study guide](https://www.cs.princeton.edu/courses/archive/fall20/cos226/lectures/study/23Quicksort.html) and [Open Data Structures](https://opendatastructures.org/ods-java/11_1_Comparison_Based_Sorti.html). [C++ sort reference](https://en.cppreference.com/w/cpp/algorithm/sort) provides a separate example of why worst-case sort guarantees need more than plain quicksort; it is not this Java implementation's contract.

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
