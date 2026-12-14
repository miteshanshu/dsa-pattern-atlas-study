[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 1217. Minimum Cost to Move Chips to The Same Position

## The statement

Each chip sits at a position. Moving a chip by two costs nothing and moving it by one costs one. Return the least cost to gather every chip on one position.

## Hints

1. A free move changes a chip's position by two, so it never changes the parity of the position.
2. Chips that share a parity gather among themselves for nothing.
3. Bringing the other parity over costs one per chip, so the answer is the smaller of the two counts.

## The solution

```java
package atlas.greedy;

/**
 * Moves every chip to one position at the least cost, where a move of two costs nothing and a move of one
 * costs one.
 *
 * <p>Moving a chip by two is free, so a chip only ever pays for the parity of the distance it travels: chips
 * on one parity gather for nothing among themselves, and gathering both parities on one position costs the
 * count of the smaller parity. The reading is therefore two counts and a minimum.</p>
 */
public final class Q1217 {

    private Q1217() {
    }

    /** The least cost to gather every chip on one position. */
    public static int minCostToMoveChips(int[] position) {
        int odd = 0;
        int even = 0;
        for (int at : position) {
            if (at % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }
        return Math.min(odd, even);
    }

    /** The least cost by trying every position as the meeting point, for small rows only. */
    public static int brute(int[] position) {
        int best = Integer.MAX_VALUE;
        for (int target : position) {
            int cost = 0;
            for (int at : position) {
                if ((at - target) % 2 != 0) {
                    cost++;
                }
            }
            if (cost < best) {
                best = cost;
            }
        }
        return best;
    }
}
```

## What it costs

One pass over the positions and two counters, so the chips once and no extra space.

## On the official examples

- Positions 1, 2 and 3 have one chip on each parity, so one move costs one.
- Positions 2, 2, 2, 3 and 3 have two on the odd parity and three on the even, so two moves cost two.
- Positions 1 and 1000000000 are one apart in parity, so one move costs one.

## Why the count is the answer

A free move preserves parity, so no free move can ever bring two chips of different parity together; the only way to unite them is a paid move, and each paid move fixes one chip. So the cost is at least the size of the smaller parity, and moving exactly those chips achieves it.

![Diagram: count the parities](../diagrams/mnc-solution-1217.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Free moves change a position by two"] --> B["Parity never changes for free"]
 B --> C["Count the chips on each parity"]
 C --> D["The smaller count is the cost"]
```

</details>

## Where to read next

- [Greedy on suitable denomination systems](../../patterns/greedy-denomination-systems.md)
- [Minimum Number of Coins for Fruits](minimum-number-of-coins-for-fruits-2944.md)
- [The row that teaches the reading](../notes/12-minimum-coins.md)
