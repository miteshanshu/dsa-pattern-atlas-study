[Trees](../README.md) | [Repository root](../../README.md)

# Keeping two positions aligned

## The idea

The walk carries two references instead of one. At every step it holds a node of the first tree and a node of the second, and it moves both in the same direction. The two references are the state, so the recursion needs no other argument.

## The three exits

Each step answers in one of three ways, in this order:

- If both references are empty, the pair matches.
- If only one is empty, the pair does not match, because the shapes differ.
- If the two values differ, the pair does not match, because the values differ.

Only when none of those fires does the walk recurse, and then it does so twice, once for the left pair and once for the right.

## Why the sides stay the same

The question is about the same shape in the same place, so the left child of one tree belongs with the left child of the other. Swapping them would answer whether the trees are mirrors of each other, which is the previous row's question, and a tree can be its own mirror without being equal to its copy.

## Counting the pairs

The walk counts one pair per call, including the calls where both references are empty. That is why a copy of the six-node lesson tree costs thirteen pairs: six real positions and seven empty ones. Counting only the real positions would understate the work the recursion actually does, and the empty pairs are the ones that prove the shapes agree.

## The same walk as a search

The subtree question reuses the walk unchanged. One outer pass visits every node of the large tree, and at each node it starts the walk against the small tree. The first start that matches answers true. Nothing about the inner walk changes; only how often it is started.

![Diagram: the two positions](../diagrams/sim-pairing.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Two positions] --> B[Same side each time]
  B --> C[Both empty passes]
  C --> D[One empty fails]
  D --> E[Values compared next]
```

</details>
