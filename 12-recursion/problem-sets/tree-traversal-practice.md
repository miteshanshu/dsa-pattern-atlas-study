# Tree Traversal Practice

[Recursion](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records. All three were free to read when I checked, and none was used in either repository before this row. The saved records carry no Java method templates, so the method names follow the official problem names, and no online verdict is claimed.

- [144 Binary Tree Preorder Traversal](https://leetcode.com/problems/binary-tree-preorder-traversal/) (Easy): return the preorder values of a tree.
- [113 Path Sum II](https://leetcode.com/problems/path-sum-ii/) (Medium): return every root-to-leaf path whose values add to a target.
- [1325 Delete Leaves With a Given Value](https://leetcode.com/problems/delete-leaves-with-a-given-value/) (Medium): remove the leaves that hold a target value, and the nodes that become such leaves, and return the root.

Honest edges. No Hard problem was selected, and this page says so on purpose. The one Hard tree problem I found that was free and unused in both repositories is 1932 Merge BSTs to Create Single BST, and its input can hold a very large number of trees, so a recursive solution could go deep in Java. I did not test that depth, so I did not use the problem. Problem 144 fits the lesson exactly, and it is the plain walk. Problem 113 fits well, because it carries a path down and undoes it on the way up. Problem 1325 fits well, because the work goes after both calls. Problem 144 asks for an iterative version as a follow-up, and the oracle in the tests is that version, so for 144 the oracle checks the order and not the idea of the recursion. The oracles for 113 and 1325 are different methods: a stack of partial paths, and repeated removal of leaves until none is left. Depth matters here. Problem 113 allows 5000 nodes, so a chain can be 5000 deep. In this build, with the default stack of the main thread, the solution handled a chain of 4000 and overflowed at 8000, and it was not measured in between. The tests run the chain of 5000 on a thread with a 64 MB stack and say so. None of the three was submitted to an online judge.

![Diagram: the practice set](../diagrams/tree-traversal-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["144: the plain walk, Easy"] --> B
 B["113: carry the path and undo it"] --> C
 C["1325: decide after both calls"] --> D
 D["No Hard problem, and why"] --> E
 E["Hints below, solutions at the end"]
```

</details>

## Hints

### 144 Binary Tree Preorder Traversal (Easy)

<details>
<summary>Hint 1</summary>
Write the preorder of a tree with one node, and of a tree with a root and one left child.
</details>

<details>
<summary>Hint 2</summary>
What does a call do for a missing node? What does it do first for a node that exists?
</details>

<details>
<summary>Hint 3</summary>
A call returns at once for a missing node. Otherwise it adds the value, then calls for the left child, then for the right child. The list is shared by all calls.
</details>

### 113 Path Sum II (Medium)

<details>
<summary>Hint 1</summary>
A path ends at a leaf, which is a node with no child. A node with one child is not a leaf.
</details>

<details>
<summary>Hint 2</summary>
Carry the path so far and the sum that is still needed. What must a call do to the path before it returns?
</details>

<details>
<summary>Hint 3</summary>
A call adds its value to the path and subtracts it from the sum that is needed. At a leaf, it records a copy of the path if the sum needed is now 0. Before returning it removes its value from the path. Without the copy, every recorded path would change later.
</details>

### 1325 Delete Leaves With a Given Value (Medium)

<details>
<summary>Hint 1</summary>
Which nodes can you decide about first, and which only after their children?
</details>

<details>
<summary>Hint 2</summary>
What should a call return so that its parent can drop it?
</details>

<details>
<summary>Hint 3</summary>
A call first cleans the left subtree and the right subtree and stores what they return as the children. Then, if the node has no child and holds the target value, it returns nothing, and otherwise it returns itself. A parent that has just lost its last child is then looked at after them, so one walk is enough.
</details>

## Order

Do 144 first, since it is the walk itself. Then 113, where a path is carried down and undone. Then 1325, where the work goes after the calls and the call returns a node. The [ledger](../worked-examples/tree-traversal-ledger.md) works small cases by hand, and the three solutions ([144](../solutions/binary-tree-preorder-traversal-144.md), [113](../solutions/path-sum-ii-113.md), [1325](../solutions/delete-leaves-with-a-given-value-1325.md)) embed the byte-for-byte sources the harness checks.
