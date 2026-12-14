# Duplicate sets, counts and domain marking

[Main note](../notes/04-find-duplicates.md) | [Hashing chapter](../README.md) | [Repository](../../README.md)

These methods all find repeated values, but they retain different information and rely on different input contracts. I choose the required output first. A constant-space requirement can rule out an otherwise correct hash-based solution.

![Diagram: Alternative duplicate methods are selected by contract](../diagrams/duplicate-method-choices.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Alternative: exact existence<br/>Seen set"] ~~~ B["Alternative: counts required<br/>Frequency map"]
 B ~~~ C["Alternative: bounded positive domain<br/>Input sign marking if allowed"]
 C ~~~ D["Alternative: no hash structure<br/>Sort a copy; compare neighbours"]
```

</details>

## Seen set

A failed insertion proves that an equal earlier value exists. This is expected O(n) time and O(d) state for d distinct values under well-dispersed hashing. It stops early for existence. It cannot recover multiplicities or original indices unless extra state is kept. A second reported set removes repeated output on third and later copies.

## Frequency map

The map stores each value's multiplicity. It supports a repeated-count report and the transition 1 to 2. Expected time is O(n), state O(d), plus output. Counts do not decide the output order. LinkedHashMap can define first-arrival order; a transition list defines second-arrival order. A plain HashMap promises neither.

## Sorting

Adjacent equal values in sorted order reveal duplicates. Skip runs to report each repeated value once. Sorting takes O(n log n) time. Sorting a copy adds O(n) space and preserves the original array. Sorting the original changes it. Neither version preserves original positional order without extra metadata. If the caller wants sorted repeated values, sorting may match the output naturally.

## Sign marking

Under 442's official constraints, every value lies in 1 through n, and occurs once or twice. Index value-1 is available as its visitation marker. A negative slot means this value has appeared earlier. The original magnitudes remain available through absolute values. O(n) time and O(1) auxiliary state excluding output meet the problem's stronger requirement.

The implementation temporarily mutates the input and restores all signs on successful completion. This does not make it safe for concurrent readers during execution. It is invalid for arbitrary negatives, zero, values outside 1 through n, or three copies when the output must contain each repeated value once. Those conditions belong to a different contract.

## Range constraints

220 relaxes equality to a numeric distance and restricts index distance. A global exact set is insufficient. A sliding bucket map or ordered structure is needed. That is an extension exercise, not a replacement for the source's exact-duplicate methods. See [the solution](../solutions/duplicate-range-220.md) for why same and adjacent buckets are enough.

Revision question: if the same value appears four times, what should the output contain? Ask whether the caller wants distinct values, extra occurrences, equal index pairs or final counts. No collection can settle an unspecified contract.
