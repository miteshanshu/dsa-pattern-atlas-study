# The chain reading

## The idea

Balloons that share no point cannot share an arrow, because one arrow is one point. So any set of pairwise disjoint balloons needs one arrow for each of its members, which makes the size of the largest such set a lower bound on the number of arrows.

The bound is reached. The scan in the other page shoots at the right end of the first unhit balloon, and the balloons it shoots at, taken in order, share no point: each shot happens at an end that is strictly before the next balloon's start, since otherwise that balloon would already be burst. So the scan produces a disjoint set with one balloon per arrow, and the two numbers are equal.

## Counting the chain

Sort by end and keep a table. For the i-th balloon in that order, the best chain ending at it is one plus the best chain over the balloons that finish strictly before it starts, and the table carries the best chain so far. A binary search over the sorted ends finds where that split is, which makes the table cost one sort plus a logarithmic step per balloon.

The table is the same shape as the classic weighted interval scheduling, with every weight equal to one. That is why the number it returns is a count rather than a value, and why it agrees with the scan.

## Why both readings are worth having

The scan is the reading to code: one pass, no table, no binary search. The chain reading is the reading to trust: it says what the number means, that the fewest arrows equals the largest set of balloons that cannot be shot together, and that equality is a statement about intervals rather than about this algorithm.

When a problem changes shape the two can part company. If each arrow had a cost or a range, the chain would become the weighted table and the plain scan would stop being right. If the regions were boxes in two dimensions, the chain would still be a lower bound and the scan would no longer reach it.

## What the row checks

Every set of one, two and three intervals with endpoints from 0 to 4 is run through the scan, the chain table and the search, and the three agree on all of them. Two hundred random sets of up to five balloons are checked the same way.

![Diagram: the chain reading](../diagrams/mna-chain.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Balloons sharing no point need one arrow each] --> B[The largest such set is a lower bound]
    B --> C[Sort by end and keep a table]
    C --> D[Add one to the best chain that finishes first]
    D --> E[The scan reaches the same number]
    E --> F[So the bound is the answer]
```

</details>
