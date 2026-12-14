[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Heap and queue, formula or a scan

## Three readings of the same schedule

| Reading | Keeps | Work |
| --- | --- | --- |
| heap and queue | the counts, and the waiting tasks | intervals times log alphabet |
| the counts alone | the largest count and its ties | one pass over the alphabet |
| a scan each interval | the counts, and the last run times | intervals times the alphabet |

All three give the same number of intervals on every input they were tried on, which is how the row's checks are built: the queue reading is compared against an exhaustive search for the shortest legal schedule, and the formula is compared against the queue reading on four hundred random inputs.

## When each one wins

The queue reading is the one to reach for when the tasks arrive over time, when the cooldown has to be obeyed by a schedule that is actually built, or when the answer needs the schedule itself rather than its length. It is the only one of the three that can print the order the tasks run in.

The formula is the one to reach for when only the length is wanted, because it reads the answer off the counts without building anything and costs one pass over the alphabet. It stops being enough as soon as the cooldown applies to more than one kind of task at once, or when some tasks may be skipped.

The scan is the one to reach for when the alphabet is tiny and the heap is more machinery than the problem deserves: twenty-six counts scanned each interval is a handful of comparisons, and it needs no queue because the last interval of each task is remembered in an array.

## What they cost on the lesson runs

On the six tasks of AAABBB with a cooldown of two, the queue reading and the formula both give eight intervals and the scan gives eight as well. On a thousand tasks over twenty-six labels with a cooldown of seven, the queue reading and the formula both give a thousand intervals with no idle at all, because twenty-six labels with a cooldown of seven never run out of allowed tasks.

![Diagram: three readings, one answer](../diagrams/ts-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Heap and queue build the schedule] --> B[Formula reads the counts]
  B[Formula reads the counts] --> C[A scan repeats the heap without it]
  C[A scan repeats the heap without it] --> D[All three give the same intervals]
```

</details>

## Where to read next

- [Why the cooldown queue replaces the hold](../explanations/ts-queue.md)
- [Reading the answer off the counts](../explanations/ts-formula.md)
- [The row that teaches the reading](../notes/16-task-scheduler.md)
