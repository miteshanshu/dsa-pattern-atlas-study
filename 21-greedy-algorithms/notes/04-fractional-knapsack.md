[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 4. Fractional Knapsack

## The problem in one line

When an item may be taken in part, the most value a capacity can hold comes from sorting the items by the value one unit of weight buys and taking them in that order, splitting the item that does not fit.

## The two readings

| Reading | Takes | Work |
| --- | --- | --- |
| a sort and a part | the value one unit buys | items times log of items |
| a sort, whole only | the item as it is | items times log of items |

The first reading is the fractional one: sort by the ratio, take each item whole while it fits, take the part that fits when one does not, and stop. The second takes only whole items in the same order, which is the same pass with the split removed, and it is not the same problem.

## On the lesson runs

| Case | Value |
| --- | --- |
| the lesson items, fractional | 240 |
| the lesson items, whole only | 160 |
| the best whole selection | 220 |
| one item of four into a capacity of two | 5 |
| two items that fit exactly | 20 |

| Case | Steps |
| --- | --- |
| the lesson items | 3 |
| a thousand items | 379 |

The lesson items are weight 10 worth 60, weight 20 worth 100 and weight 30 worth 120, and the capacity is 50. Their ratios are 6, 5 and 4, so the reading takes the first two whole for 160 and then 20 of the 30 for 80, which is 240. Taking whole items in the same order stops at 160, and the best selection of whole items is the last two, worth 220, which the greedy order misses because it spent capacity on the first item.

That gap is the row's point. The ratio order is right when the capacity can be divided, and it is only a heuristic when it cannot. The difference is not the sort; it is whether the item that does not fit may be split.

The steps are the items the reading looked at, and the thousand-item run stops at 379 because the capacity is full by then, which is the reading's own early exit rather than the length of the list.

## The code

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

## What it costs

The sort costs the items times the logarithm of the items, and the pass after it is one look per item until the capacity runs out, so the whole reading is the sort. One running total and one remaining capacity are kept, and the input is copied before sorting.

![Diagram: Sort by the ratio and split the last item](../diagrams/04-fractional-knapsack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort by the value one unit of weight buys] --> B[Take each item whole while it fits]
  B[Take each item whole while it fits] --> C[Split the item that does not fit]
  C[Split the item that does not fit] --> D[Stop when the capacity is full]
```

</details>

## Where to read next

- [Why the ratio order is safe](../explanations/fkn-ratio.md)
- [When the items have to be whole](../explanations/fkn-whole.md)
- [The fractional, the whole and the two practice readings](../comparisons/fkn-forms.md)
- [The ledger of this row](../worked-examples/fkn-ledger.md)
- [Practice route: a truck and a purse](../problem-sets/fkn-practice.md)
- [Value-to-Weight Ratio Sorting](../../patterns/value-to-weight-ratio-sorting.md)
