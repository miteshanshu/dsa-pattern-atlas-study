[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 2336. Smallest Number in Infinite Set

## The statement

A set holds every positive integer. Implement a class with two calls: one removes and returns the smallest value the set holds, and one puts a value back if the set does not already hold it.

## Hints

1. The set is infinite, so nothing can be stored for the values that were never taken: a counter says which value comes next.
2. A value can only come back if it is below the counter, and it must not come back twice, so a flag per value keeps the two copies apart.
3. The values that came back are read smallest first, which is exactly what a min heap gives.

## The solution

```java
import java.util.PriorityQueue;

/** LeetCode 2336. Smallest Number in Infinite Set. */
public final class Q2336 {

    private final PriorityQueue<Integer> returned = new PriorityQueue<>();
    private final boolean[] waiting = new boolean[1001];
    private int next = 1;

    /** Pops the smallest value the set still holds. */
    public int popSmallest() {
        if (!returned.isEmpty()) {
            int value = returned.poll();
            waiting[value] = false;
            return value;
        }
        return next++;
    }

    /** Puts a value back, if the set does not already hold it. */
    public void addBack(int num) {
        if (num < next && !waiting[num]) {
            waiting[num] = true;
            returned.add(num);
        }
    }
}
```

## What it costs

One heap read or one heap write per call, which is the logarithm of the number of values that have come back, and one constant-time step for the counter. The flags are one array, bounded by the largest value the statement allows.

## On the official examples

- Two calls take 1 and 2, putting 1 back and taking again answers 1, and taking twice more answers 2 and 3.
- A value that is put back while the set still holds it changes nothing, because the flag is already set.

## Why the counter and the heap cannot disagree

Every value below the counter has either been taken or is waiting in the heap, and the flag array says which. So the smallest waiting value is the top of the heap whenever the heap is not empty, and the counter when it is: those are the only two places a value can be.

![Diagram: the counter and the heap](../diagrams/hp-solution-2336.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Ask for the smallest value] --> B[The heap of returned values holds the smallest]
  B --> C[Take its top and clear its flag]
  C --> D[An empty heap answers the counter and advances it]
  D --> E[A value comes back only below the counter]
```

</details>

## Where to read next

- [The guide behind the rule](../../patterns/heap-invariant-and-heapify.md)
- [The piles that lose half](remove-stones-to-minimize-the-total-1962.md)
- [The row that states the rule](../notes/01-min-heap.md)
