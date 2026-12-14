[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: the shortest schedule, and the longest run

The first problem is this row's schedule with a cooldown between copies of the same task, and the second is the same counting argument with one project that can outrun all the others.

## 621. Task Scheduler

Medium. Run every task in the fewest CPU intervals when the same task must wait n intervals before it runs again. A max heap gives the most frequent task that is allowed, a queue holds the tasks still cooling down, and the formula gives the same length without building anything.

- Schedule three As and three Bs with a cooldown of two, where the answer is eight intervals and the plan is A, B, idle, A, B, idle, A, B.
- Then the same six tasks with a cooldown of three, where the answer is ten.
- Then six mixed tasks with a cooldown of one, where nothing idles, and say why.

## 1953. Maximum Number of Weeks for Which You Can Work

Medium. One milestone of one project finishes each week, no project may run two weeks in a row, and the run stops when only the runaway project is left. The largest project may carry one more week than all the others together, and past that point the run stops with milestones unfinished.

- Take the milestones 1, 2 and 3, where all six weeks are worked.
- Then 5, 2 and 1, where the answer is seven.
- Then a project with a thousand milestones and two others with one each, and say why the run stops at five weeks.

## The order to try them

1. Read [why the cooldown queue replaces the hold](../explanations/ts-queue.md) and write the interval loop from memory.
2. Solve 621, then say what the idle branch does when the heap is empty.
3. Read [reading the answer off the counts](../explanations/ts-formula.md), then solve 1953.
4. Come back to [the row](../notes/16-task-scheduler.md) and say which of the two readings each problem needs.

![Diagram: the practice route](../diagrams/ts-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[621 schedules the tasks] --> B[1953 counts the weeks]
  B[1953 counts the weeks] --> C[Both stop when one item runs away]
```

</details>

## Where to read next

- [Task Scheduler](../solutions/task-scheduler-621.md)
- [Maximum Number of Weeks for Which You Can Work](../solutions/maximum-number-of-weeks-for-which-you-can-work-1953.md)
- [The guide for the queue reading](../../patterns/max-heap-cooldown-queue.md)
