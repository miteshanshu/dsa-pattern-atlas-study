[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 1882. Process Tasks Using Servers

## The statement

Servers have weights and tasks have lengths, and the tasks must be taken in the order they arrive. Each task goes to the free server with the smallest weight, with the smallest index breaking a tie, and a server is free again when its task ends.

## Hints

1. The next task needs the best free server, so the free servers belong in a heap ordered by weight and then by index.
2. A busy server is not free until its task ends, so the busy servers belong in a second heap ordered by the time they free up.
3. Before each task, move every server whose time has come back to the free heap, and if none is free yet, jump the clock forward to the earliest one.

## The solution

```java
import java.util.PriorityQueue;

/** LeetCode 1882. Process Tasks Using Servers. */
public final class Q1882 {

    private Q1882() {
    }

    /**
     * The server each task is given to, where the free server with the smallest weight wins and the
     * smallest index breaks a tie.
     *
     * <p>Two heaps hold the servers: a min heap of the free ones ordered by weight and index, and a
     * min heap of the busy ones ordered by the time they free up. A task takes the best free server,
     * which then becomes busy until the task finishes, and every server whose time has come moves
     * back to the free heap before the next task is placed.</p>
     */
    public static int[] assignTasks(int[] servers, int[] tasks) {
        PriorityQueue<int[]> free = new PriorityQueue<>((one, other) -> {
            if (one[0] != other[0]) {
                return Integer.compare(one[0], other[0]);
            }
            return Integer.compare(one[1], other[1]);
        });
        PriorityQueue<long[]> busy = new PriorityQueue<>((one, other) -> {
            if (one[0] != other[0]) {
                return Long.compare(one[0], other[0]);
            }
            if (one[1] != other[1]) {
                return Long.compare(one[1], other[1]);
            }
            return Long.compare(one[2], other[2]);
        });
        for (int i = 0; i < servers.length; i++) {
            free.add(new int[] {servers[i], i});
        }
        int[] answer = new int[tasks.length];
        long time = 0;
        for (int i = 0; i < tasks.length; i++) {
            while (!busy.isEmpty() && busy.peek()[0] <= time) {
                long[] done = busy.poll();
                free.add(new int[] {(int) done[1], (int) done[2]});
            }
            if (free.isEmpty()) {
                time = busy.peek()[0];
                while (!busy.isEmpty() && busy.peek()[0] <= time) {
                    long[] done = busy.poll();
                    free.add(new int[] {(int) done[1], (int) done[2]});
                }
            }
            int[] chosen = free.poll();
            answer[i] = chosen[1];
            busy.add(new long[] {time + tasks[i], chosen[0], chosen[1]});
            time++;
        }
        return answer;
    }
}
```

## What it costs

Every task costs a constant number of heap steps, so the work is the tasks times the logarithm of the servers, and the space is one entry per server across the two heaps.

## On the official examples

- The servers 3, 3, 2 with the tasks 1, 2, 3, 2, 1, 2 answer 2, 2, 0, 2, 1, 2: the lightest server takes the first two tasks, and the two heavier ones alternate once they free up.
- The servers 5, 1, 4, 3, 2 with seven tasks answer 1, 4, 1, 4, 1, 3, 2, because the lightest server is taken again as soon as its task ends.
- One server with the tasks 4 and 1 answers the same server twice, and the second task waits for the first to end.

## Why the busy heap is a heap of times

The only thing needed from a busy server is when it becomes free, and the earliest of those is the front of a min heap ordered by that time. The weight and the index ride along so that a server can be put back into the free heap without being looked up anywhere.

![Diagram: free servers and busy servers](../diagrams/ms-solution-1882.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Free servers in a min heap by weight then index] --> B[Busy servers in a min heap by free time]
  B --> C[Finished servers move back to the free heap]
  C --> D[The best free server takes the task]
  D --> E[It becomes busy until the task ends]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/two-heaps-facing.md)
- [Find Median from Data Stream](find-median-from-data-stream-295.md)
- [The row that teaches the reading](../notes/13-find-median-from-data-stream.md)
