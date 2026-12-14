[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 3264. Final Array State After K Multiplication Operations I

## The statement

Given an array, a number of operations k and a multiplier, replace the smallest value with itself times the multiplier, k times, taking the first of equal values, and return the array.

## Hints

1. The smallest value is wanted again after every operation, so it has to be kept where it can be read quickly.
2. A min heap of the value and its index gives the smallest in constant time and says where to write the result.
3. The index has to travel with the value, because two equal values are told apart by position.

## The solution

```java
import java.util.PriorityQueue;

/** LeetCode 3264. Final Array State After K Multiplication Operations I. */
public final class Q3264 {

    private Q3264() {
    }

    /**
     * The array after multiplying the smallest value by the multiplier, k times.
     *
     * <p>The smallest value is found again after every operation, so a min heap of the value and its
     * index gives it in constant time, and the tie is broken by the index so that the leftmost of
     * two equal values is multiplied first.</p>
     */
    public static int[] getFinalState(int[] nums, int k, int multiplier) {
        PriorityQueue<int[]> smallest = new PriorityQueue<>((x, y) -> x[0] != y[0] ? x[0] - y[0] : x[1] - y[1]);
        for (int i = 0; i < nums.length; i++) {
            smallest.add(new int[] {nums[i], i});
        }
        for (int round = 0; round < k; round++) {
            int[] top = smallest.poll();
            top[0] = top[0] * multiplier;
            nums[top[1]] = top[0];
            smallest.add(top);
        }
        return nums;
    }
}
```

## What it costs

One heap of the values, so each of the k operations costs a heap read and a heap write, and the array is updated in place.

## On the official examples

- The array 2, 1, 3, 5, 6 with five rounds and a multiplier of 2 answers 8, 4, 6, 5, 6.
- The array 1, 2 with three rounds and a multiplier of 4 answers 16, 8.
- Two equal values with one round take the leftmost, which is why the index is in the heap.

## Why the index has to travel

A heap of values alone would say which value to multiply and not which of several equal values to write back. Carrying the index makes the choice exact, and comparing the index second makes the tie go to the leftmost value, which is what the statement asks for.

![Diagram: the smallest value multiplied](../diagrams/in-solution-3264.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Put each value in a heap with its index] --> B[Take the smallest, leftmost first]
  B --> C[Multiply it and write it back]
  C --> D[Repeat k times]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/sift-up.md)
- [The largest value halved](minimum-operations-to-halve-array-sum-2208.md)
- [The row that teaches the push](../notes/03-heap-insertion.md)
