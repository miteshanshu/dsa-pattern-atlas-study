# The order as a side effect

[The row itself](../notes/12-cycle-detection-in-directed-graph.md) · [Chapter 24](../README.md)

![Diagram: the order as a side effect](../diagrams/dircycle-order.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Peel a vertex"] --> B["Append it to the order"]
    B --> C["Every edge points forward"]
    C --> D["Or the order stays short"]
```

</details>

## Why the peel writes an order

Each vertex is taken only when everything pointing at it has already been taken, so appending it to a list as it leaves produces a sequence in which every edge goes forward. That sequence is a topological order, and it costs one array to keep.

The colour walk could produce one too, by appending a vertex when it is painted black and reversing the list at the end. That works and it is one more thing to explain, which is why the row's second problem uses the peel.

## The short order

When the graph holds a cycle, the peel cannot take every vertex, so the array it fills is short. The row's code answers an empty array in that case rather than the partial order, because the statement asks for an order of all the courses or none of them.

The count of placed vertices is the test, and it is the same number the cycle question reads. Nothing else has to be checked.

## The order is not unique

Several orders respect the same edges, and the statement accepts any of them. The row's demo prints one, and its tests check that every edge points forward rather than comparing the array to a fixed sequence.

That distinction matters when a solution is compared with a judge: a statement that says "any valid order" is satisfied by the peel's order whatever the queue's order of equal candidates happens to be.

## Reading a statement

A statement that asks whether the courses can all be taken is the cycle question. A statement that asks for an order is the peel with its output kept. A statement that asks for the number of courses that can be finished is the length of the peel.

All three are one walk, and the row's practice pair is the first two, which is why they are paired rather than spread across rows.
