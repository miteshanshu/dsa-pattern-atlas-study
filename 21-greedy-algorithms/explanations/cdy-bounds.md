[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Why the larger bound is the fewest

## The question

Two passes produce two arrays of bounds, and the row keeps the larger at every child. That gives a valid assignment, which is easy to believe, and the fewest one, which needs an argument.

## Every valid assignment meets both bounds

Take any assignment that satisfies the rule and look at a rising run, a stretch where each child is rated higher than the one before. Along that run each child must get strictly more than the child before it, so the kth child of the run must get at least k sweets, which is exactly what the left pass gives it. The same argument read backwards applies to a falling run and gives the right pass's bound.

So both bounds are lower bounds on any valid assignment, and the larger of them is a lower bound too. No assignment can total less than the sum of the larger bounds.

## The larger bound is itself valid

The assignment that takes the larger bound at every child satisfies the rule. If a child is rated higher than its left neighbour, the left pass already made it at least one more, and taking a larger value only keeps that true. If it is rated higher than its right neighbour, the right pass did the same. Equal neighbours have no constraint at all.

## So it is the fewest

An assignment whose total equals a lower bound on every valid assignment is the fewest, and the larger bound is that assignment. That is the whole proof, and it is why the row can call the result the answer rather than a good guess.

## Where the proof does not generalise

The proof works because each child's constraint is one-sided and local: only the two neighbours matter, and each side's demand can be met by raising the child. A rule that made demands across more than a neighbour, or that lowered something when a child was raised, would not split into two passes.

![Diagram: Both bounds are lower bounds, so the larger is the answer](../diagrams/cdy-bounds.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Each child has a lower bound from the left] --> B[And a lower bound from the right]
  B[And a lower bound from the right] --> C[The larger bound meets both]
  C[The larger bound meets both] --> D[No assignment can go below either]
  D[No assignment can go below either] --> E[So the larger bound is the fewest]
```

</details>

## Where to read next

- [Why one pass cannot do it](cdy-left-right.md)
- [The row that teaches the reading](../notes/10-candy-distribution.md)
- [Two-Pass Greedy](../../patterns/two-pass-greedy.md)
- [The ledger of this row](../worked-examples/cdy-ledger.md)
