[Patterns](../README.md) | [Repository root](../README.md)

# Frequency Greedy

![Diagram: the largest count sets the shape](diagrams/frequency-greedy.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The most frequent item sets the shape] --> B[Its block is count minus one times n plus one]
  B --> C[Items sharing the count fill the last gap]
  C --> D[A runaway item stops the run early]
```

</details>

## Central idea and why it works

When items must be separated from themselves, the length of the answer is decided by the most frequent item alone. Its copies need a gap of n other items between any two of them, so they force a block of (c - 1) times (n + 1) steps, plus one for the final copy. Every other item fills one of those gaps and costs nothing extra, except an item that has exactly c copies, which needs a gap of its own and so adds one step each.

That gives the whole answer: the block, plus one step for every item that shares the largest count, and never fewer steps than there are items, because every item has to be placed.

## Complexity and when to choose it

One pass over the items to count them, one pass over the counts to find the largest and how many share it, and constant memory beyond the counts. Choose this reading when only the length is wanted and the wait applies to a single kind of item. The same argument answers a related question: when the run stops as soon as one item cannot be separated, the most frequent item can carry one step more than all the others put together, and the run is either everything or twice the others plus one.

## Template implementation

```java
        long rest = total - most;
        if (most > rest + 1) {
            return 2 * rest + 1;
        }
```

## Pitfalls

- Forgetting the items that share the largest count, which undercounts the last gap.
- Taking the task total as the answer when one item is heavy, which undercounts the block.
- Taking the block as the answer when the items are varied, which overcounts a schedule that never idles.
- Using the count instead of the count minus one for the number of gaps.
- Adding the cooldown instead of the cooldown plus one per gap.
- Applying the formula when the wait applies to several kinds of item at once, where the block no longer holds.
- Reading a stopping rule as a scheduling rule: one problem counts the steps worked, the other builds the schedule.

## Where to read next

- [Max Heap with a Cooldown Queue](max-heap-cooldown-queue.md) builds the schedule the formula measures.
- [Top K by Frequency](top-k-by-frequency.md) is the counting pass these arguments start from.
- [The row that writes this guide](../20-heap-and-priority-queue/notes/16-task-scheduler.md)
