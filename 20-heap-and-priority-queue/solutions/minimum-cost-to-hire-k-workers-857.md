[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 857. Minimum Cost to Hire K Workers

## The statement

Given each worker's quality and their minimum wage, hire exactly k workers so that every worker is paid at least their wage and every worker is paid the same rate per unit of quality. Return the least total cost.

## Hints

1. In any group the rate is set by the worker who asks for the most per unit of quality, because everyone else must be paid at least as much.
2. Sorting the workers by wage per unit of quality makes the worker being considered the one who sets the rate for the group.
3. Under a fixed rate the cost is the total quality times that rate, so the k qualities should be as small as possible, which is a max heap of k values that drops its largest.

## The solution

```java
import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

/** LeetCode 857. Minimum Cost to Hire K Workers. */
public final class Q857 {

    private Q857() {
    }

    /**
     * The least money that hires exactly k workers, where every worker is paid their own wage or the
     * same rate per unit of quality as the best paid one in the group.
     *
     * <p>Sorting by wage per unit of quality means the worker being considered sets the rate for the
     * group. A heap of the k largest qualities of the workers seen so far keeps the total quality as
     * small as it can be, and the largest quality leaves whenever a cheaper one arrives.</p>
     */
    public static double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        int n = quality.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (x, y) -> Double.compare((double) wage[x] / quality[x], (double) wage[y] / quality[y]));
        PriorityQueue<Integer> chosen = new PriorityQueue<>(Collections.reverseOrder());
        double best = Double.MAX_VALUE;
        long totalQuality = 0;
        for (int i = 0; i < n; i++) {
            int at = order[i];
            chosen.add(quality[at]);
            totalQuality += quality[at];
            if (chosen.size() > k) {
                totalQuality -= chosen.poll();
            }
            if (chosen.size() == k) {
                double rate = (double) wage[at] / quality[at];
                best = Math.min(best, totalQuality * rate);
            }
        }
        return best;
    }
}
```

## What it costs

One sort of the workers and one heap of at most k qualities, so the work is the sort plus one heap step per worker, each logarithmic in k.

## On the official examples

- The qualities 10, 20, 5 with the wages 70, 50, 30 and k of two answer 105.
- The qualities 3, 1, 10, 10, 1 with the wages 4, 8, 2, 2, 7 and k of three answer about 30.67.
- Two workers with k of one answer the cheaper wage, 50.

## Why the heap drops the largest

Under a fixed rate the cost grows with the total quality, so the k workers kept are the k smallest qualities. A max heap of exactly k qualities holds the largest of them at the front, so that is the one to drop when a smaller quality arrives.

![Diagram: the k smallest qualities](../diagrams/dl-solution-857.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the workers by wage per unit of quality] --> B[Add each quality to a heap of k]
  B --> C[Drop the largest quality when the heap is too big]
  C --> D[When k are held, pay the total quality at this rate]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/sift-down.md)
- [The subsequence and its smallest](maximum-subsequence-score-2542.md)
- [The row that teaches the removal](../notes/04-heap-deletion.md)
