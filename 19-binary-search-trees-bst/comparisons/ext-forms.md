[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The loop, the recursion and the walk

## Two forms of one edge

| Form | Space | Counts |
| --- | --- | --- |
| Loop | one reference | one step per edge |
| Recursion | the edge length | one step per edge |

Both follow the same child until it is missing and both report the same value with the same count. The difference is where the pending references live, which matters only on a tree that may be a chain.

## An edge against a walk

| Question | Reads | Cost |
| --- | --- | --- |
| Smallest or largest | one edge | its length |
| Both ends | two edges | their lengths |
| Everything in order | every node | the size |

The edge is the cheapest question a search tree can answer, because the rule has already ruled out every other node. A walk answers many questions at once but reads the whole tree to do it.

## Choosing

- Use the edge for the extremes, and refuse an empty tree rather than returning a placeholder.
- Use the loop when the tree may be a chain, because the recursion then goes as deep as the tree is tall.
- Use the walk when the question is about the order rather than about one end.
- Remember that one end can be free when the root is that end, so the two costs are not symmetric.

![Diagram: the two forms](../diagrams/ext-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A loop moves one reference] --> B[A recursion calls one child]
  B --> C[Both follow one edge]
  C --> D[Both cost its length]
  D --> E[Neither visits the other side]
```

</details>

## Where to read next

[The chain](../explanations/ext-chain.md) shows the two costs on one tree, and [the ledger](../worked-examples/ext-ledger.md) records the counts of every form.
