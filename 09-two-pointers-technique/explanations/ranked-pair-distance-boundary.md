# Ranked pair distances through a monotone count

[Chapter](../README.md) | [Repository](../../README.md) | [Main lesson](../notes/20-pair-difference-problems.md)

![Diagram: ranked-pair-distance-boundary](../diagrams/ranked-pair-distance-boundary.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted 1,1,3; index distances 0,2,2"] --> B["Find rank 2; range 0..2"]
 B --> C["middle 1: cumulative count 1"]
 C --> D["Too few; low 2"]
 D --> E["low equals high 2; rank distance 2"]
 E --> F["Rank 3 also 2; keep multiplicity"]
```

</details>

## Rank counts positions, not distinct distances

For [1,1,3], the three index pairs have distances 0,2,2. Rank 2 and rank 3 both return 2. A set of distances would lose that multiplicity. Enumerating and sorting every gap is a useful independent baseline: O(n^2) gaps and O(n^2 logn) sorting time, with O(n^2) storage. It cannot scale like a count-only threshold probe.

## Count every accepted earlier partner

Sort once. For a fixed right, earlier partners increase in value as their index increases. Therefore the condition a[right]-a[left]<=D holds for a suffix ending immediately before right. Advance left while the gap exceeds D. Every earlier start before left is invalid; every index in[left,right) is valid. Add right-left. Equal values and D 0 work because the self position right is excluded from that half-open suffix.

When right increases, a fixed earlier gap cannot decrease, so a start already rejected never needs to return. Left only moves forward. Each index pair is counted at its unique right endpoint and never again. Total scan time is O(n), with O(1) numeric state. This is a sorted-position suffix proof, not a statement about original contiguous subarrays.

## First true threshold, including jumps

Let C(D) be that count. Increasing D cannot remove a pair, so C is nondecreasing. Search the smallest integer D for which C(D)>=rank. Start low 0 and high=max-min using long subtraction. The high endpoint accepts every pair, and rank validation ensures enough exist.

At middle, C(middle)>=rank means the first true threshold is in[low,middle]. Otherwise it is in[middle+1,high]. Each branch strictly shortens the inclusive integer range. At low==high it contains exactly the first true threshold. That threshold must be an actual pair distance: if no pair had that gap, C would equal the previous threshold's count and could not first cross rank there. For D 0 the predecessor is simply below the nonnegative distance domain.

For [1,1,3], rank 2, start [0,2]. Middle 1 counts just the duplicate 1 pair, so low becomes 2 and the search ends. Exact count at a distance is not monotone. It may be zero at 1 and positive at 2; binary searching exact equality would be wrong. The monotone predicate is at least rank cumulative pairs.

## Code, bounds and choices

The [core kthDistance](../src/main/java/atlas/twopointers/PairDifferences.java) clones and sorts once, then calls its private sorted threshold scan. Calling the public atMostCount inside the search would sort again at every midpoint. Both may return the same number, but their costs differ. rank is long; full-int spread is at most 4,294,967,295. Midpoint low+(high-low)/2 is safe in long. At most 32 bisections are needed, or none if every value is equal.

Total time is O(n log n + n log(R+1)), with O(n) defensive-copy storage and constant numeric search state. R is value spread, not input length. The [719 solution](../solutions/sorted-rank-distance-719.md) uses its narrower official nonnegative million-value domain and int return. It still counts with long. A histogram or bounded-value method is another option only when its domain cost is justified.

To check the boundary, enumerate all gaps independently on small unsorted arrays. At returned D, C(D)>=rank; when D>0, C(D-1)<rank. Include repeated distances, zero spread, first/last rank, negative int values in the broader core and maximum spread. The tests include every rank of exhaustive small arrays and random full-int cases.
