[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Practice route: a circuit and a route

## The two problems

| Problem | Asks |
| --- | --- |
| 134 Gas Station | the start that closes a circular circuit |
| 871 Minimum Refueling Stops | the fewest stops that reach a target |

Both are free, one Medium and one Hard. The first is the row's reading with nothing added. The second is the same quantity where the car chooses where to top up, which is why it needs a heap and why it is the honest limit of the row's rule.

## The order to try them

1. Read [why the restart is safe](../explanations/gsn-restart.md) and write the balance and restart from memory.
2. Read [the total, and where the restart stops working](../explanations/gsn-total.md) and say which decision the circuit does not have.
3. Solve 134, then say why the answer is unique.
4. Solve 871, then say what the heap holds and why the largest is taken.
5. Come back to [the comparison](../comparisons/gsn-forms.md) and say which reading each problem needs.

## On the official examples

134 gives gas 1, 2, 3, 4, 5 against cost 3, 4, 5, 1, 2, where station 3 closes the circuit, and gas 2, 3, 4 against cost 3, 4, 3, where nothing does.

871 gives a target of one mile with one litre of fuel and no stations, which needs no stop; a target of a hundred miles with one litre and one station ten miles away, which cannot be reached; and a target of a hundred miles with ten litres and four stations, which takes two stops.

## What to watch for

The first mistake is treating the total as the answer. The total says whether a circuit can be closed, not where it starts, and a positive total with the wrong start is still wrong.

The second is restarting at the station that failed instead of the one after it. The failing station has already been counted with the old start, and starting there again double counts it.

The third belongs to the road. The heap must be filled with every station the car has already passed, not only the ones it stopped at, because a station passed without stopping can still be used later; that is the whole reason the heap exists.

![Diagram: The order to try the practice in](../diagrams/gsn-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Write the balance and restart] --> B[Say why no start in the stretch works]
  B[Say why no start in the stretch works] --> C[Solve 134]
  C[Solve 134] --> D[Solve 871]
  D[Solve 871] --> E[Say what the choice of station changes]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/09-gas-station.md)
- [Gas Station](../solutions/gas-station-134.md)
- [Minimum Number of Refueling Stops](../solutions/minimum-number-of-refueling-stops-871.md)
- [The ledger of this row](../worked-examples/gsn-ledger.md)
