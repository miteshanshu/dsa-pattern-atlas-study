[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one threaded walk

## The tree

The lesson tree is a balanced search tree of fifteen values, one to fifteen, so its inorder is the values in order and its height is four.

## The threads

| Thread | From | To |
| --- | --- | --- |
| 1 | one | two |
| 2 | three | four |
| 3 | five | six |
| 4 | seven | eight |
| 5 | nine | ten |
| 6 | eleven | twelve |
| 7 | thirteen | fourteen |

Each thread runs from the rightmost node of a left subtree back to the node above it. Seven nodes have a left subtree, so seven threads are made, and each is given back when the walk returns.

## The steps

The walk takes twenty-two outer steps: fifteen to read the nodes, and seven more because each node with a left subtree is met twice, once to make its thread and once to clear it.

## A right chain

A right chain has no left child anywhere, so the walk reads each node and moves right: seven steps, no threads, and the order is the chain itself.

## A left chain

A left chain of three makes a thread from the deepest node back to the middle one and another from the middle back to the root: two threads, five steps, and the order is the chain reversed.

## What the ledger shows

The threads are the walk's memory, and there are exactly as many as there are nodes with a left subtree. The tree is unchanged at the end, which the walk checks by comparing its shape before and after.

![Diagram: the threads in order](../diagrams/mor-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Seven nodes have a left subtree] --> B[Seven threads]
  B --> C[Each is given back]
  C --> D[Twenty-two steps for fifteen nodes]
```

</details>
