# The three questions side by side

![Diagram: three questions about one order](../diagrams/isb-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Stab every interval] --> B[Fewest points]
    B[Fewest points] --> C[Keep as many intervals as fit]
    C[Keep as many intervals as fit] --> D[Most kept by the same order]
    D[Most kept by the same order] --> E[Cover a whole stretch]
    E[Cover a whole stretch] --> F[Fewest ranges from zero]
```

</details>

## Three questions, one order

| Reading | What it keeps | The question |
| --- | --- | --- |
| Stabbing | Points | Fewest points |
| Selection | Intervals | Most intervals kept |
| Covering | Ranges from zero | Fewest ranges |

All three sort by an end and then take one greedy step at a time, and the answers mean different things: the first counts the points it placed, the second counts the intervals it kept, and the third counts the ranges it used to reach a target. Stabbing and selection always agree in number, which is the disjoint set bound; covering does not, because it has a target to reach rather than a list to hit.

## Why the same sort serves all three

The interval that ends first gives up the least room. For selection that means it should be kept; for stabbing it means a point at its end hits the most; for covering it means a range that starts inside the stretch and ends furthest is the one to take. The exchange argument behind each is the same move: replace the choice with the one that ends no later.

## Where the readings are confused

A stabbing count is not a covering count: four intervals can need two points while covering a target from zero takes three ranges. A selection count is not a number of points placed at particular positions, even when the two numbers match, because the selection reading never chooses a position.

## Where to read next

- [The stabbing rule](../explanations/isb-points.md)
- [The practice route](../problem-sets/isb-practice.md)
- [Interval stabbing with a greedy shot](../../patterns/interval-stabbing.md)
