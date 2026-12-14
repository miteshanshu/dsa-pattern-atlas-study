[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 2462. Total Cost to Hire K Workers

## The statement

Each session hires one worker, chosen as the cheapest of the first candidates or the last candidates workers still available, with a tie going to the smaller index. Return the total cost of hiring k workers.

## Hints

1. Only the two ends of the remaining workers can be hired, so two heaps, one per end, hold every candidate.
2. Each heap is keyed by cost and then by index, which makes the tie rule fall out of the comparison.
3. After a hire, that side refills from the workers still between the two ends.

## The solution

```java
/** LeetCode 2462. Total Cost to Hire K Workers. */
public final class Q2462 {

    private Q2462() {
    }

    /**
     * Returns the total cost of hiring k workers when each session may take only the cheapest of the
     * first or last candidates workers still available.
     *
     * <p>The reading is the row's frontier: two min heaps hold the candidates at the two ends, each
     * keyed by cost and then by index so the tie goes to the smaller index, and a session takes the
     * cheaper of the two fronts and refills that side from the workers between the ends.</p>
     */
    public static long totalCost(int[] costs, int k, int candidates) {
        PriorityQueue<int[]> front = new PriorityQueue<>((one, other) -> {
            if (one[0] != other[0]) {
                return Integer.compare(one[0], other[0]);
            }
            return Integer.compare(one[1], other[1]);
        });
        PriorityQueue<int[]> back = new PriorityQueue<>((one, other) -> {
            if (one[0] != other[0]) {
                return Integer.compare(one[0], other[0]);
            }
            return Integer.compare(one[1], other[1]);
        });
        int left = 0;
        int right = costs.length - 1;
        while (left <= right && front.size() < candidates) {
            front.add(new int[] {costs[left], left});
            left++;
        }
        while (right >= left && back.size() < candidates) {
            back.add(new int[] {costs[right], right});
            right--;
        }
        long total = 0;
        for (int hired = 0; hired < k; hired++) {
            boolean takeFront = back.isEmpty()
                    || (!front.isEmpty() && front.peek()[0] < back.peek()[0])
                    || (!front.isEmpty() && front.peek()[0] == back.peek()[0] && front.peek()[1] < back.peek()[1]);
            if (takeFront) {
                total += front.poll()[0];
                if (left <= right) {
                    front.add(new int[] {costs[left], left});
                    left++;
                }
            } else {
                total += back.poll()[0];
                if (right >= left) {
                    back.add(new int[] {costs[right], right});
                    right--;
                }
            }
        }
        return total;
    }
}
```

## What it costs

Each worker enters a heap at most once and leaves it at most once, so the work is the workers times the logarithm of the candidates, and the two heaps hold at most twice the candidates between them.

## On the official examples

- The costs 17, 12, 10, 2, 7, 2, 11, 20, 8 with k of three and four candidates cost 11 in total.
- The costs 1, 2, 4, 1 with k of three and three candidates cost 4.

## Why the tie goes to the index

The rule says the smaller index wins when two candidates cost the same, and that is exactly what the second key in each heap does: the cheaper front is taken, and among equal costs the smaller index is the front.

![Diagram: two heaps, one at each end](../diagrams/srg-solution-2462.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Two heaps hold the two ends] --> B[Compare the two fronts]
  B[Compare the two fronts] --> C[Take the cheaper, tie to the index]
  C[Take the cheaper, tie to the index] --> D[Refill that side]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/min-heap-running-maximum.md)
- [The Number of the Smallest Unoccupied Chair](the-number-of-the-smallest-unoccupied-chair-1942.md)
- [The row that teaches the reading](../notes/19-smallest-range-covering-k-lists.md)
