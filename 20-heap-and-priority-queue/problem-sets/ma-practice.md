[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: the middle of the merged order, and the kth fraction

The first problem is the two-array case of the merge, where no heap is needed and the walk can stop at the middle, and the second is the cursor reading over many sorted streams that are not arrays of values but sequences of fractions.

## 4. Median of Two Sorted Arrays

Hard. The median is a place in the merged order, so the merge only has to reach that place. Two cursors walk the fronts of the two arrays, the smaller front is the next value of the merged order, and the two values around the middle are kept rather than a merged array.

- Find the median of 1, 3 and 2, where the answer is 2.
- Then the median of 1, 2 and 3, 4, where the answer is 2.5, and say why two values have to be kept.
- Then the median of an empty array and the single value 1, and say why one cursor can run out first.

## 786. K-th Smallest Prime Fraction

Medium. For one fixed top place the fraction grows as the bottom place moves left, so each top place gives a sorted stream and its front is the fraction with the last place. A min heap of the fronts gives the kth fraction in k reads.

- Find the third smallest fraction of 1, 2, 3, 5, where the answer is 2 over 5.
- Then the first of 1, 7, and then the sixth of the same four values, where the answer is 2 over 3.
- Then say why the heap compares by multiplying across instead of dividing, and what the array being 1 and primes has to do with the answer being unique.

## The order to try them

1. Read [one cursor per array](../explanations/ma-heap.md) and write the merge from memory.
2. Solve 4, then say why the walk stops at the middle and why no heap is needed.
3. Solve 786, then say what each stream of the heap stands for.
4. Come back to [the row](../notes/12-merge-k-sorted-arrays.md) and say which reading each problem uses and why.

![Diagram: the practice route](../diagrams/ma-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[4 walks two fronts to the middle] --> B[The two middle values are kept]
  B --> C[786 reads one stream of fractions per top place]
  C --> D[A min heap holds the stream fronts]
  D --> E[The kth taken fraction is the answer]
```

</details>

## Where to read next

- [Median of Two Sorted Arrays](../solutions/median-of-two-sorted-arrays-4.md)
- [K-th Smallest Prime Fraction](../solutions/k-th-smallest-prime-fraction-786.md)
- [The guide this row reuses](../../07-sorting-algorithms/patterns/one-head-per-source.md)
