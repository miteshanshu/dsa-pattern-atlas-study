[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 16. Task Scheduler

## The problem in one line

Every task has to run, the same task must wait a cooldown of n intervals before it runs again, and the shortest schedule is decided by the most frequent task: it needs a block of its own, and everything else fills the gaps inside that block.

## The two readings

| Reading | Keeps | Work |
| --- | --- | --- |
| heap and queue | the counts, and the waiting tasks | intervals times log alphabet |
| the counts alone | the largest count and its ties | one pass over the alphabet |

The first reading runs the schedule: each interval it takes the most frequent task that is allowed right now, sends it into a queue with the interval at which it becomes allowed again, and idles only when the queue is the only thing left. The second reading never builds a schedule. It says the most frequent task needs one copy followed by n intervals of something else, that block repeats for every copy but the last, and every task that shares the largest count adds one interval at the end.

## On the lesson runs

| Input | n | Intervals |
| --- | --- | --- |
| AAABBB | 2 | 8 |
| AAABBB | 3 | 10 |
| ACABDB | 1 | 6 |
| AAAAA | 2 | 13 |
| ABCDE | 100 | 5 |
| A | 2 | 1 |

| Input | Idles | Waits |
| --- | --- | --- |
| AAABBB n2 | 2 | 4 |
| AAABBB n3 | 4 | 4 |
| ACABDB n1 | 0 | 2 |
| AAAAA n2 | 8 | 4 |
| ABCDE n100 | 0 | 0 |

| Input | Releases |
| --- | --- |
| AAABBB n2 | 4 |
| AAABBB n3 | 4 |
| ACABDB n1 | 2 |
| AAAAA n2 | 4 |
| ABCDE n100 | 0 |

A pop is one task taken from the heap, a wait is one task going into the cooldown queue, and a release is one task coming back out of it. Waits and releases always match, because a task enters the queue once per copy it has left and leaves it once.

## The code

```java
            if (heap.isEmpty()) {
                int next = cooling.peekFirst()[2];
                for (int i = time; i < next; i++) {
                    plan.append('-');
                }
                idles += next - time;
                time = next;
                continue;
            }
```

The idle branch is the whole trick of the simulation. When the heap is empty, nothing is allowed right now, and the clock jumps straight to the interval at which the first queued task becomes allowed instead of stepping through the idle intervals one at a time.

## What it costs

The heap holds at most one entry per distinct task and the queue holds at most one entry per distinct task, so an interval costs the logarithm of the alphabet and the schedule costs the intervals times that. The formula reading costs one pass over the alphabet and no heap at all. On a thousand tasks over twenty-six labels with a cooldown of seven, the simulation took 1000 intervals with no idle at all, made 1000 pops, 974 waits and 974 releases, and agreed with the formula.

![Diagram: the most frequent task, the queue and the idle](../diagrams/16-task-scheduler.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The same task must wait n intervals] --> B[Max heap gives the most frequent allowed]
  B[Max heap gives the most frequent allowed] --> C[Queue holds the tasks cooling down]
  C[Queue holds the tasks cooling down] --> D[Idle only when the queue blocks all]
```

</details>

## Where to read next

- [Why the cooldown queue replaces the hold](../explanations/ts-queue.md)
- [Reading the answer off the counts](../explanations/ts-formula.md)
- [Heap and queue, formula or a scan](../comparisons/ts-forms.md)
- [The ledger of this row](../worked-examples/ts-ledger.md)
- [Practice route](../problem-sets/ts-practice.md)
- [The guide for the queue reading](../../patterns/max-heap-cooldown-queue.md)
- [The guide for the counting reading](../../patterns/frequency-greedy.md)
