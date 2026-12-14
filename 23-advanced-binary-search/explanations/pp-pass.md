# Why the greedy run is exact

## The claim

At a fixed candidate time, the scan that fills each painter as far as the candidate allows uses the fewest painters that any split can use. This page is the argument, because everything else in the row depends on it: if the count were only a heuristic, comparing it with the number of painters would decide nothing.

## The argument

Take any split that respects the candidate and compare it with the scan from the left. The scan closes a run only when the next board would take the run past the candidate, so the scan's first run ends at or after the first run of any valid split: a valid split's first painter also has to hold the boards from the start, and cannot hold more than the candidate allows. Replace the split's first cut by the scan's first cut. The second run of the split now starts no later than before and is shorter, so it still respects the candidate, and the rest of the split is untouched.

Repeat from that cut. Each replacement moves one cut to the right and never invalidates the runs after it, because a shorter run is always inside the candidate. When no cuts are left the split is the scan's, which means the scan's painter count is no larger than the count of any valid split. It is also valid itself, so it is the minimum.

## The two details that move the answer

A board longer than the candidate has to be refused before it is packed. Without that check the scan would open a run for it and carry on, and the count would look feasible while no split exists at that candidate at all.

The comparison is made against the candidate with the next board included, not against the candidate alone. A board that exactly fills a run closes that run rather than opening a new one, and getting this wrong adds a painter at every exact boundary, which shifts the answer silently.

## What the argument buys

Because the count is exact, one comparison decides a candidate, and because a larger candidate can only need fewer painters, the candidates that pass form a suffix of the range. A suffix is what makes the halving walk valid, and it is the same shape the fourth row's packing and the sixth row's load both rely on.

![Diagram: the greedy run](../diagrams/pp-pass.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[A candidate time] --> B[Walk the boards]
    B --> C{Would it overflow?}
    C -->|yes| D[Close the run]
    C -->|no| E[Add to the run]
    D --> F[Count the painters]
    E --> B
    F --> G[Compare with the budget]
    G --> H[A decision, not an estimate]
```

</details>

## Where to read next

- [Painter's partition](../notes/07-painter-s-partition.md)
- [Where the two ends of the range come from](pp-bounds.md)
- [The ledger of cases](../worked-examples/pp-ledger.md)
- [Chapter 23](../README.md)
