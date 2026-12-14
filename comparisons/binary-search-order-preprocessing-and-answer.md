# A faster lookup can still be the wrong search

[Repository](../README.md) · [Searching](../06-searching-algorithms/README.md) · [Binary search](../06-searching-algorithms/notes/02-binary-search.md)

Before comparing running times, fix what the result means. Finding any match, preserving an original index, finding the first boundary and minimising a feasible answer are different jobs. Sharing a midpoint does not make their stopping rules interchangeable.

## Scan or trust an existing order

A scan needs no sorted order. It can return the first original index in O(n) time with O(1) storage. Binary search on an already nondecreasing int array returns any matching index in O(log(n+1)) time with O(1) storage. Both preserve the array. On unsorted input, only the scan's stated contract applies.

If I check sortedness before every binary search, the call is O(n), even if the search loop itself is logarithmic. That can still be useful as a defensive API, but its complexity must be honest. If the same stable data supports many lookups, validating once and preserving that invariant avoids repeated scans. Concurrent or intervening mutation requires fresh reasoning.

![Diagram: binary search order preprocessing and answer](diagrams/binary-search-order-preprocessing-and-answer.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["First fix the requested answer"] --> B["Original index in unsorted data?<br/>Scan or preserve an index mapping"]
 B --> C["Any match in already sorted data?<br/>Exact binary search can return at equality"]
 C --> D["First or last boundary?<br/>Equality cannot simply end the search"]
 D --> E["Minimum feasible answer?<br/>Prove a monotone feasibility direction"]
 E --> F["Same midpoint idea<br/>Different answer contracts and invariants"]
```

</details>

## Sort once or build an index

Copy-and-sort costs O(n) extra storage and O(n log n) preprocessing time, then O(log n) per search. For q queries the basic expression is O(n log n+q log n), not just O(log n). An index in the sorted copy differs from an original position. Pairing values with original indices can preserve that mapping but needs memory and a policy for duplicate answers.

A hash index can give expected O(1) equality lookup after expected O(n) preprocessing with O(n) storage. It does not preserve sorted order for range or neighbour questions automatically. Hash lookup is not a deterministic worst-case constant-time promise for every representation. A single unsorted query may not justify either preprocessing option.

The [scan comparison](linear-search-scan-sort-and-index.md) covers the sequential starting point. This page adds the sorted-space obligation and the difference between equality and boundary contracts.

## Any match or a boundary

Any equality is a complete answer for `BinarySearch.anyIndex`. It can return immediately. A first occurrence, last occurrence or insertion boundary needs more information. With [1,4,4,4,9],target 4, an any-match result 2 is valid, but the first index is 1 and the last is 3. Java Arrays.binarySearch also gives no particular duplicate guarantee. Its absent result encodes an insertion point as -(point)-1, whereas this library returns -1 for every absent target.

There is no general rule to interpret -1 as insertion point 0 in this library. That meaning belongs to a different API. Lower and upper bounds, first and last occurrence and insertion-position source rows remain planned and will receive their own implementations and proofs.

## Exact value or feasibility over answers

Searching a sorted array reads a value at the middle position and compares it to target. Binary search on answers asks whether a proposed answer is feasible, then uses a proven monotone feasibility direction to discard candidate answers. Its cost is O(log R) feasibility calls over a finite range of size R, multiplied by the cost of each check. A linear-time feasibility test does not produce logarithmic total time.

An exact number oracle such as 374 tells whether a fixed hidden value lies higher or lower. It is not an optimisation feasibility test. Both use directional information, but they should not be described as the same problem. A predicate that alternates feasibility across the domain breaks ordinary boundary elimination. The later answer-space chapter remains separate, not completed by this comparison.

## Decision checks

Do I have order or only a hope that data is nearly sorted? Does the output mean any matching sorted index or an original position? How many queries will reuse the preprocessing? Can the data change? Does equality end the requested job? How much does one midpoint observation or feasibility check cost? The answers choose the method.

The [candidate trace](../worked-examples/binary-search-candidate-interval.md) provides concrete success, failure and invalid-order examples. [Practice 704 and 374](../problem-sets/binary-search-practice.md) exercise valid exact-search contracts, not all the variants named here.
