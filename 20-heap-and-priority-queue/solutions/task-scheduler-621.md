[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 621. Task Scheduler

## The statement

Given a list of CPU tasks and a cooldown n, return the fewest intervals needed to run every task, where each interval runs one task or idles and the same task must be separated from itself by at least n intervals.

## Hints

1. The task that appears most often decides the length, because its copies need the most other intervals between them.
2. Each interval should run the most frequent task that is allowed right now, so the heap needs to hold only the tasks that are not cooling down.
3. The task just run must not come back for n intervals, so it waits in a queue that releases it at the interval when it becomes allowed.

## The solution

```java
/** LeetCode 621. Task Scheduler. */
public final class Q621 {

    private Q621() {
    }

    /**
     * Returns the fewest CPU intervals needed to run every task when the same task must wait
     * {@code n} intervals before it runs again.
     *
     * <p>The reading is the row's: a max heap of the remaining counts gives the most frequent task
     * that is allowed right now, the cooldown queue holds the tasks that are still waiting, and an
     * interval idles only when the queue is the only thing left.</p>
     */
    public static int leastInterval(char[] tasks, int n) {
        return CooldownPlanner.byHeap(tasks, n).intervals();
    }
}
```

## What it costs

The heap holds at most one entry per distinct task and the queue holds at most one entry per distinct task, so an interval costs the logarithm of the alphabet and the schedule costs the intervals times that. The counts are one array over the alphabet.

## On the official examples

- Three As and three Bs with a cooldown of two take eight intervals, and the plan is A, B, idle, A, B, idle, A, B.
- The same six tasks with a cooldown of three take ten intervals, because each copy must be separated by three intervals and only one other task exists.
- Six mixed tasks with a cooldown of one take six intervals and never idle, because the tasks are varied enough that something is always allowed.

## Why the idle branch matters

When the heap is empty, every task still to run is cooling down, and the only thing left is to wait. The clock jumps straight to the interval at which the first queued task becomes allowed, which is why the schedule counts the idle intervals without stepping through them one at a time.

![Diagram: the heap, the queue and the idle](../diagrams/ts-solution-621.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Count the tasks] --> B[Max heap of the remaining counts]
  B[Max heap of the remaining counts] --> C[Queue the task just run]
  C[Queue the task just run] --> D[Idle only when the queue blocks all]
```

</details>

## Where to read next

- [The guide for the queue reading](../../patterns/max-heap-cooldown-queue.md)
- [Maximum Number of Weeks for Which You Can Work](maximum-number-of-weeks-for-which-you-can-work-1953.md)
- [The row that teaches the reading](../notes/16-task-scheduler.md)
