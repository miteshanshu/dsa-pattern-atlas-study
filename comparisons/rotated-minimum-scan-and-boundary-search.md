# Choose between a scan and a minimum boundary search

[Minimum lesson](../06-searching-algorithms/notes/10-find-minimum-in-rotated-array.md) · [Pattern](../patterns/pivot-based-minimum-search.md) · [Repository](../README.md)

The fastest asymptotic search is useful only when its input promise is available. I compare what each method knows, what it returns and what it actually reads. Sorting does not become necessary just because the physical array has a wrap.

![Diagram: Choose between a scan and a minimum boundary search](diagrams/rotated-minimum-scan-and-boundary-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["No rotation guarantee: scan or certify"] --> N1
 N1["Trusted distinct rotation: logarithmic search"] --> N2
 N2["Fixed last predicate: distinct inputs only"] --> N3
 N3["Duplicate tie: discard one equal endpoint"] --> N4
 N4["Checked certification adds linear work"] --> N5
 N5["Trace records add storage; raw core does not"]
```

</details>

## Linear scan

A scan needs no sorted-rotation guarantee. It works on random disorder and returns the first physical minimum if ties update only on strict improvement. It reads the full array, takes O(n) time and O(1) auxiliary space. For empty generic input it returns -1 as an index or an empty value result. It is the cleanest independent test oracle.

Sorting a copied array would use at least the copy's O(n) storage and more work than one scan. Sorting in place would also break the read-only contract. Neither is a sensible baseline when only a minimum is needed.

## Moving-right binary search on distinct values

This method trusts a strictly increasing source array after one rotation. It compares mid with the current high and discards about half the candidates. It returns the unique minimum index, which is also a valid sorted split. Time O(log n), ordinary auxiliary space O(1). The input is not certified within that bound.

The important distinction from target search is the kept midpoint. A target search can return when a value equals the target and usually discards mid after a failed equality. A minimum search has no target. When mid is below the right endpoint it remains a candidate, so high=mid. Mixing those templates can lose the answer or loop forever.

## Fixed-last first-true search

Keep the original last value and ask whether a position's value is at most that reference. Distinct rotation makes the predicate false on the high run and true on the low run. Unrotated input is all true. A first-true boundary loop returns the minimum index in O(log n) time and O(1) space.

This is a useful connection to lower bound, not a reason to make an arbitrary rotated array globally sorted. Duplicate input can break monotonicity. In `[1,1,1,2,1]`, the predicate is true, true, true, false, true. The fixed-last distinct-only API must not be used there.

## Duplicate-aware shrinking

Strict middle/right comparisons still discard a large region. Equality removes only the right endpoint, preserving its equal middle copy. A minimum occurrence is returned. It need not be the first occurrence or the strict drop. Worst-case time O(n), ordinary auxiliary space O(1). A trace can allocate O(n) records. No average-time bound is claimed.

The all-equal input and the hidden-zero family explain the loss of logarithmic worst-case information. This is not repaired by changing the equality branch to choose a convenient half. The two ambiguous hidden-zero arrays need opposite halves.

## Checked adapters and repeated work

The generic checked methods certify circular order before searching. The official checked adapters additionally enforce nonempty length<=5000 and values-5000..5000. Certification and domain checks are O(n) time, so total checked cost is O(n). The raw standalone 153 judge solution omits that scan because valid structure is part of the official problem.

If one immutable distinct array serves many target queries, store its verified split once and binary-search one physical run per query. Do not silently reuse an old split after mutation. For duplicates, a minimum witness alone is insufficient. An actual split must be found or validated before relying on sorted halves.

## A practical decision

No structural guarantee means scan or certify. A trusted distinct rotation supports either binary-search variant. Duplicates need the equal-copy branch and an honest linear worst case. A caller who wants a split needs the stronger contract, not merely a minimum value. [The witness explanation](../explanations/rotated-minimum-witness-and-split.md) shows why these answers differ. [153 and 154](../problem-sets/rotated-minimum-practice.md) make the distinct/duplicate choice explicit.
