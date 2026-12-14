[Queue](../README.md) | [Repository root](../../README.md)

# An Order That Is a Key

## What the heap holds

The heap holds job labels, and every comparison reads the key from the job table rather than from the label itself. The heap is therefore a container of labels ordered by something it does not store, which is the usual shape of a priority queue: the key belongs to the item, and the container only needs to compare.

## Why the smallest key leaves first

- The heap keeps the root smaller than both its children, and every child smaller than its own children, so the smallest key in the container is always at the root.
- An offer appends at the end and sifts up, which moves the new key up while it is smaller than its parent.
- A poll takes the root, moves the last cell into it and sifts down, which restores the order along the one path that changed.
- Nothing else in the heap is sorted, and nothing needs to be: only the root is ever read.

## What the counters show

- One offer per job and one poll per job, because nothing is ever put back.
- No requeues, because a job that starts runs to its end.
- The clock ends at the total burst, and the peak is every job waiting at the start.

## What the numbers say

On the lesson the four jobs are offered once each and polled once each, so four offers and four polls with no requeues. The order is J1, J2, J0, J3 at ticks 3, 4, 9 and 11, and the waiting times are none, three, four and nine, sixteen in total against the line's twenty-two.

The trade is visible in those numbers: the priority order lowers the average wait by serving the shortest job first, and it makes the least urgent job wait the longest, which is exactly what a key promises and exactly what fairness does not.

## Where it goes wrong

- Sorting the whole block on every offer, which costs more than a heap and answers the same order.
- Forgetting that a run with no preemption is only a sort of the jobs in hand, so a heap is unnecessary when every job is known at the start.
- Comparing by the label when the key is the priority, which orders the work by name.
- Leaving ties to the heap's arrangement, so two runs of the same jobs can report different orders.
- Reporting a requeue that never happened, which makes a run-to-completion schedule look like a fair one.

![Diagram: a key, a heap, and the smallest key out](../diagrams/ts-priority.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Order by priority"]
 A --> B["The most urgent runs"]
 B --> C["The rest keeps waiting"]
```

</details>
