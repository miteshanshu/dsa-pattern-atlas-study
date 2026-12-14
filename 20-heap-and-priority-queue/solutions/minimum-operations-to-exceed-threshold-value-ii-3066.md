[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 3066. Minimum Operations to Exceed Threshold Value II

## The statement

Given an array of positive integers and a threshold k, one operation removes the two smallest values and puts back twice the smaller plus the larger. Return the fewest operations that make every value at least k.

## Hints

1. Every operation needs the two smallest values, so the structure that answers that question fastest is a min heap.
2. The combined value is at least as large as both values it came from, so putting it back cannot break the order the heap depends on.
3. The work is finished exactly when the smallest value reaches k, so the loop condition is a read of the front.

## The solution

```java
/** LeetCode 3066. Minimum Operations to Exceed Threshold Value II. */
public final class Q3066 {

    private Q3066() {
    }

    /**
     * Returns the fewest operations that make every value at least {@code k}, where one operation
     * removes the two smallest values and puts back twice the smaller plus the larger.
     *
     * <p>The reading is the row's: a min heap gives the two smallest in two reads, and putting the
     * combined value back keeps the heap able to answer the same question next round. The work stops
     * as soon as the smallest value reaches {@code k}, because the combined value is never smaller
     * than either value it came from.</p>
     */
    public static int minOperations(int[] nums, int k) {
        PriorityQueue<Long> heap = new PriorityQueue<>();
        for (int value : nums) {
            heap.add((long) value);
        }
        int operations = 0;
        while (heap.size() > 1 && heap.peek() < k) {
            long first = heap.poll();
            long second = heap.poll();
            heap.add(first * 2 + second);
            operations++;
        }
        return operations;
    }
}
```

## What it costs

Each operation makes two reads and one write, so the work is the number of operations times the logarithm of the number of values, and the operations are bounded by the number of values because each one removes one of them.

## On the official examples

- The values 2, 11, 10, 1, 3 with a k of 10 take two operations, and the combined value clears the threshold on the second.
- The values 1, 1, 2, 4, 9 with a k of 20 take four operations, because the smallest values have to be lifted repeatedly before the threshold is reached.

## Why the smallest value is the test

A value that is at least k can never be one of the two smallest while something below k exists, and the combined value is never smaller than either input. So the moment the front of the heap reaches k, every value does, and the loop can stop without looking at the rest of the heap.

![Diagram: the two smallest combined each operation](../diagrams/rm-solution-3066.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Min heap of the values] --> B[Take the two smallest]
  B[Take the two smallest] --> C[Push back twice the smaller plus the larger]
  C[Push back twice the smaller plus the larger] --> D[Stop when the front reaches k]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/min-heap-greedy-merge.md)
- [Maximum Product After K Increments](maximum-product-after-k-increments-2233.md)
- [The row that teaches the reading](../notes/17-minimum-cost-to-connect-ropes.md)
