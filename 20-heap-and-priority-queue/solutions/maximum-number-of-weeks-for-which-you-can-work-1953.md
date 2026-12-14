[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 1953. Maximum Number of Weeks for Which You Can Work

## The statement

Each project has a number of milestones. Every week finishes exactly one milestone of one project, the same project may not run two weeks in a row, and work stops when the only milestones left belong to the project that ran last. Return the most weeks that can be worked.

## Hints

1. The largest project is the only one that can stop the run early, because every other project has something else to sit between its weeks.
2. The largest project can carry one week more than every other project put together, and no more than that.
3. So the answer is either every milestone, or twice the milestones of the other projects plus one.

## The solution

```java
/** LeetCode 1953. Maximum Number of Weeks for Which You Can Work. */
public final class Q1953 {

    private Q1953() {
    }

    /**
     * Returns the most weeks of work when one milestone of one project finishes each week and no
     * project may run two weeks in a row.
     *
     * <p>The reading is the row's formula without the cooldown queue: the largest project needs a
     * week of another project between any two of its weeks, so it can carry one week more than all
     * the others put together, and beyond that point the run stops with milestones left over.</p>
     */
    public static long numberOfWeeks(int[] milestones) {
        long total = 0;
        long most = 0;
        for (int milestone : milestones) {
            total += milestone;
            most = Math.max(most, milestone);
        }
        long rest = total - most;
        if (most > rest + 1) {
            return 2 * rest + 1;
        }
        return total;
    }
}
```

## What it costs

One pass over the milestones, with two running totals and no sorting, so the work is the number of projects and the memory is constant.

## On the official examples

- The milestones 1, 2 and 3 give six weeks, which is every milestone, because the largest project has no more than the other two put together plus one.
- The milestones 5, 2 and 1 give seven weeks, which is twice three plus one, because the largest project has more milestones than the other two can separate.
- Three projects with five milestones each give fifteen weeks, which is every milestone.

## Why the runaway project stops the run

If one project holds more milestones than all the others combined plus one, then after every other milestone has been used as a separator there are still milestones of that project left, and the next week would have to run it twice in a row. The run stops there, having worked twice the others plus one week, with milestones left over.

![Diagram: the largest project and the weeks it allows](../diagrams/ts-solution-1953.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sum the milestones] --> B[Find the largest project]
  B[Find the largest project] --> C[Largest may carry one more than all the rest]
  C[Largest may carry one more than all the rest] --> D[Otherwise every milestone is worked]
```

</details>

## Where to read next

- [The guide for the counting reading](../../patterns/frequency-greedy.md)
- [Task Scheduler](task-scheduler-621.md)
- [The row that teaches the reading](../notes/16-task-scheduler.md)
