[Queue](../README.md) | [Repository root](../../README.md)

# 1834. Single-Threaded CPU

## What the problem asks

Each task has a time it becomes available and a cost in ticks. A single-threaded CPU takes the shortest available task whenever it is free, breaks a tie by the task's label, and never interrupts a task it has started. The question is the order the tasks finish in.

The official contract is at https://leetcode.com/problems/single-threaded-cpu/ and its examples answer `[0,2,3,1]` and `[4,3,2,0,1]`.

## Three hints, in order

- Sort the labels by arrival time and then by label, so tasks can be offered in the order they become available.
- Keep the available tasks in a priority queue keyed by cost and then by label, and take the smallest each time the CPU is free.
- When nothing is available, move the clock to the next arrival instead of stepping through the gap.

## The solution

```java
    public static int[] getOrder(int[][] tasks) {
        if (tasks == null) {
            throw new IllegalArgumentException("tasks must not be null");
        }
        if (tasks.length == 0) {
            throw new IllegalArgumentException("a run holds at least one task");
        }
        for (int[] task : tasks) {
            if (task == null || task.length != 2) {
                throw new IllegalArgumentException("a task is an arrival and a cost");
            }
            if (task[0] < 0) {
                throw new IllegalArgumentException("a task arrives at zero or later");
            }
            if (task[1] < 1) {
                throw new IllegalArgumentException("a task costs at least one tick");
            }
        }
        int count = tasks.length;
        Integer[] arrival = new Integer[count];
        Job[] jobs = new Job[count];
        for (int i = 0; i < count; i++) {
            arrival[i] = i;
            jobs[i] = new Job(i, tasks[i][1], tasks[i][1]);
        }
        java.util.Arrays.sort(arrival, (a, b) -> tasks[a][0] != tasks[b][0]
                ? Integer.compare(tasks[a][0], tasks[b][0])
                : Integer.compare(a, b));
        TaskHeap ready = new TaskHeap(jobs);
        int[] answer = new int[count];
        int filled = 0;
        int next = 0;
        long time = 0;
        while (filled < count) {
            if (ready.isEmpty() && next < count && tasks[arrival[next]][0] > time) {
                time = tasks[arrival[next]][0];
            }
            while (next < count && tasks[arrival[next]][0] <= time) {
                ready.offer(arrival[next]);
                next++;
            }
            int index = ready.poll();
            time += tasks[index][1];
            answer[filled++] = index;
        }
        return answer;
    }
```

The loop offers every task whose arrival the clock has reached, then takes the smallest cost and advances the clock by it. A task that is taken is never put back, which is why the counters read one offer and one poll per task, and the jump to the next arrival is what keeps a long idle gap from costing a tick per second.

## What it costs

- One sort of the labels by arrival and label.
- One offer and one poll per task, each costing the logarithm of the waiting tasks.
- One array for the answer and one heap, and no per-tick loop.

## What the tests check

- Both official examples.
- Two tasks that arrive together with different costs, which answer 1, 0.
- Two tasks that arrive in order, which answer 0, 1.
- A long task that starts before the short ones arrive, which is never interrupted.
- A short task that arrives first while a longer one waits, and a long idle gap before the first arrival.
- A null task list, an empty list, a task of one number, a negative arrival, a cost of zero and a null task, all refused.

![Diagram: arrivals, the shortest cost, the next jump](../diagrams/ts-solution-1834.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Queue what has arrived"]
 A --> B["Take the shortest one"]
 B --> C["Jump to the next arrival"]
```

</details>
