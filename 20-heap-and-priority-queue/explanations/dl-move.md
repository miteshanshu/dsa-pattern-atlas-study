[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Why the last value fills the hole

## The two ways to remove the front

| Way | What it does | What breaks |
| --- | --- | --- |
| Shift every value left | moves the whole array by one | the work is the count, and the tree is no longer the same shape |
| Move the last value to the root | one copy, then one repair | nothing, if the repair runs |

The first way keeps the order of the array and destroys the shape. The second keeps the shape and lets the repair fix the order, which is why every heap removes its front this way.

## Why the moved value can only be too large

The value that moves to the root was a leaf, so it was no smaller than its own parent. That says nothing about the root's children, which can be much smaller than it. So the value can only be too large for its new place, never too small, and a walk down is the only repair it can need.

| Value | Where it came from | What it can break at the root |
| --- | --- | --- |
| the last leaf | a leaf of the heap | it may be larger than the root's children |
| any other value | not a leaf | it would leave a hole behind |

## The counts on the lesson heap

| Poll | Comparisons | Swaps |
| --- | --- | --- |
| 20 | 4 | 2 |
| 30 | 4 | 2 |
| 40 | 3 | 2 |
| 50 | 2 | 1 |
| 60 | 1 | 1 |
| 70 | 0 | 0 |
| 80 | 0 | 0 |

The first two removals both cost four comparisons and two swaps, because the value that reached the root had to fall two levels each time. The last two cost nothing, because the heap had one node and then none.

![Diagram: the last value fills the hole](../diagrams/dl-move.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A hole at the root would break the shape] --> B[The last value moves into it]
  B --> C[The tree is complete with one fewer node]
  C --> D[That value can only be too large]
  D --> E[So it walks down to its place]
```

</details>

## Where to read next

- [What a removal costs](dl-cost.md)
- [A push, a removal or a build](../comparisons/dl-forms.md)
- [The row that teaches the removal](../notes/04-heap-deletion.md)
