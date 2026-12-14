[Patterns](../README.md) | [Repository root](../README.md)

# State Compression

## Central idea and why it works

Many search problems have a state that is nothing but a set of items already used. A set of up to about twenty items is a number, one bit per item, so a whole table can be indexed by the state and each cell filled from cells that hold one item fewer. The item count of the mask says how far the search has got, so no separate counter is needed, and every state is written once. The same idea covers two different questions: a cell can hold the cheapest cost reached, or how full the current group is, and both read their answer from the full mask.

The rules:

- Name the state by what is used, not by what is left, and keep one bit per item.
- Read the progress from the mask's item count instead of carrying an index.
- Transition by adding exactly one unused item, and never by adding two.
- Fill from the empty mask upward, because every read is a smaller mask.
- Expect the table to double with each item, and say so before choosing this route.

## Complexity and when to choose it

Two to the number of items cells, and one transition per unused item per cell, so the work grows with two to the items times the items. Choose it when the item count is small and the state really is only a set, and prefer a plain loop, a greedy rule or a different table when the state carries more than membership, such as an order or a running total that cannot be recomputed.

## Template implementation

The row's engine: the table, filled by adding one column at a time.

```java
    /** The cheapest way to give every row its own column: the mask says which columns are taken. */
    public static MaskDpStats assign(int[][] cost) {
        int size = requireSquare(cost);
        long[] best = new long[1 << size];
        java.util.Arrays.fill(best, UNREACHED);
        best[0] = 0;
        int transitions = 0;
        for (int mask = 0; mask < best.length; mask++) {
            if (best[mask] == UNREACHED) {
                continue;
            }
            int row = Integer.bitCount(mask);
            if (row == size) {
                continue;
            }
            for (int column = 0; column < size; column++) {
                if ((mask & (1 << column)) != 0) {
                    continue;
                }
                transitions++;
                long candidate = best[mask] + cost[row][column];
                int next = mask | (1 << column);
                if (candidate < best[next]) {
                    best[next] = candidate;
                }
            }
        }
        int filled = 0;
        for (long value : best) {
            if (value != UNREACHED) {
                filled++;
            }
        }
        return new MaskDpStats(filled, transitions, best[best.length - 1]);
    }
```

## Where it goes wrong

- Carrying a separate counter for progress, which disagrees with the mask as soon as two masks of the same size are reached in a different order.
- Letting a transition add an item the mask already holds.
- Filling the table downward, where the cells it reads are empty.
- Choosing it for a state that is more than a set, such as one that also needs an order.
- Forgetting that twenty items already means a million cells.

![Diagram: the state as a set, one cell per mask](diagrams/state-compression.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The state is a set] --> B[A bit per item names it]
  B --> C[Transitions add or drop one]
  C --> D[Every state filled once]
  D --> E[Answers read from the last mask]
```

</details>
