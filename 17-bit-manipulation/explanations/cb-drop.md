[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Clearing the lowest set bit

## The walk

Take five, `101`, and clear its lowest set bit: five and four give four, `100`. Four has one fewer one than five, so its count is one, and five's count is that plus one, which is two.

## Why it is the same table

Clearing the lowest set bit always leaves a smaller value, so this route also reads a cell that the upward pass has already filled. The two routes differ only in which smaller value they read: the half, or the value with its lowest one removed.

## What the counters say

On the table from zero to five the route reports five steps, a last cell of two and a total of seven, exactly what the halving route reports, and the same table `[0, 1, 1, 2, 1, 2]`.

## Where it goes wrong

- Adding one when the value is zero, whose lowest set bit does not exist.
- Clearing the highest set bit instead, which jumps too far down the table.
- Expecting fewer steps than the halving route: both fill every cell once, so both cost one step per value.

![Diagram: clear the lowest bit, add one](../diagrams/cb-drop.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Clear five's lowest bit] --> B[Four remains]
  B --> C[The count of four is known: one]
  C --> D[Add one: two]
```

</details>
