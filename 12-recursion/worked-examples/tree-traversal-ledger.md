# Ledger: the walks of the lesson and the three problems

[Recursion](../README.md) | [Repository root](../../README.md)

Every number below was computed by running the classes and checked by hand against the rules of the lesson. The demo output is saved in the review evidence of this row.

## The lesson trees

- `1` with children `2` and `3`: 3 nodes, height 2, 7 calls. Preorder `1 2 3`, inorder `2 1 3`, postorder `2 3 1`.
- The trace of that tree is `enter 1`, `enter 2`, `between 2`, `leave 2`, `between 1`, `enter 3`, `between 3`, `leave 3`, `leave 1`. That is 9 events, 3 for each node.
- `1` with a right child `2` that has a left child `3`: height 3, 7 calls. Preorder `1 2 3`, inorder `1 3 2`, postorder `3 2 1`.
- The larger tree `1 2 3 4 5 null 8 null null 6 7 9`: 9 nodes, height 4, 19 calls.
  - Preorder: `1 2 4 5 6 7 3 8 9`
  - Inorder: `4 2 6 5 7 1 3 9 8`
  - Postorder: `4 6 7 5 2 9 8 3 1`
- A missing tree: an empty list and 1 call.
- A chain of 100 nodes makes 201 calls, a chain of 3000 makes 6001, and a chain of 5000 makes 10001.

## Problem 144 Binary Tree Preorder Traversal

The official examples give `1 2 3` for the tree `1 null 2 3`, `1 2 4 5 6 7 3 8 9` for the larger tree, and an empty list for an empty tree. A single node gives its own value. Hand check for the first example: the root adds 1, its left child is missing, its right child 2 adds 2 and then its left child 3 adds 3. That is 3 values from 7 calls.

## Problem 113 Path Sum II

The tree `5 4 8 11 null 13 4 7 2 null null 5 1` has 10 nodes and 5 leaves. The path sums to the leaves are 27 for `5 4 11 7`, 22 for `5 4 11 2`, 26 for `5 8 13`, 22 for `5 8 4 5` and 18 for `5 8 4 1`. For target 22 the answer is `5 4 11 2` and `5 8 4 5`, in that order, which is the official example. The walk makes 11 calls, because a leaf makes no call for its missing children, and it makes 2 copies of the path. The tree `1 2 3` with target 5 has leaf sums 3 and 4, so the answer is empty. The tree `1 2` with target 0 gives an empty answer, since the only leaf has sum 3.

## Problem 1325 Delete Leaves With a Given Value

- The tree `1 2 3 2 null 2 4` with target 2 has 6 nodes and gives `1 null 3 null 4`. The leaf 2 under 2 goes, then that 2 is a leaf and goes, and the leaf 2 under 3 goes. That is 3 removals and 3 nodes left, in one walk of 13 calls.
- The tree `1 3 3 3 2` with target 3 gives `1 3 null null 2`. The two leaves with value 3 go. The left 3 keeps its child 2, so it stays.
- The tree `1 2 null 2 null 2` with target 2 is a chain of 4 nodes. It gives `1`. A method that removes leaves again and again needs 3 rounds. The recursion needs one walk, because a node is looked at after its children.

![Diagram: the ledger](../diagrams/tree-traversal-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Lesson: 3 nodes, 7 calls"] --> B
 B["144: 3 values, 7 calls"] --> C
 C["113: 10 nodes, 11 calls, 2 paths"] --> D
 D["1325: 6 nodes, 13 calls, 3 removed"]
```

</details>

