# Rolling common candidates

[Hashing](../README.md) | [Repository](../../README.md)

## One invariant across several arrays

After processing the first j arrays, the candidate set contains exactly the values present in every one of those j arrays. Start with the first array's distinct values. For the next array, build its membership set and remove candidates absent from it. The same invariant then holds for j+1 arrays.

Use this when all collections must contain the answer. Do not confuse it with values appearing in at least one, at least two, or a majority. State the empty collection-of-arrays convention separately; there is no finite universal set of every possible int value. One empty constituent array makes the intersection empty.

![Diagram: rolling common candidates](../diagrams/rolling-common-candidates.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["First array 2,2,4,9<br/>candidates 2,4,9"] --> B["Next array 4,4,9,7<br/>membership set 4,9,7"]
 B --> C["Keep candidates present<br/>candidates 4,9"]
 C --> D["Last array 9,9,2<br/>membership set 9,2"]
 D --> E["Final candidates 9<br/>duplicates never add votes"]
```

</details>

[Editable source](../diagrams/rolling-common-candidates.mmd).

## Why duplicates do not vote twice

For arrays [2,2,4,9], [4,4,9,7] and [9,9,2], candidates begin {2,4,9}, shrink to {4,9}, then to {9}. A value occurring twice in the first input still appears in only one processed input. A global frequency count of raw occurrences would incorrectly promote duplicates to cross-array agreement.

Correctness is an induction on processed arrays. The next candidate survives exactly when it was already in all earlier arrays and is also in the next one. Removed values can never become common to all processed arrays later. This monotonic shrinking permits early termination once candidates are empty.

## Implementation choices and costs

The tested [two-input template](../patterns/consume-common-membership.md) uses successful removal to emit a unique answer. Across several arrays, keep a surviving candidate set instead. A fresh next-membership set and an iterator over candidates can remove absent values safely. Do not structurally mutate a HashSet from a foreach loop using set.remove; use iterator.remove or retainAll with a compatible membership set.

If array lengths sum to T and the initial candidate count is c, repeated scans cost expected O(T + r\*c) in a simple implementation for r arrays, plus backing-capacity iteration. This is not automatically O(T) for arbitrary reused oversized sets. Candidate counts only decrease, but repeated unchanged candidates can still be scanned many times. Storage holds candidates plus the largest current membership set, not all membership sets simultaneously.

A count-map variant can count one vote per array using a per-array set. It may retain all values encountered, a different space tradeoff. Sorting every array supports repeated pointer or binary-search approaches but incurs its own sorting and mutation/copy costs. None changes the output's set semantics.

## Failure boundaries and practice

For multisets, survivors need minimum counts across arrays rather than a Boolean. For stable output order, retain an explicit scan sequence instead of relying on HashSet iteration. For custom objects, equality and hashCode must agree and must not change while stored.

The main source row is the [two-array lesson](../notes/15-find-common-elements.md). [349](../solutions/intersection-349.md) supplies the direct baseline. [2657](../solutions/prefix-common-2657.md) grows two prefixes rather than adding entire arrays, so its update invariant is different. [Set versus multiset](../comparisons/set-and-multiset-intersection.md) explains what membership alone cannot remember.
