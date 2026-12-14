# The readings side by side

## What each one keeps

| Reading | What it keeps | The question it answers |
| --- | --- | --- |
| Sweep | One running count | The maximum |
| Moment | The first new maximum | When it is busiest |
| Profile | A count per instant | How busy at any moment |

## Where they agree

All three come from the same running count, so they never disagree. The maximum is the largest value in the profile, and the busiest moment is the first instant at which the profile reaches it.

## Where they differ

The sweep answers only the number, and it needs no output array. The profile keeps a value per instant, which is more space and answers every moment at once. The moment and the first-reach readings are the sweep with one extra comparison, so they cost nothing.

## Which one to reach for

When the question is one number, the sweep is the reading. When the question is about a named moment or a target, the sweep stops early. When the question is about the shape over time, the profile is the only one that answers it.

## Where to read next

- [The sweep](../explanations/cnc-sweep.md)
- [The other three answers](../explanations/cnc-readings.md)
- [Endpoint sweep counting](../../patterns/endpoint-sweep-counting.md)

![Diagram: the readings](../diagrams/cnc-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sweep: the maximum] --> B[Moment: when it is busiest]
    B[Moment: when it is busiest] --> C[Profile: every instant]
    C[Profile: every instant] --> D[All three read one count]
```

</details>
