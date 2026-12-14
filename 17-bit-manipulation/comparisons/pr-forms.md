[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Two routes to the two values

| Route | Passes | Extra memory | Answers | When to use it |
| --- | --- | --- | --- | --- |
| Split by a set bit | Two | Two numbers | The two values | The stated problem, and any two-value cancellation |
| Counting map | One | One entry per distinct value | The two values | When the counts themselves are wanted |

## What separates them

The split keeps constant space and reads the array twice, which is the shape the problem asks for. The map reads once and spends memory on the distinct values, which is fine when the counts matter and wrong when extra space is forbidden.

## What they share

Both name the same two values, which is what the tests check on a thousand arrays and on five hundred random ones. The split also has to name the bit it used, and the map derives that bit from the two values it found.

## Where it goes wrong

- Using the map when the problem forbids extra space.
- Comparing the two by their steps, which measure different passes.
- Forgetting that the split's bit is part of its answer, not a detail.

![Diagram: split by a set bit, or count](../diagrams/pr-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Values] --> B[Split by a set bit]
  B --> C[Count by map]
  C --> D[Both name three and four]
```

</details>
