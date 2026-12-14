[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for listing paths

## Two problems, two outputs

Both problems build a root-to-leaf path on the way down and undo it on the way back, and they differ in what they keep.

- [988, Smallest String Starting From Leaf](../solutions/smallest-string-starting-from-leaf-988.md) asks for the smallest word read from a leaf back to the root.
- [2096, Step-By-Step Directions From a Binary Tree Node to Another](../solutions/step-by-step-directions-from-a-binary-tree-node-to-another-2096.md) asks for the shortest route between two nodes as left, right and up steps.

## How to work them

For 988, the walk adds each node's letter in front of the reading it passes down, so a leaf already holds the word from the leaf to the root. The answer is the smallest of those words, and the shorter word wins when one is a prefix of the other.

For 2096, record the steps from the root to the start and from the root to the destination. The shared prefix is the part both routes have in common, so the answer goes up once per remaining start step and then follows the remaining destination steps.

## Order

Do 988 first, because one walk produces every word and the comparison is the whole answer. Then do 2096, where two walks are needed and the shared prefix is what turns them into one route.

## What to watch

- 988 must put the current letter in front, not at the end.
- 988 must compare whole words, not lengths.
- 2096 must drop the shared prefix before writing any step.
- 2096 must write one up step per remaining start step, not one per node.

![Diagram: the two outputs](../diagrams/walk-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[988 reads each path backwards] --> B[2096 keeps only the steps]
  B --> C[Both build a path on the way down]
  C --> D[Both unwind it on the way back]
```

</details>
