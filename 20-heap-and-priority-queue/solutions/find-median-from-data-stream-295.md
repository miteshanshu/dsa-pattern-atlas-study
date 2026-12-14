[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 295. Find Median from Data Stream

## The statement

Design a structure that takes one value at a time and answers, at any moment, the median of everything it has taken so far.

## Hints

1. The median only needs the two values beside the middle, so the rest of the order can be forgotten.
2. Split the values into the smaller half and the larger half, and keep each half in a heap whose front is the value nearest the middle.
3. The smaller half needs a max heap and the larger half a min heap, and the two counts must differ by at most one.

## The solution

```java
import java.util.Comparator;
import java.util.PriorityQueue;

/** LeetCode 295. Find Median from Data Stream. */
public final class Q295 {

    private final PriorityQueue<Integer> lower = new PriorityQueue<>(Comparator.reverseOrder());
    private final PriorityQueue<Integer> upper = new PriorityQueue<>();

    /**
     * Adds a value, keeping the smaller half in a max heap and the larger half in a min heap.
     *
     * <p>The value goes into the max heap and is then pushed across if it is larger than the front of
     * the min heap, and the two counts are balanced so that the max heap holds the same number of
     * values or one more. That leaves the two fronts as the values either side of the middle.</p>
     */
    public void addNum(int num) {
        lower.add(num);
        if (!upper.isEmpty() && lower.peek() > upper.peek()) {
            upper.add(lower.poll());
        }
        if (lower.size() > upper.size() + 1) {
            upper.add(lower.poll());
        } else if (upper.size() > lower.size()) {
            lower.add(upper.poll());
        }
    }

    /** The median of everything added so far, in constant time. */
    public double findMedian() {
        if (lower.size() > upper.size()) {
            return lower.peek();
        }
        return (lower.peek() + upper.peek()) / 2.0;
    }
}
```

## What it costs

An add is a constant number of heap steps, each the logarithm of the count, and the median is a read of one or two fronts. The space is every value added, split between the two heaps.

## On the official examples

- Adding 1, 2, 3, 4 and 5 and asking after each gives 1, 1.5, 2, 2.5 and 3, because the odd counts answer from the max heap's front and the even ones take the mean of both fronts.
- The pair 2 and 3 answers 2.5, with 2 at the front of the max heap and 3 at the front of the min heap.

## Why the max heap holds the smaller half

The value nearest the middle of the smaller half is its largest, and a heap gives its largest at the front only when it is a max heap. The mirror argument gives the min heap for the larger half, so the two fronts are the two values beside the middle and nothing else has to be read.

![Diagram: add, cross over, balance, read](../diagrams/ms-solution-295.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[addNum pushes into the max heap] --> B[Cross over if it beats the other front]
  B --> C[Balance the two counts]
  C --> D[findMedian reads the front, or both fronts]
  D --> E[No sorting is ever done again]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/two-heaps-facing.md)
- [Process Tasks Using Servers](process-tasks-using-servers-1882.md)
- [The row that teaches the reading](../notes/13-find-median-from-data-stream.md)
