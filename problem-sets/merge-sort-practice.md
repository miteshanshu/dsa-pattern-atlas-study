# Practice Decomposition and Sorted Frontiers

![Diagram: merge-sort-practice](../07-sorting-algorithms/diagrams/merge-sort-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    N0["Easy 977: two magnitude fronts, linear output"]
    N1["Medium 148: iterative linked run merging"]
    N2["Hard 493: count cross-half predicate"]
    N3["Match value, mutation and memory contracts"]
    N4["Later source rows are still unfinished"]
    N0 --> N1
    N1 --> N2
    N2 --> N3
    N3 --> N4
```

</details>

The [Merge Sort lesson](../07-sorting-algorithms/notes/04-merge-sort.md) joins balanced range decomposition with a merge of sorted frontiers. These problems use different parts of that reasoning. I read the actual output, mutation and space contract instead of forcing recursive array sorting into all three.

[Sorting chapter](../07-sorting-algorithms/README.md) · [Space and schedule comparison](../comparisons/merge-schedules-space-and-stability.md)

## Easy 977, Squares of a Sorted Array

The [official task](https://leetcode.com/problems/squares-of-a-sorted-array/) gives sorted values in [-10000,10000], length 1..10000, and asks for ordered squares. The follow-up asks for O(n). Squaring then comparison sorting is a valid baseline but not that follow-up.

Hint 1. The largest remaining absolute value is at an endpoint. Hint 2. Compare the endpoint squares and fill the answer from its last position. Hint 3. State what values belong in the unfilled prefix after each pointer move.

The [complete original solution](../solutions/sorted-squares-two-frontiers-977.md) leaves input unchanged and allocates a result. Multiplications fit int under this bounded domain. It passes 51623 independent local cases. This uses two frontiers without recursive divide and conquer.

## Medium 148, Sort List

The [official task](https://leetcode.com/problems/sort-list/) accepts 0..50000 nodes, values [-100000,100000], and asks for ascending order. Its follow-up is O(n log n) time and O(1) extra memory.

Hint 1. A one-node run is sorted. Hint 2. Merge adjacent runs at widths one, two, four and so on. Hint 3. Detach both runs, save their successor and retain the merged tail before reconnecting. Choose left on equal values if original identity order should stay stable.

The [complete original linked solution](../solutions/sort-list-bottom-up-148.md) meets the follow-up with one dummy node, fixed pointer state and no recursion. It reuses nodes and changes links. Its exact class passes 32528 independent identity/topology cases, including 50000-node boundaries. The test oracle's arrays are not part of native extra space.

## Hard 493, Reverse Pairs

The [official task](https://leetcode.com/problems/reverse-pairs/) counts i<j with nums[i]>2*nums[j], using 1..50000 full signed ints. This is not ordinary inversion counting.

Hint 1. Partition pairs into left-only, right-only and cross-half groups. Hint 2. After sorting both children, each left value admits a monotone prefix of right values. Hint 3. Widen before multiplying by two and count before merging changes the split membership.

The [complete original solution](../solutions/reverse-pairs-cross-half-493.md) keeps a separate cross-count frontier and merge frontier. It passes 491286 local cases against a direct pair oracle, including overflow extremes and maximum-count boundaries. An already ordered boundary does not imply zero pairs for negative inputs.

## Match practice to the actual limits

Medium 912 requests O(n log n) sorting and the smallest possible space. Linear-buffer mergesort demonstrates the time bound but does not optimize space against constant-space array alternatives. It is not mislabeled as a complete smallest-space solution in this batch.

The three selected free native statements, difficulties, starters and examples were fetched together. Local test counts describe different generated case sets; they are not solved-problem counts. No online submission, acceptance or personal solve is claimed. The later heap, merge-k and Count Inversions source rows remain unfinished.

For revision, explain which problem needs both mapped techniques, which needs only sorted frontiers, and why representation changes the extra-space answer.


[Repository root](../README.md) | [Sorting chapter](../07-sorting-algorithms/README.md)
