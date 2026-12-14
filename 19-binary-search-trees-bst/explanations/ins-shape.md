[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Why the order decides the shape

## The same values, two trees

Seven values can make a tree of height two or a chain of height six, and nothing about the values themselves decides which. The arrival order does. A value that is larger than everything inserted so far goes to the right of the previous maximum, so a sorted stream stacks the tree into a chain.

- The stream one to seven builds a chain: the height is six and the whole build takes twenty-one comparisons.
- The stream four, two, six, one, three, five and seven builds a tree of height two, and the whole build takes ten comparisons.

Both trees hold the same seven values and both read them back in the same sorted order. Only the cost of every later search differs.

## Why this matters for the promise

The rule promises a search in the logarithm of the size only when the tree stays shallow. A chain of `n` values answers a search in `n` comparisons, which is no better than a list. The shape is not a detail of the structure; it is the structure.

## What a mixed order buys

A mixed order keeps the values balanced because each new value lands near the middle of the values already present. Four arrives first and becomes the root, and every later value goes one level down, so the tree fills level by level. That is the shape a balanced tree would have, produced by accident of the order rather than by design.

## What follows from it

- A stream that is already sorted is the worst case for a search tree built by insertion.
- Two different orders can produce the same tree, which is what the counting problem of this row measures.
- A tree that must stay shallow needs a rule beyond insertion, which the balanced forms of the later chapter supply.

![Diagram: the two shapes](../diagrams/ins-shape.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A sorted stream] --> B[Every value goes right]
  B --> C[Seven nodes, height six]
  C --> D[A mixed stream]
  D --> E[Seven nodes, height two]
  E --> F[The order decides the shape]
```

</details>

## Where to read next

[The two forms](../comparisons/ins-forms.md) compares the loop with the recursion, and [the practice route](../problem-sets/ins-practice.md) uses both on real problems.
