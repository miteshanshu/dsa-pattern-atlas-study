[Trees](../README.md) | [Repository root](../../README.md)

# Top and bottom side by side

| | Top | Bottom |
| --- | --- | --- |
| Keeps | the first value | the last value |
| Sees | the shallowest | the deepest |
| Rule | put if absent | put and replace |
| Cost | the nodes | the nodes |

## What stays the same

Both carry a horizontal distance through a level walk, both keep one value per distance, and both read the distances from the smallest to the largest. The [ledger](../worked-examples/top-ledger.md) walks one tree through both.

## What changes

One line decides which value survives. The top view keeps the first node met at a distance, which is the shallowest, and the bottom view keeps the last, which is the deepest.

![Diagram: the two views](../diagrams/top-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Top keeps the first at each distance] --> B[Bottom keeps the last]
  B --> C[Both walk level by level]
  C --> D[Both read distances in order]
```

</details>
