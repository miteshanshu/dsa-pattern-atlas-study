[Patterns](../README.md) | [Repository root](../README.md)

# Max Heap with a Cooldown Queue

![Diagram: the heap, the queue and the idle](diagrams/max-heap-cooldown-queue.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The task just run cannot run again soon] --> B[A max heap gives the most frequent allowed]
  B --> C[A queue holds the tasks cooling down]
  C --> D[Release each when its cooldown ends]
  D --> E[Idle only when the queue blocks all]
```

</details>

## Central idea and why it works

When the same item has to wait a fixed number of steps before it can be used again, the schedule is decided by the most frequent item, and the safest way to build it is to use the most frequent item that is allowed right now. A max heap gives that item in one read. The item just used goes into a queue with the step at which it becomes allowed again, and every step begins by releasing the queued items whose time has come.

The queue is what a single held variable cannot do. One variable can keep the previous item out of the way for one step; a queue keeps any number of items out of the way for different numbers of steps, in the order they were used, so the front is always the item that has waited longest.

## Complexity and when to choose it

The heap and the queue each hold at most one entry per distinct item, so a step costs the logarithm of the number of distinct items and the whole schedule costs the steps times that. Choose this reading when the wait is longer than one step, when the items arrive over time, or when the schedule itself is wanted and not only its length.

## Template implementation

```java
            int[] top = heap.poll();
            pops++;
            plan.append((char) ('A' + top[1]));
            top[0]--;
            if (top[0] > 0) {
                cooling.addLast(new int[] {top[0], top[1], time + n + 1});
                waits++;
            }
```

## Pitfalls

- Putting the item straight back into the heap instead of the queue, which lets it run again immediately.
- Releasing queued items after choosing instead of before, which leaves the heap without the items that are allowed.
- Stepping through idle intervals one at a time, which turns a long cooldown into a long loop.
- Recording the release step as the current step plus the cooldown instead of plus the cooldown and one.
- Letting the queue hold items that still have copies left without recording which copy they are.
- Using a min heap, whose front is the item that matters least.
- Forgetting that a schedule can idle, and reporting the number of items as the number of steps.

## Where to read next

- [Frequency Greedy](frequency-greedy.md) is the counting reading that needs no queue at all.
- [Max Heap with a Greedy Refill](max-heap-greedy-refill.md) is the one step version of the same hold.
- [The row that writes this guide](../20-heap-and-priority-queue/notes/16-task-scheduler.md)
