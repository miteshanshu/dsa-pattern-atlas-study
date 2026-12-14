[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Why one bound is enough

## The two ends of an interval

A search tree's rule is an interval: a node's left subtree holds values below it and its right subtree values above it. A reading that carries the interval down the recursion carries two numbers, one for each end.

The preorder makes the lower end unnecessary. The pointer walks the sequence forward and never goes back, so by the time a value reaches a call, every value below it has already been placed. Nothing that arrives later can be too small.

| End | Who supplies it | When it is needed |
| --- | --- | --- |
| Upper | the caller's node | at every call |
| Lower | the pointer's position | never, in a preorder |

## The lesson tree, call by call

The sequence is 50, 30, 20, 40, 70, 60 and 80.

| Call | Bound | Value taken |
| --- | --- | --- |
| the root | no limit | 50 |
| its left | 50 | 30 |
| that node's left | 30 | 20 |
| back to 30's right | 30 | 40, refused |
| 50's right | no limit | 70 |
| 70's left | 70 | 60 |
| 70's right | no limit | 80 |

The refusal at 40 is the whole mechanism: the value is above the bound of the left subtree, so that call ends and the value is left for the right subtree of 30.

## Why the two sides pass the bound differently

The left call takes the node's own value, because a value smaller than the node may still belong to the left subtree. The right call keeps the bound the node was given, because the right subtree shares the limit its parent had. Swapping the two turns the build into a chain or refuses the whole right side.

## The mistakes the invariant catches

- Carrying the parent's bound into the left call, which lets a larger value into the left subtree.
- Taking a value above the bound anyway, which consumes a value the right subtree needs.
- Moving the pointer back between the two calls, which builds the left subtree twice.

![Diagram: why one bound is enough](../diagrams/pre-bound.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The pointer only moves forward] --> B[Every smaller value is already placed]
  B --> C[The lower end is never needed]
  C --> D[Only the upper bound can refuse a value]
  D --> E[One number and one pointer build the tree]
```

</details>

## Where to read next

- [The cost on two shapes](pre-cost.md)
- [Three builds of the same tree](../comparisons/pre-builds.md)
- [The row that teaches the pass](../notes/16-construct-bst-from-preorder.md)
