[Trees](../README.md) | [Repository root](../../README.md)

# The bounds that travel up

## The same shape, different fact

A search tree is checked with the same bottom-up shape and a different number. Each subtree returns the lowest and highest value it contains, and the node above uses those two numbers to confirm that its left side sits entirely below its value and its right side entirely above it.

That is stronger than comparing a node with its own children, which is the mistake the second official example is built to catch: a value deep in a right subtree can be smaller than an ancestor and still be larger than its own parent.

## Why the ranges work

If the left subtree's highest value is below the node, then every value in it is below the node, because the highest is the largest of them. The same argument holds on the right. Applying that at every node from the leaves up is exactly the definition of a search tree.

## What the counters say

On the lesson tree the check reports six visits and a false answer, because the in-order reading is four, two, five, one, three, six, which is not increasing. On a left chain of three, two, one it reports true, because every left value sits below its parent.

## Where it goes wrong

- Comparing each node only with its children, which misses a deep value that is out of order.
- Allowing equal values, when the definition is strict.
- Returning only one end of the range, so one side cannot be checked.
- Passing a range down but forgetting to tighten it at each step.

![Diagram: ranges up, failure up](../diagrams/bal-bounds.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Ask each subtree for its lowest and highest value] --> B[The left side must sit below the node]
  B --> C[The right side must sit above it]
  C --> D[Return this subtree's own range]
  D --> E[Fail once, and the failure travels up]
```

</details>
