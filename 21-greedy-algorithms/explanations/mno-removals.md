[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Why the removal count is a subtraction

## The question

The problem asks how many intervals have to go so the rest do not overlap. Nothing in the statement asks which ones stay, and the answer is easier to see the other way round: keep as many as possible, then subtract.

## Why the two questions are the same

Every interval either stays or goes. If the largest set that can stay holds `k` intervals out of `n`, then `n - k` have to go, whatever they are. So the removal count is a question about the largest set that can stay, and the reading that answers it is the same one the previous row used on activities.

## Why the earliest end is safe

Take any best set of intervals that stay. Let `A` be the interval in it that ends first, and let `B` be the interval with the earliest end in the whole list, which is the one the rule would keep. `B` ends no later than `A`, so nothing that fits after `A` can clash with `B`: an interval that starts at or after `A`'s end also starts after `B`'s end. Swapping `A` out and `B` in keeps the set the same size and keeps every other interval in it valid, so some best answer contains the rule's choice. The same argument then runs on the intervals that remain, which is what makes the whole pass safe rather than just its first move.

## The boundary the statement fixes

The statement says intervals which only touch at a point are non-overlapping, and gives `[1, 2]` and `[2, 3]` as the example. So the test is `start >= lastEnd`, not `start > lastEnd`, and a shared endpoint lets both intervals stay. Writing the strict comparison instead answers a different problem: on the touching pair it removes one interval and reports 1 where the answer is 0.

That one character is worth keeping straight across rows. The pair chain of the previous row asks for a chain, where a pair may follow only when its left end is strictly greater than the other's right end, so the same two intervals count as one there and as two here. The rule is the same rule; the boundary is the problem's.

## What the reading does not need

It does not need to sort by the start, and it does not need a table. Sorting by the start puts a long early interval first and lets it block shorter ones that would have fitted, which is the failure the exchange argument rules out for the end. And a table of totals is only needed when intervals carry weights, which this problem does not have: every interval kept is worth one, so the count is the whole answer.

![Diagram: The kept count and the removal count](../diagrams/mno-removals.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Keep as many as possible] --> B[The rest is the removal count]
  B[The rest is the removal count] --> C[The earliest end is safe]
  C[The earliest end is safe] --> D[The test is at or after]
  D[The test is at or after] --> E[A shared endpoint keeps both]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/03-maximum-non-overlapping-intervals.md)
- [The fewest points that touch every interval](mno-stabbing.md)
- [The three questions and the boundary](../comparisons/mno-forms.md)
- [Maximum Length of Pair Chain](../solutions/maximum-length-of-pair-chain-646.md)
- [Exchange Argument](../../patterns/exchange-argument.md)
