# Solution: Buy Two Chocolates (2706)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 2706](../diagrams/generate-subsets-solution-2706.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Need exactly two chocolates"] --> B
 B["A call looks at one price"] --> C
 C["Too few prices left: stop"] --> D
 D["Include only if the money allows"] --> E
 E["Return the smaller total"]
```

</details>

## Problem and contract

[Problem 2706](https://leetcode.com/problems/buy-two-chocolates/) gives the prices of chocolates and an amount of money. Buy exactly two chocolates so that the money left is not negative and the total price is as small as possible. Return the money left, or the money if no two chocolates can be bought. Official examples: `prices = [1,2,2]` with `money = 3` gives 0, and `prices = [3,2,3]` with `money = 3` gives 3. Official constraints: `2 <= prices.length <= 50`, `1 <= prices[i] <= 100` and `1 <= money <= 100`.

## Approach

A call looks at one price and returns the smallest total of the chocolates still needed, from that price on, with the money still left. It stops with 0 when none are needed, and with a huge number when fewer prices are left than are needed. The exclude result is the call for the next price. The include side is refused when the price is above the money left. Otherwise it needs one chocolate fewer and has less money, and adds the price. The smaller of the two results is returned. The answer is the money minus the smallest total, or the money when the result is the huge number. This is a weak fit: sorting the prices and adding the two smallest does the same work in less time, and the tests use that as the oracle.

## Native code

```java
/** Standalone solution: one call looks at one price and either excludes it or includes it when the money left can pay it, and the call returns the smallest total of exactly the number of chocolates still needed, or a huge number when they cannot be had. A call stops when none are needed or too few prices are left. The leftover is the money minus the smallest total, or the money when two cannot be bought. */
public final class BuyChocolates {
    private static final int NONE = Integer.MAX_VALUE / 2;

    public int buyTwo(int[] prices, int money) {
        int cost = cheapest(prices, 0, 2, money);
        return cost >= NONE ? money : money - cost;
    }

    private int cheapest(int[] prices, int index, int need, int budget) {
        if (need == 0) return 0;
        if (prices.length - index < need) return NONE;
        int skip = cheapest(prices, index + 1, need, budget);
        if (prices[index] > budget) return skip;
        int take = cheapest(prices, index + 1, need - 1, budget - prices[index]) + prices[index];
        return Math.min(skip, take);
    }
}
```

## Complexity

Time: the calls form a tree where each call needs at most 2 more chocolates, so there are at most about `n^2 / 2` leaves, and 2549 calls were counted for 50 prices of 1. Space O(n) for the calls, at most 51 waiting.

## What was tested

The official examples above, `1 1` with 100 money, 2000 random price lists of 2 to 50 prices against sorting, a check that the input is not changed, and 50 prices of 100 with 100 money, in the module tests, plus 10000 random cases from a separate harness (seed 1049) that covers all three problems. The sort is a different method from the recursion.

## Mistakes to avoid

- Returning the total and not the money left.
- Returning a negative number when no pair fits.
- Not stopping a call that needs more chocolates than prices are left.
- Forgetting that the same price may appear twice, which is allowed because they are different chocolates.
