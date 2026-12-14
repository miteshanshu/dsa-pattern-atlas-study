[Queue](../README.md) | [Repository root](../../README.md)

# Three Ways to Read the Rows

## A queue with the width read first

- The queue holds one row, its size is that row's width, and a pass takes exactly that many nodes.
- Children queue behind the pass's own boundary, so the next row is waiting when the pass ends.
- Every node is queued once and taken once, so the walk is linear in the tree.
- This is the walk this row teaches, and the one the guide's template implementation writes.

## A depth walk that drops values into their depth

- Descend the tree without a queue, carrying the depth of each node as an argument.
- Write each value into the list for its depth, creating that list the first time the depth is reached.
- The lists come out in depth order for free, because a descent reaches depth zero before depth one.
- It costs the same time and no queue at all, but it leans on the recursion instead, and its memory is the tree's height rather than its width.
- It is the right shape when the rows are only wanted once and the tree is not too deep, which is why it makes a good oracle for the tests.

## A queue of rows

- Keep the current row as a list, queue it whole, and build the next row as a second list while taking it.
- When the current row is used up, swap the two lists and go again.
- Each node still enters and leaves one container once, so the cost is the same, and the rows are written out as lists rather than grown one value at a time.
- It is a fair way to write it when each row has to be handed on whole, such as when a row is processed by something else before the next is built.

## Which is which

- The queue with a width is the plainest form of the walk, and the one to write from memory.
- The depth walk is the same rows without a queue, and it answers the same question by a different route.
- The queue of rows is the width version with the boundary made explicit as a container.

## What all three keep

All three agree on every row and on the order inside each row, and the tests compare the walk with the depth oracle on hundreds of random trees. They differ only in where the boundary is kept and what the memory grows with.

![Diagram: three ways, one set of rows](../diagrams/lo-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A queue gives rows"]
 A --> B["A depth walk gives depths"]
 B --> C["Both agree on every row"]
```

</details>
