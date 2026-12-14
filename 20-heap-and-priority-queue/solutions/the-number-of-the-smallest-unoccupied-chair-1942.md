[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 1942. The Number of the Smallest Unoccupied Chair

## The statement

Every friend takes the smallest free chair on arrival, and chairs are freed at the moment their friend leaves. Return the chair number of the target friend.

## Hints

1. Friends have to be met in order of arrival, so the times are sorted by arrival first.
2. A heap keyed by leaving time frees the chairs of everyone who has left by the current arrival.
3. A second heap of free chair numbers gives the smallest one in a single read.

## The solution

```java
/** LeetCode 1942. The Number of the Smallest Unoccupied Chair. */
public final class Q1942 {

    private Q1942() {
    }

    /**
     * Returns the chair the target friend sits on when every friend takes the smallest free chair and
     * chairs are freed at the moment their friend leaves.
     *
     * <p>The reading is the row's two frontiers: friends are met in order of arrival, a min heap keyed
     * by leaving time frees the chairs whose friend has left before the next arrival, and a second min
     * heap of free chair numbers gives the smallest one in a single read.</p>
     */
    public static int smallestChair(int[][] times, int targetFriend) {
        int[][] order = new int[times.length][3];
        for (int i = 0; i < times.length; i++) {
            order[i][0] = times[i][0];
            order[i][1] = times[i][1];
            order[i][2] = i;
        }
        Arrays.sort(order, (one, other) -> Integer.compare(one[0], other[0]));
        PriorityQueue<int[]> leaving = new PriorityQueue<>((one, other) -> {
            if (one[0] != other[0]) {
                return Integer.compare(one[0], other[0]);
            }
            return Integer.compare(one[1], other[1]);
        });
        PriorityQueue<Integer> free = new PriorityQueue<>();
        int nextChair = 0;
        for (int[] friend : order) {
            while (!leaving.isEmpty() && leaving.peek()[0] <= friend[0]) {
                free.add(leaving.poll()[1]);
            }
            int chair;
            if (!free.isEmpty()) {
                chair = free.poll();
            } else {
                chair = nextChair;
                nextChair++;
            }
            if (friend[2] == targetFriend) {
                return chair;
            }
            leaving.add(new int[] {friend[1], chair});
        }
        return -1;
    }
}
```

## What it costs

Each friend enters the leaving heap once and leaves it at most once, and each chair enters the free heap at most once, so the work is the friends times the logarithm of the friends.

## On the official examples

- The times 1 to 4, 2 to 3 and 4 to 6 give friend one chair 1, because friend two takes chair 0 and leaves before friend one is seated.
- The times 3 to 10, 1 to 5 and 2 to 6 give friend zero chair 2, because the two earlier friends hold chairs 0 and 1.

## Why leaving frees the chair in time

The problem says a chair is free at the moment its friend leaves, so the freeing step runs before the seating step for each arrival, with the test being a leaving time at or before the arrival time.

![Diagram: free the chairs, then seat the friend](../diagrams/srg-solution-1942.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the friends by arrival] --> B[Free the chairs of those who left]
  B[Free the chairs of those who left] --> C[Take the smallest free chair]
  C[Take the smallest free chair] --> D[Record the leaving time]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/min-heap-running-maximum.md)
- [Total Cost to Hire K Workers](total-cost-to-hire-k-workers-2462.md)
- [The row that teaches the reading](../notes/19-smallest-range-covering-k-lists.md)
