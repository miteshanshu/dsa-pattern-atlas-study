[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 1475. Final Prices With a Special Discount in a Shop

## The statement

For each price, subtract the first later price that is not above it, and return the resulting prices.

## Hints

1. Each position waits for the nearest later value not above it, which is the predecessor relation read along the sequence.
2. Keep the positions whose discount is still unknown, and resolve them when a value small enough arrives.
3. A position with no later value at or below it keeps its own price.

## The solution

```java
public final class Q1475 {

    private Q1475() {
    }

    /**
     * Every price less the first later price that is not above it.
     *
     * <p>For each position the discount is the nearest value to its right that is not larger, which
     * is the same relation a predecessor answers, asked along a sequence instead of a tree. A stack
     * of positions whose discount is still unknown finds it in one pass.</p>
     */
    public static int[] finalPrices(int[] prices) {
        int[] answer = prices.clone();
        ArrayDeque<Integer> pending = new ArrayDeque<>();
        for (int i = 0; i < prices.length; i++) {
            while (!pending.isEmpty() && prices[pending.peek()] >= prices[i]) {
                int position = pending.pop();
                answer[position] = prices[position] - prices[i];
            }
            pending.push(i);
        }
        return answer;
    }
}
```

## What it costs

Every position is pushed once and popped at most once, so the time is linear and the stack holds at most the length of the array.

## On the official examples

- The prices eight, four, six, two and three become four, two, four, two and three.
- The prices one, two, three, four and five stay as they are, because no later price is at or below any of them.
- The prices ten, one, one and six become nine, zero, one and six, because a price equal to an earlier one is its discount.

## What to watch

- Looking only at the next position instead of the nearest later value not above, which misses the answer after a larger price.
- Comparing with a strict inequality, which loses the case where the later price equals the current one.
- Subtracting the first smaller value instead of the first not greater one.

![Diagram: the stack of pending prices](../diagrams/pd-solution-1475.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Keep the positions still waiting] --> B[A value not above one of them resolves it]
  B --> C[Subtract that value]
  C --> D[The rest keep their own price]
```

</details>

## Where to read next

[414](third-maximum-number-414.md) takes the predecessor twice instead of once.
