# Compare the premise as well as the search cost

[Searching chapter](../06-searching-algorithms/README.md) · [Repository](../README.md)

A scan, direct rotated search and pivot-first search can return the same physical answer while relying on different facts. Choosing by the shortest code alone hides those facts. The source row teaches modified search and sorted-half identification. The later Find Minimum row is still separate even though the pivot alternative here needs a seam internally.

## Start with a scan

A scan works on arbitrary arrays and returns the first matching physical index in O(n) time. It needs constant extra working storage and no preprocessing. It is a useful default for a short array or a one-off query when no ordering promise exists. It is also a simple independent oracle for the faster algorithms.

## Direct distinct search

The direct method assumes a rotation of a strictly increasing array. It identifies one sorted half and tests the target against that half's endpoints. It discards roughly half the candidates after every unsuccessful midpoint comparison. That gives O(log n) time and O(1) auxiliary space. Its unique returned match is a physical index.

The method does not certify the input shape. `checkedDistinct` scans circular edges and rejects invalid ordering or duplicates first. The checked method therefore has O(n) total time. This is not a contradiction in the fast core; the two entry points make different promises about input verification.

## Pivot-first distinct search

The alternative first finds the unique minimum index, then selects one of the two sorted physical runs using the target and first value. Ordinary binary search works inside that chosen run. Two logarithmic stages still total O(log n), with constant auxiliary space. Avoid adding sorted coordinates and pivot offsets unless the mapping itself is part of the contract. The supplied alternative searches the actual physical run directly.

A reusable known pivot can help repeated queries, but this method recomputes it each call. The input must remain unchanged if a caller caches derived structure. No benchmark here establishes that two stages are slower or faster in wall-clock time. Count the work and state the conditions instead.

## Duplicate-aware search

With duplicates, equal endpoint/midpoint values can hide the seam. The separate method trims tied endpoints only after midpoint equality fails, and otherwise applies ordered-half logic. It returns any match and can take O(n) time in the worst case. Its storage remains constant. Do not label it a first-occurrence algorithm or carry over the distinct logarithmic guarantee.

Sorting a copy costs O(n log n) time and O(n) result storage, then supplies sorted coordinates rather than physical coordinates. Java Arrays.binarySearch requires sorted input and uses a different negative absence encoding. Calling it directly on a rotated array does not meet its contract. A read-only scan avoids these coordinate mistakes when the ordering premise is unavailable.

## Costs outside the query

Trace recording adds an immutable list of steps. Structural validation scans. Official-domain validation also scans values. These costs must appear alongside the core query cost. An input not mutated by the method can still be changed by another thread; no concurrency guarantee is offered. Choose the smallest API whose premise you can actually support.

![Diagram: Compare the premise as well as the search cost](diagrams/rotated-search-scan-pivot-and-duplicates.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Scan: arbitrary array, linear work"] --> N1
 N1["Direct distinct search: sorted-half proof"] --> N2
 N2["Pivot alternative: select sorted physical run"] --> N3
 N3["Checked methods add linear certification"] --> N4
 N4["Duplicates allow only small tie trims"] --> N5
 N5["Search returns physical positions, not sorted ranks"]
```

</details>

## Related teaching

[Main note](../06-searching-algorithms/notes/09-search-in-rotated-sorted-array.md) · [Modified search](../patterns/rotated-search-modified-binary-search.md) · [Sorted half](../patterns/rotated-search-sorted-half-identification.md) · [Worked trace](../worked-examples/rotated-search-present-missing-and-ties.md) · [Practice](../problem-sets/rotated-search-practice.md) · [Solutions](../solutions/rotated-search-33-and-81.md)
