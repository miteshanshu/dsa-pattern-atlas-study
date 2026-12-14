# The three readings side by side

## What each one keeps

| Reading | What it keeps | When to use it |
| --- | --- | --- |
| Heap | The ends still running | Meetings arrive one at a time |
| Sweep | Two sorted lists | The whole list is in hand |
| Events | One list of changes | The changes matter more than the list |

## Where they agree

All three answer the same number, and the tests check that on two hundred random lists. They differ in what they keep, not in what they count: the heap keeps the ends of what is running, the sweep keeps two sorted arrays, and the event pass keeps one sorted list of openings and closings.

## Where they differ

The heap is the only one of the three that can hand back a particular room, because it keeps the ends rather than a count. The sweep is the cheapest when the whole list is in hand, because it never pushes or pops. The event pass is the easiest to extend to weighted changes, which is what the difference array in the previous row does.

## The closed reading

All three above use the convention that a room frees at the instant its meeting ends. The closed reading, where a shared point needs two rooms, is a fourth count over the same list and it never reads lower than the others.

## Where to read next

- [The heap reading](../explanations/rm2-heap.md)
- [The sweep and the events](../explanations/rm2-sweep.md)
- [Endpoint sweep counting](../../patterns/endpoint-sweep-counting.md)

![Diagram: the three readings](../diagrams/rm2-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Heap: the ends still running] --> B[Sweep: two sorted lists]
    B[Sweep: two sorted lists] --> C[Events: one list of changes]
    C[Events: one list of changes] --> D[All three agree]
```

</details>
