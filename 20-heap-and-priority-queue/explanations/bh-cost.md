[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# What the build costs

## Half the nodes, and most of them shallow

The build repairs every node that has a child, which is half the array, and the repairs are not equally deep. Half of the repaired nodes are one level from the bottom, a quarter are two levels up, and so on, so the total work is a sum that is bounded by the count rather than by the count times the height.

| Level of the node | How many nodes | How far a repair can walk |
| --- | --- | --- |
| one above the leaves | about a quarter | one level |
| two above | about an eighth | two levels |
| the root | one | the height |

## Measured on a thousand values

| Reading | Comparisons | Swaps |
| --- | --- | --- |
| The bottom-up build | 1878 | 741 |
| Pushing every value into an empty heap | 2244 | 1249 |

The build does less work, and the gap grows with the count because the push reads the whole height for most of the values while the build touches the height only near the root.

## Why it is still worth measuring

The bound is linear, but the constant is not zero, and on seven values the two readings cost the same eight comparisons. A row that claimed a big win on a small array would be overstating it, so the numbers here come from a thousand random values rather than from the lesson array.

![Diagram: the sum over the levels](../diagrams/bh-cost.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Half the nodes are repaired] --> B[Most of them are near the bottom]
  B --> C[And their repairs are one level deep]
  C --> D[So the total work is bounded by the count]
  D --> E[A thousand values cost about two thousand comparisons]
```

</details>

## Where to read next

- [Why the bottom half is already done](bh-half.md)
- [A build or a push for every value](../comparisons/bh-forms.md)
- [The ledger of this row](../worked-examples/bh-ledger.md)
