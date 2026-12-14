[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Lazy and eager, and what the caller needs

## The same order, read at different times

The lazy iterator reads the tree as the caller asks for values. The eager form reads the whole tree first and then walks a list. Both emit the same sequence, and both cost one read per node over the whole walk.

| Question | Lazy | Eager |
| --- | --- | --- |
| Work before the first value | the left edge | the whole tree |
| Space | the height | the size |
| Size known up front | no | yes |
| A value can be skipped cheaply | yes, by calling next | yes, by moving the position |
| The tree can change between values | no | no |

## When the difference matters

The lazy form is the right default. It costs the height in space, it does no work before the first value, and a caller that stops after three values has paid for three values and the left edges it entered.

The eager form is right when the caller needs the whole order more than once, or when the size has to be known before the first value. Reading a list three times costs nothing extra; building it three times with an iterator costs three walks.

## The trap in both forms

Neither form tolerates a change to the tree between two values. The iterator's stack holds nodes, and a removal that rewires one of them makes the stack a record of a tree that no longer exists. The eager form's list is a snapshot, so it keeps answering with the old order, which is worse: the answers are stale but never wrong-looking. A caller that mutates a tree while iterating it is asking a question neither form answers.

## What the second practice problem adds

A peek is the same idea one step further: the caller wants to see the next value without consuming it. The iterator remembers one value and hands it back on the following `next`, so the cost is one reference and the invariant is that the remembered value, when there is one, is the next value.

![Diagram: lazy and eager](../diagrams/it-lazy.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The caller asks for a value] --> B[Lazy reads the left edge only]
  B --> C[Eager reads the whole tree first]
  C --> D[Both emit the same order]
```

</details>

## Where to read next

[The stack](it-stack.md) explains what the lazy form keeps, and [the forms](../comparisons/it-forms.md) sets the three readings side by side.
