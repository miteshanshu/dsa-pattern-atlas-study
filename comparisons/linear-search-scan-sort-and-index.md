# Scan, sort or build an index?

[Linear search](../06-searching-algorithms/notes/01-linear-search.md) · [Pattern](../patterns/sequential-traversal-search.md) · [Repository](../README.md)

All three choices can help find data. They pay different setup costs and preserve different information. I first write down the result: original position, sorted position, existence, count, or every position. Then I check how often the query repeats.

## One original-position query

A scan on an unsorted array has no setup cost, preserves positions and uses constant auxiliary state for first/last/count. Worst-case time is linear. Sorting before one such query adds work and destroys positions unless each value travels with its original index. Even a pair representation needs a clear duplicate rule. Binary search of equal values does not automatically recover the smallest original index.

For all original indices, scanning has useful output order: positions are appended from left to right. A hash set records values, not positions. Replacing the list with a set loses exactly the information the question asks for.

![Diagram: Sequential search reasoning](diagrams/linear-search-scan-sort-and-index.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Name the required coordinate system"] --> B["Original positions: scan original order"]
 B --> C["Choose first, last, count or all"]
 C --> D["Sorted ranks: count smaller and equal"]
 D --> E["Emit sorted interval; not original positions"]
 E --> F["Repeated queries on fixed data?"]
 F --> G["Consider preprocessing and its memory cost"]
 G --> H["Retain positions or counts when required"]
```

</details>

## A sorted-position query

A copied sort and scan is a correct baseline for [2089](https://leetcode.com/problems/find-target-indices-after-sorting-array/). Count smaller and equal values to avoid ordering irrelevant pairs. Both methods return the same rank interval. Neither method returns original coordinates. The [worked rank proof](../worked-examples/linear-search-sorted-ranks.md) shows why counting works even when the input is unordered.

The copied-sort method allocates `O(n+k)` memory and costs `O(n log n+n+k)` time. The counting method allocates `O(k)` including output construction and costs `Theta(n+k+1)`. A claim of constant total space would ignore the answer list. For a tiny input, simplicity may matter more than the asymptotic difference, but the contract still cannot change.

## Repeated queries on fixed input

For `q` membership queries, repeated scanning costs `O(qn)` in the worst case. A value set can be built in expected `O(n)` time and gives expected `O(1)` lookup per query under normal hash behaviour, using `O(d)` space for `d` distinct values. Those are expected hash costs, not a worst-case universal guarantee. Keeping an index structure current when the input changes costs more work.

If I need first original positions, a map can store only the first index seen. If I need all positions, a map needs a list per value. If I need counts, it stores frequencies. Each data structure changes what is retained, so "use hashing" is not enough of an answer. These are selection comparisons, not additional completed hashing-source rows in this batch.

If the input is already sorted, logarithmic binary search avoids a full scan for existence. Finding the first sorted occurrence requires a boundary-aware variant. It remains a later source entry. If each query itself needs every one of `k` matching positions, emitting the answer still needs `Omega(k)` work, even after lookup is fast.

## Nested word membership

[2942](https://leetcode.com/problems/find-words-containing-character/) asks for word positions containing one character. Its scan costs `O(w+L)` where `L` is total text length. Prebuilding a set of characters for every word adds memory and setup. It can help if many independent character queries reuse the same word collection, but it is unnecessary for this single-query solution. The inner early stop keeps only one answer per word.

## Failure examples

Unsorted `[10, 1, 3]` gives no valid midpoint discard rule. Sorted `[1, 2, 2, 3, 5]` gives target `2` ranks `[1, 2]`, not the original indices `[1, 3]` from the input example. A set made from `[4, 4]` has one distinct value and cannot answer a frequency of two without extra information. A lowercase character mask cannot stand in for arbitrary UTF-16 membership without restricting the domain.

For revision, compare setup, query cost, update cost, required output and retained coordinates. A faster method that answers the wrong question is not an optimisation. The [practice page](../problem-sets/linear-search-practice.md) includes separate original solutions rather than borrowed editorials.
