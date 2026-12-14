# The three readings

## What each one answers

| Reading | What it keeps | The question |
| --- | --- | --- |
| Ordered map | Accepted bookings by start | Does this request fit |
| Sweep | Two events per booking | How many overlap at most |
| Segment tree | One value per day node | How many overlap at most |

## Where they agree

The sweep and the tree answer the same count, and the tests check them against each other on two hundred random calendars. The map does not count anything, but it is what decides a single request in the logarithm of the bookings.

## Where they differ

The map needs the calendar to be sorted and disjoint already, which is what accepting bookings one at a time maintains. The sweep needs every booking before it can sort, and it answers once. The tree takes bookings as they arrive and can be read after each one, at the cost of a structure four times the number of days.

## Which one to reach for

When the question is whether a request fits, the map is the answer and no counting is needed. When the count is wanted once and the bookings are in hand, the sweep is cheapest. When the count is wanted while the calendar changes, the tree is the only one of the three that answers it.

## Where to read next

- [The ordered map](../explanations/bk-map.md)
- [The tree that counts](../explanations/bk-tree.md)
- [The ledger](../worked-examples/bk-ledger.md)

![Diagram: the three readings](../diagrams/bk-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Ordered map decides one request] --> B[Sweep counts overlaps]
    B[Sweep counts overlaps] --> C[A tree adds ranges]
    C[A tree adds ranges] --> D[Same answer, different question]
```

</details>
