[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 19. Bitmask DP

## The problem in one line

When the state of a partial answer is just which items have been used, the state is a set, a set is a number, and a table indexed by that number fills in one sweep.

## Why it works

Take an assignment: several rows, each needing its own column, at a cost per pair. After filling some rows, everything that matters for the rest is which columns are already taken. That is a set of columns, and a set is a mask, one bit per column. So one table cell per mask holds the cheapest cost of filling that many rows with exactly those columns, and the cell for mask zero is free.

The transitions are the same everywhere: from a mask, try each item the mask does not hold, pay for it, and write the result into the mask that includes it. The number of items a mask holds is the row being filled, so the table knows where it is without being told. Every mask is written once, and the answer is the cell for the full mask, which holds every item.

The same shape answers a different question. If the goal is splitting values into equal groups, the cell for a mask can hold the running sum of the group being filled, reset to zero whenever a group closes, and the answer is whether the full mask closes on a group boundary.

## Two questions, one table

- [Walking the masks](../explanations/md-slot.md) of a small assignment in order.
- [The transition](../explanations/md-transition.md) from a mask to the masks after it.

The [comparison](../comparisons/md-forms.md) puts the two uses side by side, and the [worked ledger](../worked-examples/md-ledger.md) walks two rows and two columns.

## The code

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

- Reading the row from a counter instead of from the mask, which breaks as soon as the sweep reaches masks of the same size out of order.
- Forgetting to skip a column the mask already holds, which lets one item be used twice.
- Building the table downward, where the cells it reads are still empty.
- Expecting the table to be smaller than two to the number of items, which is what limits it to about twenty.

![Diagram: one cell per mask](../diagrams/19-bitmask-dp.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A set of used items] --> B[One number: a bit per item]
  B --> C[Each table cell is a mask]
  C --> D[Add one unused item]
  D --> E[The cell after that mask]
  E --> F[The whole table in one sweep]
```

</details>
