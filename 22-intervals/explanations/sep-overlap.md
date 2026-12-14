# The overlap rules

## The rule

Two closed intervals share a point exactly when the later of the two starts is not past the earlier of the two ends. Written as one comparison: the larger start is at most the smaller end. That single test answers overlap, and the shared length is the smaller end minus the larger start plus one, floored at zero.

Containment is a different comparison: one interval holds another when its start is at most the other's start and its end is at least the other's end. Containment implies overlap, but overlap does not imply containment, and mixing the two up is the most common mistake with intervals.

## Why touching counts

Under the closed convention, 2 to 6 and 6 to 8 both contain 6, so they overlap. A program that tests for overlap with a strict comparison, the larger start being strictly less than the smaller end, reports that pair as separate. That is correct for half-open intervals and wrong here.

The row states the convention by testing exactly this pair: it must overlap, and the shared length must be one. The tests also check a pair with a real gap, 2 to 6 and 7 to 9, which must not overlap and must share nothing.

## Why the shared length floors at zero

Two intervals that do not overlap have a negative difference between the earlier end and the later start. The shared length must be zero there, not a negative number, so the subtraction is floored at zero. A version that forgets the floor returns a negative length, which then subtracts from a total and quietly inflates a free-day count.

## What the row checks

Every pair of small intervals is compared with a point-by-point walk: overlap is whether any point is in both, the shared length is how many points are in both, and containment is whether every point of the inner interval is in the outer one. Three hundred random pairs are checked the same way in the independent harness.

![Diagram: the overlap rules](../diagrams/sep-overlap.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Take the later start] --> B[Take the earlier end]
    B --> C[Later start not past earlier end]
    C --> D[They share a point]
    D --> E[Floor the shared length at zero]
```

</details>
