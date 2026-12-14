[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 1383. Maximum Performance of a Team

## The statement

Each engineer has a speed and an efficiency, and a team of at most k engineers performs the sum of its speeds times the smallest efficiency among its members. Return the largest performance, modulo one billion and seven.

## Hints

1. A team's performance is decided by its least efficient member, so if the engineers are sorted by efficiency from the largest down, the engineer being considered is always that member.
2. For a fixed least efficient member, the best team is the k largest speeds among the engineers seen so far, so a min heap of size k keeps exactly those.
3. Each step adds a speed, drops the smallest when the heap is over k, multiplies the running sum by the current efficiency and keeps the largest product.

## The solution

```java
package atlas.athp;

import java.util.Arrays;
import java.util.PriorityQueue;

/** LeetCode 1383. Maximum Performance of a Team. */
public final class Q1383 {

    private static final int MOD = 1_000_000_007;

    private Q1383() {
    }

    /**
     * Returns the largest performance of a team of at most k engineers, where performance is the sum
     * of the team's speeds times the smallest efficiency in the team.
     *
     * <p>The reading is the row's: the engineers are sorted by efficiency from the largest down, so
     * the engineer being considered is always the least efficient one in the team, and a min heap of
     * speeds keeps the k largest speeds seen so far, which is what the sum should be for that
     * efficiency.</p>
     */
    public static int maxPerformance(int n, int[] speed, int[] efficiency, int k) {
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (one, other) -> Integer.compare(efficiency[other], efficiency[one]));
        PriorityQueue<Integer> chosen = new PriorityQueue<>();
        long sum = 0;
        long best = 0;
        for (int index : order) {
            chosen.add(speed[index]);
            sum += speed[index];
            if (chosen.size() > k) {
                sum -= chosen.poll();
            }
            best = Math.max(best, sum * efficiency[index]);
        }
        return (int) (best % MOD);
    }
}
```

## What it costs

The sort costs the engineers times the logarithm of the engineers, and every speed is pushed once and popped at most once, which costs the logarithm of k for each. The sum is kept in a long, because the product of a sum of speeds and an efficiency passes the range of an int before the modulus is taken.

## On the official examples

- The speeds 2, 10, 3, 1, 5, 8 with the efficiencies 5, 4, 3, 9, 7, 2 and a k of two give 60.
- The same engineers with a k of three give 68, and with a k of four give 72.

## Why the heap holds speeds

The efficiency of a team is its smallest, and the sorted order makes the engineer under consideration the smallest of every team that ends at that engineer. So the only freedom left is which speeds to take, and the sum is as large as possible when the k largest are taken, which is what a min heap of size k keeps.

![Diagram: sorted by efficiency, a heap of speeds](../diagrams/ipo-solution-1383.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort by efficiency, largest first] --> B[Add the speed to a min heap]
  B[Add the speed to a min heap] --> C[Drop the smallest beyond k]
  C[Drop the smallest beyond k] --> D[Multiply the sum by the efficiency]
  D[Multiply the sum by the efficiency] --> E[Keep the largest product]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/sorting-max-heap.md)
- [Meeting Rooms III](meeting-rooms-iii-2402.md)
- [The row that teaches the reading](../notes/20-ipo-project-selection.md)
