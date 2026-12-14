[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Counting below a limit

## The walk

The question is how many stored values have an xor with the given value below the limit. Read the limit from the top bit down. Where the limit's bit is one, a value whose bit matches the given value's has an xor bit of zero at that position, so it is already below the limit whatever its lower bits are, and the count at that node is added; the walk then continues down the branch where the xor bit is one. Where the limit's bit is zero, only the matching branch can stay below the limit, so the walk continues there and adds nothing.

## Why one pass is enough

Each level removes one branch from consideration and keeps at most one, so the walk touches one node per bit and never visits a value. A tree of twenty thousand values is walked in thirty-one steps, which is the whole point of the structure.

## What the counters say

On one, two and three, counting values whose xor with three is below two answers two, and the walk takes thirty-one steps on top of the inserts. A limit of zero answers zero, a limit of one counts only values equal to the given value, and a limit at the top of the range counts everything stored.

## Where it goes wrong

- Adding a branch count when the limit's bit is zero.
- Continuing down the matching branch when the limit's bit is one, instead of the other one.
- Counting the limit itself, which is one too many.
- Walking past a missing node instead of stopping there.

![Diagram: one branch added, one followed](../diagrams/bt-count.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk the value's bits] --> B[Read the limit's bit]
  B --> C[One: add the matching branch]
  C --> D[Zero: only the matching branch]
```

</details>
