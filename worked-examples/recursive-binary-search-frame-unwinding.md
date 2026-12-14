# Follow a miss into the empty child and back out

[Main guide](../06-searching-algorithms/notes/04-recursive-binary-search.md)

Use `[99,-8,-3,0,5,12,-99]`, selecting `[1,6)` and target four. Only `[-8,-3,0,5,12]` must be sorted. The exterior sentinels deliberately violate global order. The answer must still be an original index if found.


![Diagram: Follow a miss into the empty child and back out](diagrams/recursive-binary-search-frame-unwinding.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    N0["Frame one owns indices 1 through 5"]
    N1["Middle index 3 holds zero"]
    N2["Target four: call indices 4 through 5"]
    N3["Middle index 4 holds five"]
    N4["Call empty interval 4 through 3"]
    N5["Empty call returns minus one"]
    N6["Every waiting caller forwards minus one"]
    N0 --> N1
    N1 --> N2
    N2 --> N3
    N3 --> N4
    N4 --> N5
    N5 --> N6
```

</details>

## Descending calls

The root helper owns closed `[1,5]`, length five. Middle three holds zero. Since zero is smaller than four, positions one through three are ruled out. Frame one waits while the right child searches `[4,5]`.

Frame two has middle four, value five. Five is too large, so it waits for a left child `[4,3]`. Frame three sees low greater than high and returns `-1` without reading any array element. Frame two returns that `-1`; frame one returns it too. There are two probes but three helper calls. At the empty base, three helper frames are live, ignoring the public wrapper.

| Helper depth | Live closed bounds | Probe | Decision |
|---|---|---|---|
| 1 | `[1,5]` | index 3, value 0 | Return right child `[4,5]` |
| 2 | `[4,5]` | index 4, value 5 | Return left child `[4,3]` |
| 3 | `[4,3]` | None | Empty base returns -1 |

## A hit takes a different final step

For target twelve, the same root goes right. Frame two sees five at index four and calls `[5,5]`. Frame three sees twelve and returns index five. Every caller forwards five unchanged. Do not add the selected range's starting index again: middle was already an original coordinate. Here three probes and three helper calls occur, with no empty child.

## The initial empty range

Selecting `[2,2)` converts to closed `[2,1]`. The very first helper invocation is empty. There is no midpoint and no target comparison. This is why a blanket assertion that calls equal probes is false. Empty input is not an exceptional failure in the generic library.

The half-open variant produces a different middle sequence on even lengths, so duplicate matches need not have identical indices. Compare membership and range correctness, not exact trace identity, across the two interval conventions. For each implementation independently, derive its next bounds from its own invariant.
