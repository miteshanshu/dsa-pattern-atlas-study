[Patterns](../README.md) | [Repository root](../README.md)

# Value-to-Weight Ratio Sorting

![Diagram: sort by the value one unit of the resource buys](diagrams/value-to-weight-ratio-sorting.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Each item pays a value per unit of the resource] --> B[Sort by that ratio]
  B[Sort by that ratio] --> C[Take in that order]
  C[Take in that order] --> D[Split the item that does not fit]
  D[Split the item that does not fit] --> E[Stop when the resource runs out]
```

</details>

## Central idea and why it works

When the thing that runs out can be divided, what matters about an item is not its total value and not its weight, but the value one unit of the resource buys: value divided by weight. Sorting the items by that ratio and taking them in order fills the resource with the most valuable units first.

The exchange argument is one sentence. Take any best answer and two items in it where a unit of the lower-ratio item is taken while some unit of the higher-ratio item is not; swap that one unit across, which keeps the total weight the same and does not lower the total value, because the unit moved to pays at least as much. Repeat until no such pair is left, and the answer left standing is the ratio order. That is why the last item may be split: the resource runs out in the middle of an item, and the part that fits is worth exactly its share.

Two special cases follow from the same statement and are worth naming, because most interview problems are one of them. When every item weighs the same, the ratio order is the value order, so sorting by value is enough. When every item is worth the same, the ratio order is the cheapest first, so sorting by cost is enough. Neither case needs a division, and both are still the same argument.

## Complexity and when to choose it

The sort costs the items times the logarithm of the items, and the pass after it is one look per item, so the whole reading is the sort. The space is a copy of the input if the caller's order must survive, and nothing else.

Choose it when the resource is divisible and the question asks for the most value: a knapsack that allows part of an item, a budget that buys fractions, a tank that takes part of a load. Do not choose it when the items have to be taken whole; that is a different problem, and the ratio order is only a heuristic there.

## Template implementation

```java
    /** Sorts by the value one unit of weight buys and fills the capacity in that order. */
    public static Run byRatio(int[][] items, int capacity) {
        int[][] byRatio = items.clone();
        Arrays.sort(byRatio, (one, other) -> Double.compare(
                (double) other[1] / other[0], (double) one[1] / one[0]));
        double taken = 0;
        int room = capacity;
        int steps = 0;
        for (int[] item : byRatio) {
            steps++;
            if (room == 0) {
                break;
            }
            int weight = item[0];
            if (weight <= room) {
                taken += item[1];
                room -= weight;
            } else {
                taken += (double) item[1] * room / weight;
                room = 0;
            }
        }
        return new Run(taken, steps);
    }
```

## Pitfalls

- Taking whole items in ratio order. The order is still the best heuristic, but it can be beaten by a plain choice: three items of weight 10, 20 and 30 with values 60, 100 and 120 fill a capacity of 50 for 160 in ratio order, while the last two alone are worth 220.
- Comparing ratios by dividing into integers. Two thirds and three quarters both truncate to zero; compare with cross multiplication or in a wider type.
- Sorting by value. It ignores what the item costs in the resource, which is the whole point.
- Sorting by weight. A light item that pays almost nothing is not better than a heavy one that pays a lot.
- Forgetting the split. When an item does not fit, the answer takes the part that does, not zero.
- Forgetting to stop. Once the resource is gone the rest of the list adds nothing, and counting it as a step overstates the work.

## Where to read next

- [Fractional Knapsack](../21-greedy-algorithms/notes/04-fractional-knapsack.md)
- [Why the ratio order is safe](../21-greedy-algorithms/explanations/fkn-ratio.md)
- [When the items have to be whole](../21-greedy-algorithms/explanations/fkn-whole.md)
- [Maximum Units on a Truck](../21-greedy-algorithms/solutions/maximum-units-on-a-truck-1710.md)
- [Exchange Argument](exchange-argument.md)
