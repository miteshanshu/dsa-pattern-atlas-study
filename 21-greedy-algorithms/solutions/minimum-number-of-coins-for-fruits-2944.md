[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 2944. Minimum Number of Coins for Fruits

## The statement

Buying the fruit at index i costs its price and gives the next i fruits free. Return the least coins needed to have every fruit.

## Hints

1. Buying the fruit at index j covers every fruit after it up to index 2j + 1.
2. Keep the least cost to have every fruit up to each index.
3. Each index either buys itself on top of the row before it, or is covered by an earlier purchase that reaches it.

## The solution

```java
package atlas.greedy;

import java.util.Arrays;

/**
 * Buys every fruit at the least cost, where buying a fruit also gives the next ones free.
 *
 * <p>Buying the fruit at index j costs its price and covers every fruit after it up to index 2j + 1. The
 * table records the least cost to have every fruit up to each index, and each index either buys itself on top
 * of the row before it or is covered by an earlier purchase, so the row keeps the smallest total over the
 * purchases that reach it.</p>
 */
public final class Q2944 {

    private Q2944() {
    }

    /** The least coins needed to have every fruit. */
    public static int minimumCoins(int[] prices) {
        int size = prices.length;
        int[] best = new int[size];
        Arrays.fill(best, Integer.MAX_VALUE);
        for (int at = 0; at < size; at++) {
            int before = at == 0 ? 0 : best[at - 1];
            if (before != Integer.MAX_VALUE) {
                best[at] = Math.min(best[at], before + prices[at]);
            }
            for (int from = 0; from < at; from++) {
                if (2 * from + 1 >= at && best[from] != Integer.MAX_VALUE) {
                    int covered = from == 0 ? 0 : best[from - 1];
                    best[at] = Math.min(best[at], covered + prices[from]);
                }
            }
        }
        return best[size - 1];
    }

    /** The least coins by trying every set of fruits to buy, for small rows only. */
    public static int brute(int[] prices) {
        int best = Integer.MAX_VALUE;
        for (int mask = 1; mask < (1 << prices.length); mask++) {
            boolean covered = true;
            int cost = 0;
            for (int at = 0; at < prices.length && covered; at++) {
                if ((mask & (1 << at)) != 0) {
                    cost += prices[at];
                    continue;
                }
                boolean free = false;
                for (int from = 0; from < at; from++) {
                    if ((mask & (1 << from)) != 0 && at <= 2 * from + 1) {
                        free = true;
                        break;
                    }
                }
                covered = free;
            }
            if (covered && cost < best) {
                best = cost;
            }
        }
        return best;
    }
}
```

## What it costs

One pass over the fruits with an inner pass over the earlier purchases, so the fruits squared in the worst case and one array of costs.

## On the official examples

- Prices 3, 1 and 2 cost four: buying the first fruit costs three and frees nothing, and buying the second costs one and frees the third, which is cheaper than paying two for the third.
- Prices 1, 10, 1 and 1 cost two: buying the first costs one, and buying the third costs one and frees the fourth, so the ten is never paid.
- A case the row adds, prices 1, 10, 1, 1 and 1, also costs two: buying the third frees the fourth and fifth.

## Why the table and not a rule

There is no coin rule here to be greedy about, because what a purchase buys depends on its index rather than on its price. The table carries the reach, so the reading is a cost per index and the free reach is a fact about the row rather than a choice inside it.

![Diagram: keep a cost per index](../diagrams/mnc-solution-2944.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Buying index j covers up to 2j + 1"] --> B["Keep the least cost up to each index"]
 B --> C["An index buys itself or is covered"]
 C --> D["The last index carries the answer"]
```

</details>

## Where to read next

- [The table when greedy fails](../../patterns/dp-when-greedy-fails.md)
- [Minimum Cost to Move Chips](minimum-cost-to-move-chips-to-the-same-position-1217.md)
- [The practice route](../problem-sets/mnc-practice.md)
