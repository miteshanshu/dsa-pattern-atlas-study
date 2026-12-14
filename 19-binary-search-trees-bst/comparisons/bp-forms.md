[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Two readings, two array forms

## The two readings of the rule

| Reading | Cost | Accepts |
| --- | --- | --- |
| Cheap, children | one per node | a wrong shape |
| Bounded, interval | one per node | only the rule |

Both readings visit every node once, so the choice is not about speed. It is about what the answer means: the cheap reading answers a question about three nodes, and the bounded reading answers the question the rule actually asks.

## The two array forms

A level-order array with holes is the form a judge prints, and it can be read two ways.

| Form | A hole | Shape it can build |
| --- | --- | --- |
| Slot | keeps its slot | any shape whose holes are leaves |
| Queue | is skipped | any shape at all |

The slot form is the one an array-backed heap uses, where a child's position is arithmetic. The queue form is the one a judge uses, where the array is just a printout of a shape.

## Which to use

Use the bounded reading for any question about whether a shape obeys the rule, and for the first node that breaks it. Use the cheap reading only when the question is deliberately local, such as whether a node sits between its own two children.

For the array, read the form the source used. A judge prints the queue form, so its arrays are built with the queue builder. An internal test that wants a hole kept uses the slot builder, and the slot builder refuses an array whose value hangs below a hole, which is the signal that the array was never in the slot form.

![Diagram: the two array forms](../diagrams/bp-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[An array keeps every slot] --> B[A hole leaves a slot empty]
  B --> C[A queue skips the holes]
  C --> D[The next value fills the next room]
  D --> E[The same array can mean two shapes]
  E --> F[Pick the form the source used]
```

</details>

## Where to read next

[The interval](../explanations/bp-bounds.md) writes the bounded reading in full, and [the ledger](../worked-examples/bp-ledger.md) records what each reading costs on the lesson tree.
