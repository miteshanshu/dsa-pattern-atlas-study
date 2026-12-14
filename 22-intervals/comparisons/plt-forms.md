# The two readings side by side

## What each one keeps

| Reading | What it keeps | The tie rule |
| --- | --- | --- |
| Events | One sorted list of changes | Departure first |
| Pointers | Two sorted lists | At or before |
| Closed | A slot per instant | Both count |

## Where they agree

The event reading and the pointer reading answer the same number, and the tests check that on two hundred random timetables. They differ in what they keep, not in what they count.

## Where they differ

The event list is the easier one to extend, because a third kind of change is one more event. The pointer walk is the cheaper one, because it never builds the event array. The closed reading is the odd one out: it charges a shared instant to both trains and never reads lower than the other two.

## Which one to reach for

When the timetable arrives as two lists, the pointer walk is the shorter code. When the changes carry more than a count, the event list is the one to keep.

## Where to read next

- [The events reading](../explanations/plt-events.md)
- [The two pointers reading](../explanations/plt-pointers.md)
- [Endpoint sweep counting](../../patterns/endpoint-sweep-counting.md)

![Diagram: the two readings](../diagrams/plt-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Events: one sorted list] --> B[Pointers: two sorted lists]
    B[Pointers: two sorted lists] --> C[Closed: a slot per instant]
    C[Closed: a slot per instant] --> D[All three count the same list]
```

</details>
