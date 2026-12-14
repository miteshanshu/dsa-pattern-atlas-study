[Trees](../README.md) | [Repository root](../../README.md)

# What a paired walk costs

## Pairs, not nodes

The unit of work is a pair: one call of the walk with two references. A pair costs a constant amount, so the cost of the whole check is the number of pairs it visits.

## A true answer pays for every position

When the two trees are the same, the walk visits every position of both trees, including the empty places below the leaves. The six-node lesson tree has six real positions and seven empty ones, so its copy costs thirteen pairs. That is linear in the size of the smaller tree.

## A false answer pays only down to the difference

A mismatch ends the walk at the pair where it is found, so the cost is the number of pairs above that place, plus one. The lesson tree with its last leaf changed costs eleven pairs, because the difference sits in the deepest leaf of the right subtree. A difference at the second pair costs two.

The order of the comparisons decides which difference is found first. The walk compares the values before it recurses, so a pair that differs stops the walk without looking below it.

## Space

The walk holds one path of pairs at a time, so the extra space is the height of the smaller tree. Nothing is stored per node, and no queue is built.

## The subtree case

The subtree question runs the same walk once per node of the large tree in the worst case, so the cost is the size of the large tree times the size of the small one in the worst case, and much less in practice because most starts fail at the first pair.

![Diagram: what a pair costs](../diagrams/sim-cost.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One pair per position] --> B[A difference stops it]
  B --> C[A copy pays every pair]
  C --> D[Height for the stack]
```

</details>
