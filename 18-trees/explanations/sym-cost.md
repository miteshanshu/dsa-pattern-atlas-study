[Trees](../README.md) | [Repository root](../../README.md)

# What the mirror check costs

## The best case is one pair

The first pair is the root's two children. If their values differ, or only one of them exists, the answer is false and nothing below is visited. That is why the lesson tree answers after a single comparison.

## The worst case is every pair

A tree that really is a mirror is walked to its leaves, and the number of pairs compared is the number of node positions, so the cost is linear in the nodes. Every pair is compared once, and an empty pair costs one comparison and no recursion.

## The space is one path

The recursion is depth first, so the call stack holds one root-to-leaf path at a time, which is the height of the tree. The check builds nothing else, so there is no queue and no map.

## Where it goes wrong

- Assuming a false answer is always cheap: a tree that differs only at the leaves costs the whole walk.
- Counting nodes instead of pairs when the counters are reported.
- Using a queue, which needs the widest level rather than the height.

![Diagram: the two ends of the cost](../diagrams/sym-cost.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A mismatch stops at once] --> B[A mirror costs every pair]
  B --> C[The walk holds one path]
  C --> D[Space is the height]
```

</details>
