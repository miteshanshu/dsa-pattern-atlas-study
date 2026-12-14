[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 2233. Maximum Product After K Increments

## The statement

Given an array of non-negative integers and a budget of k single increments, return the largest product the values can reach, modulo one billion and seven.

## Hints

1. An increment adds the same one whichever value takes it, so it is worth most on the smallest value.
2. A min heap gives that smallest value in one read, and putting it back keeps the question the same next round.
3. Raising the smallest value up to the next one is the same as that many single increments, so the budget can be spent level by level instead of one step at a time.

## The solution

```java
/** LeetCode 2233. Maximum Product After K Increments. */
public final class Q2233 {

    private static final int MOD = 1_000_000_007;

    private Q2233() {
    }

    /**
     * Returns the largest product the values can reach after at most {@code k} single increments,
     * modulo one billion and seven.
     *
     * <p>The reading is the row's smallest first: an increment adds the same one to whichever value
     * is chosen, so it is worth most on the smallest value, and a min heap gives that value in one
     * read. The increments stop early when every value has caught up with the largest one, because
     * from there the remaining increments are spread evenly and the product is the same whichever
     * values take them.</p>
     */
    public static int maximumProduct(int[] nums, int k) {
        PriorityQueue<Long> heap = new PriorityQueue<>();
        for (int value : nums) {
            heap.add((long) value);
        }
        if (heap.size() == 1) {
            return (int) ((heap.poll() + k) % MOD);
        }
        while (k > 0) {
            long smallest = heap.poll();
            long next = heap.peek();
            long room = next - smallest + 1;
            if (room > k) {
                heap.add(smallest + k);
                k = 0;
            } else {
                heap.add(smallest + room);
                k -= (int) room;
            }
        }
        long product = 1;
        while (!heap.isEmpty()) {
            product = product * (heap.poll() % MOD) % MOD;
        }
        return (int) product;
    }
}
```

## What it costs

Levelling spends the budget in as many rounds as there are distinct values, and each round costs a heap read and a heap write, so the work is the number of values times the logarithm of the number of values, whatever the size of the budget.

## On the official examples

- The values 0 and 4 with five increments reach 5 and 4, whose product is 20.
- The values 6, 3, 3, 2 with two increments reach 6, 3, 4, 3, whose product is 216.
- A single value of 1 with seven increments reaches 8.

## Why levelling is the same as stepping

While the smallest value is below the next one, every increment that makes the product larger goes to that smallest value, because raising any other value costs more for less. So the smallest value can be raised straight to one above the next value in a single step, and the budget is reduced by exactly that many increments.

![Diagram: raise the smallest, level by level](../diagrams/rm-solution-2233.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Min heap of the values] --> B[Take the smallest]
  B[Take the smallest] --> C[Raise it to one above the next]
  C[Raise it to one above the next] --> D[Spend the budget in levels]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/min-heap-greedy-merge.md)
- [Minimum Operations to Exceed Threshold Value II](minimum-operations-to-exceed-threshold-value-ii-3066.md)
- [The row that teaches the reading](../notes/17-minimum-cost-to-connect-ropes.md)
