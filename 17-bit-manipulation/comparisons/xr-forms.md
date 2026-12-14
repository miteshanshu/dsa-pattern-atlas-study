[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Two routes to the single value

| Route | Time | Extra memory | Answers | When to use it |
| --- | --- | --- | --- | --- |
| XOR fold | One pass | One number | The single value | The stated problem, and any even-count cancellation |
| Counting map | One pass | One entry per distinct value | The single value | When the counts themselves are wanted |

## What separates them

The fold is the answer the problem asks for, because it keeps constant space and reads the array once. The map answers the same question but spends memory proportional to the distinct values, which is fine when the counts are also useful and wrong when the problem forbids extra space.

## What they share

Both read the array once and both name the same value, which is what the tests check on a thousand arrays and on five hundred random ones. The fold cannot report the pair count without arithmetic; the map knows the counts directly.

## Where it goes wrong

- Using the map when the problem forbids extra space.
- Assuming the fold can report how many pairs there were, when it only keeps the survivor.
- Comparing the two by their steps, which measure the same pass.

![Diagram: cancel by XOR, count by map](../diagrams/xr-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Values] --> B[Cancel by XOR]
  B --> C[Count by map]
  C --> D[Both name four]
```

</details>
