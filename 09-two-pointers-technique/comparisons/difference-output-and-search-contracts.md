# Choose pair identity before choosing the search

[Chapter](../README.md) | [Repository](../../README.md) | [Main lesson](../notes/20-pair-difference-problems.md)

![Diagram: difference-output-and-search-contracts](../diagrams/difference-output-and-search-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["What does one answer identify?"] --> B["Existence: one legal witness"]
 A --> C["Value pair: skip duplicate values"]
 A --> D["Index count: multiply runs"]
 A --> E["Rank: cumulative count and first true distance"]
 D --> F["Zero gap uses choose-two"]
 E --> G["Exact gap counts are not monotone"]
```

</details>

## One shared equation, several outputs

All these methods compare values from different occurrences. They differ in what the answer retains. Existence can stop after one witness. Unique-value output collapses repeated occurrences. Index counting keeps their multiplicity without listing them. Rank treats every index pair as a separate entry in an ordered distance multiset. Changing one output into another by replacing a counter with a set is not automatically correct.

For [1,1,2,2,3,3],gap 1, existence is true, unique values 2 and index count 8. The total pair-distance multiset has 15 entries. Exact gap counts may fluctuate with target; cumulative at-most counts are monotone. Rank search uses the latter.

## Quadratic pairs

Visit all original i<j. This needs no sorting or hash assumptions and is easy to check. Counting uses constant numeric state. Unique values need a set, while enumerating all gaps for rank uses quadratic memory. Small input and independent tests are good uses. It becomes wasteful when the output is only a count and sorted order can certify whole families.

## Prefix hashing

The earlier [hashing 2006 solution](../../08-hashing/solutions/difference-pairs-2006.md) counts earlier x-k and x+k frequencies before inserting x. Positive k makes those keys distinct. Its expected O(n) work uses O(u) key state and preserves original order. A changed zero-k contract needs a separate branch to avoid counting the same key twice. The earlier source and tests remain unchanged.

The new [sorted 2006 solution](../solutions/count-difference-2006.md) instead multiplies matching run lengths. It takes O(n log n) time and O(n) copy storage, but its sorted monotonicity is explicit and deterministic. These are alternatives. Neither is a stage required before the other, and this row does not claim the earlier problem was previously unsolved.

## Sorting and repeated binary search

After sorting, for each distinct lower value search for lower+distance among later positions. Checked arithmetic must handle long distance before addition, or compare widened differences instead. Each distinct lower value may need O(logn) search work. Zero requires a second occurrence. Binary searching boundaries can recover multiplicity. This is often clear, but repeating from scratch discards the fact that matching upper boundaries never move backward as lower increases.

## Sorting and two forward pointers

Reuse that monotone boundary. The scan is O(n) after sorting and its numeric state is constant. Defensive copies still make total auxiliary storage O(n). Equality needs either duplicate skipping for unique values or run products for occurrences. The [frontier proof](../patterns/sorted-difference-frontier.md) explains why candidates are retired, not merely why the loop ends.

Pair-sum opposite ends differ: changing either value upward increases a sum, while changing the lower value upward decreases a difference. Do not copy endpoint movements from the [sum template](../patterns/sorted-pair-boundaries.md). At-most difference uses a sorted valid suffix and batches partners. It is not the original subarray [sliding boundary](../notes/19-count-subarrays-under-valid-constraints.md).

## Selecting a distance rank

Materializing gaps costs quadratic memory. A cumulative O(n) count supplies a monotone predicate for [binary search on distance](../explanations/ranked-pair-distance-boundary.md). Its logarithm depends on numeric spread, not just n. Sorting happens once, outside the search. Distinct distances and index-pair rank are different contracts.

Original-index direction, online arrivals and mutation restrictions can change the choice. Sorting a copy respects no-write requirements but does not recover original order witnesses. A bounded-value histogram can be useful when its entire domain is small; allocating an array by an arbitrary maximum value is not O(n) space in general.
