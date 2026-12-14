[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The loop, the recursion and the walk

## Three ways to the two answers

| Form | Steps on the lesson tree | Space |
| --- | --- | --- |
| Loop with a candidate | one per level | one reference |
| Recursion with a candidate | one per level | the height |
| Walk in order, then look | one per node | the height |

The loop and the recursion compare the same nodes and keep the same candidate, so they report the same steps. The walk answers both questions for every target at once and costs the whole tree to do it, which is worth it only when many targets are asked of one tree.

## One question against two

| Question | Descents | Steps |
| --- | --- | --- |
| The floor only | one | the path |
| The ceiling only | one | the path |
| Both | two | twice the path |

The two descents of one target follow the same nodes and differ only in the candidate they keep, so a single pass can answer both. The row keeps them apart because each one is easier to read on its own, and the demonstration prints the two counts side by side.

## The same question on an array

A sorted array has the same order without the links, so the floor and the ceiling become the boundaries of the value's range: the first position not below it and the first position above it. Both are found by halving the range, which is the array form of the descent.

- Use the descent on a tree, and halving on an array.
- Use a walk only when many targets are asked of one tree.
- Never return a placeholder for a missing answer.

![Diagram: three forms and an array](../diagrams/fc-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The loop keeps one candidate] --> B[The recursion keeps it down the calls]
  B --> C[Both cost one comparison per level]
  C --> D[A walk answers every target at once]
  D --> E[An array halves instead of descending]
```

</details>

## Where to read next

[Why the candidate is kept](../explanations/fc-candidates.md) takes the descent apart, and the [note](../notes/09-floor-and-ceil.md) holds the counters.
