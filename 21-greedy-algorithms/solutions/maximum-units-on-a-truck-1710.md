[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 1710. Maximum Units on a Truck

## The statement

Every box type gives a number of boxes and the units each of those boxes holds, and the truck holds a fixed number of boxes. Any boxes may be loaded as long as the count does not exceed the truck size, and the question is the most units the truck can carry.

## Hints

1. Every box takes one slot, so the only thing that differs between boxes is how many units it holds.
2. Sorting the types by units per box and loading the fullest boxes first fills every slot with as much as it can hold.
3. A type with more boxes than slots left is taken only up to the slots left, and then the truck is full.

## The solution

```java
package atlas.greedy;

import java.util.Arrays;

/** LeetCode 1710. Maximum Units on a Truck. */
public final class Q1710 {

    private Q1710() {
    }

    /**
     * Returns the most units a truck of the given size can carry.
     *
     * @param boxTypes pairs of a number of boxes and the units each box holds
     * @param truckSize how many boxes the truck holds
     * @return the most units the truck can carry
     */
    public static int maximumUnits(int[][] boxTypes, int truckSize) {
        int[][] byUnits = boxTypes.clone();
        Arrays.sort(byUnits, (one, other) -> Integer.compare(other[1], one[1]));
        int room = truckSize;
        int units = 0;
        for (int[] type : byUnits) {
            if (room == 0) {
                break;
            }
            int taken = Math.min(type[0], room);
            units += taken * type[1];
            room -= taken;
        }
        return units;
    }
}
```

## What it costs

The sort costs the types times the logarithm of the types, and the pass after it is one look per type until the truck is full, so the reading is the sort. One remaining count and one running total are kept.

## On the official examples

- One box of 3, two boxes of 2 and three boxes of 1 with a truck of 4: the reading takes the 3, both 2s and one 1 for 8.
- Five types of 10, 5, 7 and 9 units with counts 5, 2, 4 and 3 and a truck of 10: it takes 5 boxes of 10, 3 of 9 and 2 of 7 for 91.

## Why the denominator is fixed here

The fractional problem sorts by value per unit of weight. Here every box weighs the same, one slot, so the ratio is the units per box and the sort is a plain sort by value. That is not a shortcut around the row's rule; it is the rule with its denominator constant, which is why the same exchange argument applies: swapping a slot from a fuller box to a less full one never lowers the total.

![Diagram: One slot per box](../diagrams/fkn-solution-1710.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Every box takes one slot] --> B[Sort the types by units per box]
  B[Sort the types by units per box] --> C[Load the fullest first]
  C[Load the fullest first] --> D[Stop when the truck is full]
```

</details>

## Where to read next

- [Value-to-Weight Ratio Sorting](../../patterns/value-to-weight-ratio-sorting.md)
- [Maximum Ice Cream Bars](maximum-ice-cream-bars-1833.md)
- [The row that teaches the reading](../notes/04-fractional-knapsack.md)
