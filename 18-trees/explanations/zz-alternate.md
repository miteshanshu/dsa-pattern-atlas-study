[Trees](../README.md) | [Repository root](../../README.md)

# Where the direction comes from

## One rule, two outputs

A zigzag walk has one rule and one place it acts: the level number decides the direction, and the direction decides how the level is written once it has been read. Nothing about the queue changes.

- Level 0 is written left to right.
- Level 1 is written right to left.
- Level 2 is written left to right again.

So the direction is a function of the level's position, not of the tree's shape and not of the values.

## Why the level number is enough

The queue already guarantees that a pass reads exactly one level in left to right order, because children are pushed left before right. That means the only thing missing for the zigzag answer is the decision to write an odd level backwards, and the level's position in the answer is exactly what the walk already tracks.

## What it looks like on the lesson tree

The six-node tree gives levels [[1], [2, 3], [4, 5, 6]]. Level 1 is the only odd one, so it is written backwards as [3, 2] and the answer is [[1], [3, 2], [4, 5, 6]].

## Where it goes wrong

- Using the number of nodes seen so far instead of the level number, which drifts as soon as a level has more than one node.
- Reversing based on the queue's size, which is a width and not a position.
- Forgetting that the first level counts as level zero, so the second level is the one that turns.

![Diagram: the level number decides](../diagrams/zz-alternate.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read the level from the queue] --> B[The level number says the direction]
  B --> C[Odd levels are written backwards]
  C --> D[Even levels stay as they read]
  D --> E[Add the level and go on]
```

</details>
