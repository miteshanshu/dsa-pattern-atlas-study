[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Why one pass cannot do it

## The question

The rule at every child mentions two neighbours, and a pass in one direction only ever sees one of them. The row's lesson is small enough to show the failure of a single pass in three children, and the reason it fails is worth stating plainly.

## What a left pass gives

Reading from the left, a child rated higher than the one before it gets one more sweet than that child, and every other child keeps the minimum of one. That is exactly the bound the left neighbour demands, and it is correct as a bound: no valid assignment can give that child fewer.

It is not correct as an answer. In 1, 0, 2 the left bounds are 1, 1, 2, and the first child is rated higher than the second but receives the same one sweet, which the rule forbids. The pass never looks rightwards, so it never sees the child it is violating.

## What a right pass gives

Reading from the right is the same pass with the comparison the other way round, and it produces the bound the right neighbour demands: 1, 1, 2 becomes 2, 1, 1 on the same array, which now underpay the last child instead.

## Why the two together are enough

Each pass produces a lower bound that every valid assignment must meet, and taking the larger of the two at every child meets both bounds. Nothing else is needed, because a child's only constraints are its two neighbours, and each of them is satisfied by the bound that came from that side.

That is the whole reading: one pass per side, then a maximum. The row's second explanation turns the same argument into the proof that the total is the fewest.

![Diagram: Each pass sees one side only](../diagrams/cdy-left-right.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The left pass sees only the left neighbour] --> B[A rising run pushes the bounds up]
  B[A rising run pushes the bounds up] --> C[The right pass sees only the right neighbour]
  C[The right pass sees only the right neighbour] --> D[A falling run pushes other bounds up]
  D[A falling run pushes other bounds up] --> E[Neither pass alone is right]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/10-candy-distribution.md)
- [Why the larger bound is the fewest](cdy-bounds.md)
- [Two-Pass Greedy](../../patterns/two-pass-greedy.md)
- [The ledger of this row](../worked-examples/cdy-ledger.md)
