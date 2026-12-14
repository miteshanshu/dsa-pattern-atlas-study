[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 2208. Minimum Operations to Halve Array Sum

## The statement

Given an array of positive integers, reduce one number to exactly half of itself in each operation, and return the fewest operations that take at least half of the total sum away.

## Hints

1. An operation on a value of size v removes v divided by two, so the largest value removes the most.
2. Taking the largest every round is therefore the greedy choice, and any other choice removes no more.
3. The largest has to be found again after every round, which is what a heap of the largest gives.

## The solution

```java
import java.util.Collections;
import java.util.PriorityQueue;

/** LeetCode 2208. Minimum Operations to Halve Array Sum. */
public final class Q2208 {

    private Q2208() {
    }

    /**
     * The fewest halvings that take at least half of the total away.
     *
     * <p>Halving the largest value removes the most per operation, so a max heap of the values gives
     * the one to halve, and the halved value goes back for the next round. The total only has to be
     * tracked as what has been removed so far.</p>
     */
    public static int halveArray(int[] nums) {
        PriorityQueue<Double> largest = new PriorityQueue<>(Collections.reverseOrder());
        double total = 0;
        for (int value : nums) {
            largest.add((double) value);
            total += value;
        }
        double removed = 0;
        int operations = 0;
        while (removed < total / 2) {
            double top = largest.poll();
            double half = top / 2;
            removed += half;
            largest.add(half);
            operations++;
        }
        return operations;
    }
}
```

## What it costs

One heap of the values, so each operation costs a heap read and a heap write, and the number of operations is the answer. The total is tracked as a running sum of what has been removed, so no second pass is needed.

## On the official examples

- The values 5, 19, 8 and 1 answer 3, because the 19 and then the halves it leaves are the largest each time.
- The values 3, 8 and 20 answer 3 as well.

## Why the greedy choice is right

An operation on a larger value removes at least as much as the same operation on a smaller one, so an exchange argument moves any optimal sequence to one that always takes the largest without making it longer. The heap is only the structure that makes that choice cheap to repeat.

![Diagram: the largest value halved](../diagrams/in-solution-2208.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Add every value to a heap of the largest] --> B[Take the largest and halve it]
  B --> C[Add the half to what has been removed]
  C --> D[Stop when half the total is gone]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/sift-up.md)
- [The smallest value multiplied](final-array-state-after-k-multiplication-operations-i-3264.md)
- [The row that teaches the push](../notes/03-heap-insertion.md)
