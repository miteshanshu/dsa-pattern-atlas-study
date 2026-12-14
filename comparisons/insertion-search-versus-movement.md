# Insertion Search Is Not Insertion Movement

An ordered prefix answers where the key belongs. A storage representation decides what it costs to put the key there. I separate those questions before choosing [Insertion Sort](../07-sorting-algorithms/notes/03-insertion-sort.md).

[Repository](../README.md) · [Sorting chapter](../07-sorting-algorithms/README.md) · [Sorted prefix](../patterns/incremental-sorted-prefix.md) · [Shifting](../patterns/saved-key-shifting.md) · [Practice](../problem-sets/insertion-sort-practice.md)

## Linear search with shifts

Walk left while the predecessor is greater. This combines locating the gap with opening it. If a key needs d shifts, it needs d or d+1 key comparisons. Across the array, shifts total the strict inversion count I and time is Theta(n+I). Both key comparisons and movement adapt to low disorder. Equal keys stop the scan and retain identity order. A completely ordered input takes n-1 comparisons and no writes in this library.

## Binary search with the same shifts

Search the half-open prefix for its first value strictly greater than key. This is upper bound, so equal predecessors remain before the new occurrence. It uses O(log i) comparisons in a prefix of length i. The subsequent range still has to move. Summed over passes, worst-case comparison work becomes O(n log n), but shifts remain exactly I and worst-case movement remains quadratic.

The provided binary variant performs that search on every pass, even if key could simply remain at the end. Therefore ordered input costs Theta(n log n) comparisons and no writes. An append guard can retain linear best-case comparisons. The correct statement depends on actual code, not just the label binary insertion. Either variant can help when comparisons are expensive relative to reference movement, but no elapsed-time benchmark is claimed here.

![Diagram: insertion reasoning](../diagrams/insertion-search-versus-movement.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Few inversions or short range?<br/>Linear insertion can fit"] --> B["Expensive comparisons?<br/>Binary search finds the gap"]
 B --> C["Binary search still leaves array shifts<br/>Worst movement stays quadratic"]
 C --> D["Two sorted runs plus spare slots?<br/>Backward merge avoids repeated shifts"]
 D --> E["Large stream asks only for counts?<br/>Frequency index avoids materialization"]
 E --> F["General large unsorted input?<br/>Choose another sorting method"]
```

</details>

## Compare the operation models

Adjacent insertion uses I through I+n-1 key comparisons, I pair swaps and 2I array writes. Strict swaps keep it stable, with O(1) auxiliary state.

Linear shifting uses I through I+n-1 comparisons, I shifts and M moving-key placements. Strict shifts keep it stable, with O(1) auxiliary state.

Binary shifting uses O(n log n) comparisons but the same I shifts and M placements. Stability requires the after-equals boundary. Auxiliary state stays O(1).

Repeated selection uses n(n-1)/2 comparisons and at most n-1 pair swaps. Distant swaps can break stability. Auxiliary state is O(1).

Two-run backward merge uses O(m+n) comparisons and at most m+n output writes. Tie policy matters for records. It uses O(1) auxiliary state only because the contract already supplies spare output slots.

These bounds use nonempty-array shorthand; empty input needs no pass. Stats count array-slot assignments, not local temporaries, bounds tests or elapsed time. A shift and a swap are different units. One System.arraycopy call does not turn a linear move into O(1).

## A sorted prefix is not a selected-minimum prefix

Selection finalizes a smallest remaining value each pass. Insertion orders only the consumed input. An unread minimum can still move every existing prefix position. This difference explains the search and early-stop rules. Neither sorter may stop merely because one pass made no swap or shift. Their proofs certify different regions, but neither knows the unread region is ordered from that observation alone.

Take [2, 3,..., n, 1]. A left-to-right bubble schedule moves the final 1 left only one place per pass. Insertion crosses all n-1 predecessors in its final pass, so total work stays linear because I=n-1. Take [n, 1, 2,..., n-1]. Insertion shifts the leading n every pass, again totaling n-1 shifts. Low inversion count is more precise than saying a single value looks misplaced.

## Change representation when the target changes

A linked node can be placed after a known predecessor with constant link updates. Finding that predecessor can still be linear. [Medium 147](../solutions/insertion-sort-list-stable-147.md) keeps a tail append fast path and otherwise scans from the front. Its ordered-list best case is linear, worst case quadratic, with no array shifts.

[Easy 88](../solutions/merge-sorted-array-backward-88.md) supplies two already ordered runs and enough slots in `nums1`. Repeated insertion ignores useful structure. Fill output backward by taking the larger remaining run tail, and every source value is handled once. This meets the official O(m+n) follow-up without a second output array.

[Hard 1649](../solutions/create-sorted-array-frequencies-1649.md) asks for strict less/greater insertion cost, not the actual sorted container. At 100000 `instructions`, shifting a materialized array is the wrong representation. A Fenwick tree over bounded positive keys stores frequencies and answers both counts in logarithmic time. This is a practice extension, not completion of the later Fenwick source chapter.

## Decision and revision

Use linear insertion for small or provably low-inversion ranges. Consider binary insertion when comparison work is the bottleneck and quadratic movement is still acceptable. Use merging when two sorted runs are already given. Use a rank-count structure when the target is counts under a large stream rather than sorted materialization. General unrestricted large sorting needs another algorithm.

Do not infer speed solely from fewer comparisons, call linked insertion constant-time without locating its predecessor, or use a lower bound while promising stable records. For revision, give one input where linear search does fewer comparisons than unguarded binary insertion, one where binary uses fewer, and explain why both still move the same predecessors. Then identify the contract fact that makes each practice problem choose a different representation.
