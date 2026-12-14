[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Practice route: seats and energy

## The two problems

| Problem | Asks |
| --- | --- |
| 2037 Minimum Moves to Seat Everyone | pair students with seats |
| 1665 Minimum Initial Energy | order tasks before they run out |

Both are free on LeetCode, one Easy and one Hard. Neither has a deadline, and that is the point of pairing them with this row: they are the same reasoning about a resource that runs out, with distance in place of slots and energy in place of time.

## The order to try them

1. Read [why the latest free slot is safe](../explanations/jseq-slots.md) and write the slots reading from memory.
2. Read [the parent array](../explanations/jseq-union.md) and write the same reading with the jumps.
3. Solve 2037, then say what the exchange argument is when the resource is distance.
4. Solve 1665, then say what the order is computed from and why that order is safe.
5. Come back to [the comparison](../comparisons/jseq-forms.md) and say which order each problem sorts by.

## On the official examples

2037 gives seats 3, 1, 5 with students 2, 7, 4, where sorting both and pairing in order costs 4; seats 4, 1, 5, 9 with students 1, 3, 2, 6, which costs 7; and seats 2, 2, 6, 6 with students 1, 3, 2, 6, which costs 4.

1665 gives tasks [1, 2], [2, 4] and [4, 8], where 8 energy finishes all three; five tasks mixing cheap and expensive ones, where the answer is 32; and six tasks with gaps of six each, where the answer is 27.

## What to watch for

Sorting by the wrong key is the first mistake in both. For 2037 the key is the position itself, because the cost is distance and the cheapest pairing is the sorted one. For 1665 the key is the gap between what a task needs and what it spends, not the need and not the spend.

The second is forgetting that the energy problem's answer is a maximum over prefixes: the starting energy has to cover the worst moment of the chosen order, not the total spend.

The third is the one this row's own oracle made: a feasibility check that forgets the number of slots will happily schedule more jobs than there are slots.

![Diagram: The order to try the practice in](../diagrams/jseq-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Write the slots reading] --> B[Write it with the jumps]
  B[Write it with the jumps] --> C[Solve 2037]
  C[Solve 2037] --> D[Solve 1665]
  D[Solve 1665] --> E[Say which key each problem sorts by]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/05-job-sequencing-with-deadlines.md)
- [Minimum Number of Moves to Seat Everyone](../solutions/minimum-number-of-moves-to-seat-everyone-2037.md)
- [Minimum Initial Energy to Finish Tasks](../solutions/minimum-initial-energy-to-finish-tasks-1665.md)
- [The ledger of this row](../worked-examples/jseq-ledger.md)
