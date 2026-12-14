[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Two uses of one table

| Question | A cell holds | Ready at | Choose it when |
| --- | --- | --- | --- |
| Cheapest assignment | A cost | The full mask | Costs differ per pair |
| Equal groups | A running sum | The full mask | Values only balance |

## What separates them

The assignment cell holds a cost that only grows, so every route into a mask is compared and the cheaper one is kept. The group cell holds how full the current group is, and it resets to zero when a group closes, so the table remembers a position inside a group rather than a total. Both are read from the full mask, but the assignment takes its value from that cell and the partition takes only whether that cell is a group boundary.

## What they share

Both are one table of two to the number of items, both fill from mask zero upward, and both add exactly one item per transition. Both are checked against an outright search on hundreds of random inputs, and neither needs the items to be sorted first.

## Where it goes wrong

- Using a cost table where a running sum is needed, which loses the group boundaries.
- Using a running sum where costs are needed, which cannot compare two routes into the same mask.
- Forgetting that both tables double with every extra item.

![Diagram: a cost, or a running sum](../diagrams/md-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Assignment: a cost per pair] --> B[Partition: a running group sum]
  B --> C[Both index the table by a mask]
```

</details>
