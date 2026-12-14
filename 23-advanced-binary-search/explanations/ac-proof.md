# Why the greedy pass is exact

## The claim

The pass that places the first cow in the first stall and then each next cow in the first stall that clears the distance finds a placement whenever any placement exists. It is not a heuristic that usually works: on this problem the greedy placement is as good as the best placement, which is why the search over distances can rely on it.

## The exchange

Take any placement of the required number of cows that keeps every pair at least the distance apart, and write its stalls in order. Replace its first stall with the first stall of the row. That stall is at or before the one it replaced, so the distance to the second cow can only grow, and the placement still works.

Now look at the second cow. The greedy pass takes the first stall that is at least the distance beyond the stall it just took, which is at or before the stall the original placement used as its second cow, because that stall was already far enough from a stall that is now no further back. Replace, and the argument repeats. After as many steps as there are cows, the placement has become the greedy one.

So every valid placement can be turned into the greedy placement, which means the greedy placement exists whenever any placement does. The count the pass returns is therefore the largest number of cows that can be placed at that distance, and comparing it with the number required is an exact test.

## What the argument depends on

The positions are sorted, so earlier always means closer to the start and never further from a later stall. The distance is measured on a line, so moving one cow back cannot bring it closer to a cow after it. And the number of cows is a count rather than a set of named cows, so any cow can be moved anywhere. Drop any of those and the exchange stops working.

The argument also shows why the pass compares with the last cow taken rather than with the previous position in the array: the constraint is between chosen cows, and the positions in between are not chosen at all.

## Why it matters for the search

A feasibility test that is not exact makes the search return a number that looks plausible and is wrong, and the wrongness is invisible on the examples. Here the test is exact, the feasible distances form a prefix, and the largest feasible distance is the answer. The same exchange argument is worth keeping in mind for the two practice problems, whose passes are the same pass on a different set of positions.

![Diagram: the exchange argument](../diagrams/ac-proof.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Any valid placement] --> B[Move its first cow to the first stall]
    B --> C[Distance to the next cow only grows]
    C --> D[Move the second cow the same way]
    D --> E[Repeat for every cow]
    E --> F[The placement becomes the greedy one]
```

</details>

## Where to read next

- [Aggressive cows](../notes/05-aggressive-cows.md)
- [The pass itself, step by step](ac-greedy-pass.md)
- [Maximise the smallest gap between chosen items](../../patterns/maximise-minimum-gap.md)
- [Chapter 23](../README.md)
