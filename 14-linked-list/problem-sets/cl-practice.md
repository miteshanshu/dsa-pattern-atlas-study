[Linked List](../README.md) | [Repository root](../../README.md)

# Practice for the clone row

## What the row already holds

The row's own problem, 138 Copy List with Random Pointer, is already in this chapter's solution set, so no practice slot is spent on it. The two picks below walk links, which is what the row trains, and neither clones a random chain, which the practice page says plainly.

## Pick one: 203 Remove Linked List Elements, Easy

A chain and a value, and the answer is the same chain with every node holding that value removed. The official examples are `[1,2,6,3,4,5,6]` with value six answering `[1,2,3,4,5]`, an empty chain answering empty, and seven sevens with value seven answering empty.

The lesson is the dummy node in front: a node before the head makes the head removable by the same code as any other node, so no case is special. The official statement is at https://leetcode.com/problems/remove-linked-list-elements/ and the method name removeElements follows the official template.

## Pick two: 1367 Linked List in Binary Tree, Medium

A binary tree and a chain, and the answer is whether the chain appears in the tree as a downward path. The official examples are the chain `[4,2,8]` answering true in the tree `[1,4,4,null,2,2,null,1,null,6,8]` with its further nodes, the chain `[1,4,2,6]` answering true in the same tree, and the chain `[1,4,2,6,8]` answering false.

The lesson is that a match can start at any node: try the match at the current node, and if it fails try the same chain at the left child and at the right child. A chain that has run out is a match, which is the base case that makes the recursion stop. The official statement is at https://leetcode.com/problems/linked-list-in-binary-tree/ and the method name isSubPath follows the official template.

![Diagram: Two problems that walk links](../diagrams/cl-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["203 drops matching nodes"]
 A --> B["1367 matches down a tree"]
 B --> C["Both walk links only"]
 C --> D["Neither clones a random list"]
```

</details>

## How the two fit the row

Both problems walk a chain one link at a time, which is the row's subject, and both are about what a walk remembers: 203 remembers the node before the one it is looking at, and 1367 remembers how much of the chain is still unmatched. Neither clones a random chain, and neither needs a map, so they practice the walking and not the copying.

## What to do

1. Write 203 with a dummy node and check the three official examples by hand before running anything.
2. Write 1367 with the match helper and check that an exhausted chain returns true.
3. Change 203 to remove the head without a dummy and count the cases you had to add.
4. Change 1367 to try only the root and see which official example fails.
