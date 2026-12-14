# Solution: Count All Valid Pickup and Delivery Options (1359)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1359](../diagrams/factorial-solution-1359.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Base case: one order gives 1"] --> B
 B["Take n minus 1 orders, valid"] --> C
 C["Place the new pair in 2n places"] --> D
 D["Factor is n times 2n minus 1"]
```

</details>

## Problem and contract

[Problem 1359](https://leetcode.com/problems/count-all-valid-pickup-and-delivery-options/) gives `n` orders, each with a pickup and a delivery, and asks for the number of sequences in which the delivery of every order comes after its pickup, modulo `10^9 + 7`. Official examples: `n = 1` gives `1`, `n = 2` gives `6`, and `n = 3` gives `90`. Official constraint: `1 <= n <= 500`.

## Approach

Take a valid sequence of `n - 1` orders and add order `n`. Choose two of the `2n` places for its pickup and delivery, with the earlier place for the pickup. The old sequence fills the other places in its old order. There are `n * (2n - 1)` choices, and every valid sequence of `n` orders comes from exactly one smaller sequence by removing order `n`. So the answer is `n * (2n - 1)` times the answer for `n - 1`, with 1 at `n == 1`. The factor reaches `500 * 999`, which fits in a `long`, and the result is reduced after each product. The chain is `n` calls, at most 500.

## Native code

```java
/** Standalone solution: the answer for n orders is the answer for n - 1 orders times n * (2n - 1), the number of ways to place the new pickup and its later delivery, modulo 10^9 + 7. */
public final class PickupDelivery {
    private static final int MOD = 1_000_000_007;

    public int countOrders(int n) {
        if (n == 1) return 1;
        long ways = (long) n * (2 * n - 1) % MOD;
        return (int) (ways * countOrders(n - 1) % MOD);
    }
}
```

## Complexity

O(n) time and O(n) stack depth, at most 500 calls.

## What was tested

The official examples above, every `n` from 1 to 4 against a search over every sequence of events, and every `n` from 1 to 500 against an exact big integer product, in the module tests, plus 30000 random cases from a separate harness (seed 1040).

## Mistakes to avoid

- Using `n * n` or `2n` as the factor: the pair is two places out of `2n`, and the two choices are ordered by position.
- Counting both orders of the pair: only the earlier place can hold the pickup.
- Reducing too late: the answer grows past any integer type after a few orders.
- Starting the base case at 0: the problem starts at 1 order, which is 1 sequence.
