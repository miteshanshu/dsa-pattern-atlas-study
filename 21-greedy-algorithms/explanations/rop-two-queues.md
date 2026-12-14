# Why two queues work

The reading needs the two shortest lengths at every step, and a heap is one way to get them. Two sorted queues are another, and the reason is that the joined lengths arrive in order.

## The two queues

Sort the ropes once and put them in the first queue. Keep the joined lengths in a second queue, appended in the order they are made. Every join takes the two smallest of the two fronts, and the sum is appended to the second queue.

The second queue is sorted because every sum is at least the two lengths it came from, and those lengths were the smallest available at the time, so a later sum is never smaller than an earlier one. The first queue is sorted by the sort. So the two smallest lengths are always at one of the two fronts, and the reading is exact without a heap.

![Diagram: two sorted queues](../diagrams/rop-two-queues.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort the ropes once"] --> B["Joined lengths go to a second queue"]
 B --> C["Every sum is at least its two parts"]
 C --> D["So the second queue stays sorted"]
 D --> E["The two shortest are at one of the fronts"]
```

</details>

[Editable diagram](../diagrams/rop-two-queues.mmd).

## What it costs

One sort and two pointers, so the ropes once for the sort and one pass for the joins, with a queue of the joined lengths. The heap reading costs a logarithmic step per join instead. The row prints both totals on every case and a test compares them on three hundred random sets, so the two readings keep each other honest.

## Where to read next

- [Why the long ropes wait](rop-long-last.md)
- [The three readings](../comparisons/rop-forms.md)
- [The row](../notes/14-connect-ropes.md)
