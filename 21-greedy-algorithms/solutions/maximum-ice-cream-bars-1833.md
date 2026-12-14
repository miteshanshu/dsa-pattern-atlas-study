[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 1833. Maximum Ice Cream Bars

## The statement

Every bar has a price and the boy has a fixed number of coins, and he may buy the bars in any order. The question is the most bars he can buy, and the statement asks for the answer to be found by counting sort rather than by comparison sorting.

## Hints

1. Every bar is worth the same, one bar, so the only thing that differs is what it costs.
2. Buying the cheapest bars first leaves the most coins for the rest, which is the ratio order with the value fixed at one.
3. The prices are bounded, so counting them into an array and walking it from the cheapest up is the sort the statement asks for.

## The solution

```java
package atlas.greedy;

/** LeetCode 1833. Maximum Ice Cream Bars. */
public final class Q1833 {

    private Q1833() {
    }

    /**
     * Returns the most bars that can be bought with the coins, counted by price.
     *
     * @param costs the price of every bar
     * @param coins how much money there is
     * @return the number of bars bought
     */
    public static int maxIceCream(int[] costs, int coins) {
        int highest = 0;
        for (int cost : costs) {
            highest = Math.max(highest, cost);
        }
        int[] count = new int[highest + 1];
        for (int cost : costs) {
            count[cost]++;
        }
        long left = coins;
        int bought = 0;
        for (int cost = 1; cost <= highest; cost++) {
            if (count[cost] == 0) {
                continue;
            }
            int canBuy = (int) Math.min(count[cost], left / cost);
            bought += canBuy;
            left -= (long) canBuy * cost;
        }
        return bought;
    }
}
```

## What it costs

Counting the prices costs one pass over the bars and one pass over the price range, so the reading is the bars plus the highest price, which is the counting sort the statement asks for. Two passes and one counter array are the whole cost, and the coins are held in a wider type because a bar's price times a count can pass the integer range.

## On the official examples

- Prices 1, 3, 2, 4 and 1 with seven coins: the cheapest four cost 1, 1, 2 and 3, which is 7, so the answer is 4.
- Prices 10, 6, 8, 7, 7 and 8 with five coins: the cheapest bar costs 6, so the answer is 0.
- Prices 1, 6, 3, 1, 2 and 5 with twenty coins: every bar together costs 18, so the answer is 6.

## Why the numerator is fixed here

The fractional problem sorts by value per unit of weight. Here every bar is worth one bar, so the ratio is one over the price and the order is cheapest first. The counting sort does not change the argument; it changes the cost of putting the prices in order, from the bars times the logarithm of the bars to the bars plus the price range, which is why the statement asks for it.

![Diagram: One bar for one bar](../diagrams/fkn-solution-1833.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Every bar is worth one bar] --> B[Count the prices by cost]
  B[Count the prices by cost] --> C[Buy the cheapest first]
  C[Buy the cheapest first] --> D[Stop when the coins run out]
```

</details>

## Where to read next

- [Value-to-Weight Ratio Sorting](../../patterns/value-to-weight-ratio-sorting.md)
- [Maximum Units on a Truck](maximum-units-on-a-truck-1710.md)
- [The row that teaches the reading](../notes/04-fractional-knapsack.md)
