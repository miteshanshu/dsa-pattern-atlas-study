# Why the earliest end is safe

## The rule

Among the events available today, attend the one that ends soonest. Every other available event can still be attended on a later day, and the one that ends today cannot.

## The exchange argument

Suppose a best schedule attends some other available event today. Swap today's choice for the one that ends soonest, and move the other event to the day the soonest-ending one had. That day is inside the other event, because it ends no earlier, so the swap keeps the same number of events attended. Repeating the swap turns any best schedule into one that makes this choice today, so making it never costs an event.

## Why the choice is not about the start

The start of an available event is already in the past, so it says nothing about how much time is left. Only the end bounds the remaining chances, which is why the heap is keyed by the end and not by the start.

## Why the count and the days agree

The greedy pass reports the days it attended, and the exchange argument shows those days can be relabelled to any other best schedule. So the count is the largest possible and the days printed are one way of reaching it.

## Where it goes wrong

Choosing the longest event, or the one that starts latest, both break on the lesson: the long 1 to 10 blocks the two short events that fit inside it, and the row's crowded case loses an event when the choice ignores the end.

## Where to read next

- [The heap of end days](../explanations/mev-heap.md)
- [The readings side by side](../comparisons/mev-forms.md)
- [Min heap with interval sorting](../../patterns/min-heap-interval-sorting.md)

![Diagram: why the earliest end is safe](../diagrams/mev-greedy.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Two events free today] --> B[Take the one ending sooner]
    B[Take the one ending sooner] --> C[The later one still has days left]
    C[The later one still has days left] --> D[So nothing is lost]
```

</details>
