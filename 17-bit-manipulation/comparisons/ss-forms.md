[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Two ways to hold a subset

| Route | Space per subset | Operations | Indexable | When to use it |
| --- | --- | --- | --- | --- |
| A mask | One number | Bit operations | Yes, directly | State spaces up to about twenty items |
| An array of flags | One flag per item | Indexed writes | No | Large item counts, or readable code |

## What separates them

The mask is one number, so it can be compared, sorted, hashed and used as an array index, which is what makes a table of two to the n states possible. The flag array is clearer for a handful of items and impossible to use as an index.

## What they share

Both name exactly one subset, and both support add, remove and test in constant time per operation. The tests check that the mask's operations and the written-out oracle agree on every state up to a small width.

## Where it goes wrong

- Using a mask past the width of an `int` and silently losing the high items.
- Comparing a mask to a flag array by their contents when the mask's order is by bit.
- Choosing flags for a problem whose table must be indexed by the subset.

![Diagram: a mask or a flag array](../diagrams/ss-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Subset] --> B[Mask of items]
  B --> C[Array of flags]
  C --> D[Both name the same subset]
```

</details>
