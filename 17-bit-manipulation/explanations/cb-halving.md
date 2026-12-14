[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Halving the value

## The walk

Start at five, which is `101`. Shift it right one place and the last bit falls off: two, which is `10`. The count of two is already in the table, because two is smaller than five and the pass fills upward, so it is one. The bit that fell off was a one, so five's count is one plus one, which is two.

## Why the half is always known

Every value above zero has a half that is strictly smaller, so the cell the recurrence reads has already been written in the same upward pass. Nothing is looked up out of order, and no recursion is needed.

## What the counters say

The table from zero to five is `[0, 1, 1, 2, 1, 2]`, the last cell is two, the total of the table is seven, and the build took five steps, one per value above zero. The oracle that counts each value by shifting agrees on all seven.

## Where it goes wrong

- Adding the half instead of the half's count.
- Reading the table downward, where the half is still empty.
- Forgetting that the dropped bit can be zero, which is why the addition is `value & 1` and not one.

![Diagram: the count of two, then five](../diagrams/cb-halving.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The count of two is known] --> B[Five shifted right is two]
  B --> C[Five's lowest bit is one]
  C --> D[One plus one is two]
```

</details>
