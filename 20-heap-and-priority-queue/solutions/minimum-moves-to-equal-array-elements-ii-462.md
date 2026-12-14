[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 462. Minimum Moves to Equal Array Elements II

## The statement

In one move a value can go up or down by one. Return the fewest moves that make every value of the array equal.

## Hints

1. Whatever the target is, the cost is the sum of the distances from every value to it.
2. That sum is smallest at the median of the values, so the target is the median.
3. The median is a selection rather than a sort: the middle place is known, and a partition finds the value that belongs there.

## The solution

```java
/** LeetCode 462. Minimum Moves to Equal Array Elements II. */
public final class Q462 {

    private Q462() {
    }

    /**
     * The fewest single-step moves that make every value equal.
     *
     * <p>Moving every value to some target costs the sum of the distances to it, and that sum is
     * smallest at the median of the values. The median is a selection rather than a sort, so a
     * partition finds it and one pass then adds the distances.</p>
     */
    public static int minMoves2(int[] nums) {
        int middle = nums.length / 2;
        int median = KthSmallest.byQuickselect(nums, middle + 1).value();
        long moves = 0;
        for (int value : nums) {
            moves += Math.abs((long) value - median);
        }
        return (int) moves;
    }
}
```

## What it costs

One selection for the median and one pass to add the distances, so the work is about twice the count on average and the extra space is nothing beyond the copy the selection makes.

## On the official examples

- 1, 2, 3 has its median at 2, and the moves are one and one, so the answer is 2.
- 1, 10, 2, 9 has its sorted order 1, 2, 9, 10 and its median at the upper middle value 9 in that order, and the distances 8, 7, 0 and 1 add to 16.

## Why the median and not the mean

The mean would be right for squared distances and is wrong here. On 1, 2, 9, 10 the mean is 5.5 and the distances to it add to 4.5, 3.5, 3.5 and 4.5, which is 16 only by coincidence; on 1, 2, 3, 100 the mean is 26.5 and costs 25.5, 24.5, 23.5 and 73.5, while the median 2 or 3 costs 99. The absolute distance is what a move costs, and the median is where that sum stops falling.

![Diagram: the median is the cheapest target](../diagrams/ks-solution-462.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Moving every value to a target costs the distances] --> B[That sum is smallest at the median]
  B --> C[The middle place is known in advance]
  C --> D[A partition finds the value at that place]
  D --> E[One pass adds the distances]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/max-heap-of-size-k.md)
- [The matrix read as a stream](kth-smallest-element-in-a-sorted-matrix-378.md)
- [The row that teaches the selection](../notes/08-kth-smallest-element.md)
