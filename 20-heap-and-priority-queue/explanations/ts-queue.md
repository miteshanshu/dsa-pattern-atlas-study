[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Why the cooldown queue replaces the hold

## The hold was one round, the cooldown is n

In the previous row the item just placed had to sit out exactly one round, so a single variable held it. Here the task just run has to sit out n intervals, and a single variable cannot remember several tasks that are waiting for different intervals. The queue does: each entry carries the task's remaining count and the interval at which it becomes allowed again, and the queue is kept in the order the tasks were run, so its front is always the task that has waited longest and is therefore the first to be allowed.

## What happens in an interval

| Moment | What happens | Cost |
| --- | --- | --- |
| the interval starts | the tasks whose time has come leave the queue | one step per release |
| the heap is empty | the clock jumps to the queue front | nothing per idle |
| a task is chosen | the most frequent allowed task comes off the heap | a walk down |
| the task is run | the rest goes back with a later time | a walk up and a push |

The rule that makes it safe is the same rule as before: the task just run cannot be chosen again until its cooldown has passed, and the heap only ever holds tasks that are allowed now.

## The lesson run by hand

For AAABBB with a cooldown of two, the first interval runs A and queues it for interval three, the second runs B and queues it for interval four, and the third finds A allowed again. The pattern repeats: A, B, idle, A, B, idle, A, B. Two tasks with three copies each leave two intervals with nothing to run, which is why the schedule takes eight intervals and idles twice.

For the same six tasks with a cooldown of three, each copy of A must be separated by three intervals, so the schedule is A, B, idle, idle, A, B, idle, idle, A, B, ten intervals with four idles.

![Diagram: the cooldown queue in one interval](../diagrams/ts-queue.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Pop the most frequent task] --> B[Run it this interval]
  B[Run it this interval] --> C[Queue it until its cooldown ends]
  C[Queue it until its cooldown ends] --> D[Release it when that interval comes]
  D[Release it when that interval comes] --> E[Idle only when nothing is allowed]
```

</details>

## Where to read next

- [Reading the answer off the counts](ts-formula.md)
- [Heap and queue, formula or a scan](../comparisons/ts-forms.md)
- [The row that teaches the reading](../notes/16-task-scheduler.md)
