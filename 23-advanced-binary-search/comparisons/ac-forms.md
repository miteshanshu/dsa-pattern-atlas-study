# The two readings of one boundary

## One walk, two ends

Every row of this chapter halving-walks a range and tests a candidate. What separates the rows is which end of the feasible block the answer sits at, and this row sits at the opposite end from the row before it.

| Reading | The test decides | The answer is |
| --- | --- | --- |
| Minimise a maximum | a capacity fits the work | smallest feasible |
| Maximise a minimum | a spacing fits the items | largest feasible |

The row before this one asks for the smallest capacity that still fits the work, so its feasible capacities are a suffix of the range and it keeps the low end. This row asks for the largest spacing that still fits the items, so its feasible spacings are a prefix and it keeps the high end. The two loops differ in one line, the direction the surviving half moves, and in one habit, the sentinel for the case where nothing is feasible.

## What the tests have in common

Both tests are single linear passes over sorted or given input, both count something, and both are exact rather than heuristic. In both, the mistake that matters is a test that is not exact: the search then returns a number that is consistent with a wrong test and looks right on the examples.

## Where they differ

The minimising test packs: it fills a group until the next item would overflow. The maximising test spreads: it places an item and then waits until the gap is cleared. Packing counts groups and asks whether there are too many; spreading counts items and asks whether there are too few. That inversion is why the two techniques are taught as separate guides even though the walk is shared.

## The two practice problems

Both of this row's picks are the maximising reading. The magnetic-force problem spreads balls over baskets and asks for the largest force, and the candy problem spreads a basket over prices and asks for the largest tastiness. Their passes are the same pass on a different set of positions, and the row's own problem is the third instance of it.

![Diagram: the two readings of one boundary](../diagrams/ac-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One halving walk] --> B[Minimise a maximum]
    A --> C[Maximise a minimum]
    B --> D[The test packs groups]
    C --> E[The test spreads items]
    D --> F[Keep the smallest that fits]
    E --> G[Keep the largest that fits]
```

</details>

## Where to read next

- [Aggressive cows](../notes/05-aggressive-cows.md)
- [The ledger of cases](../worked-examples/ac-ledger.md)
- [Maximise the smallest gap between chosen items](../../patterns/maximise-minimum-gap.md)
- [Binary search over a capacity with a greedy feasibility test](../../patterns/binary-search-greedy-feasibility.md)
- [Chapter 23](../README.md)
