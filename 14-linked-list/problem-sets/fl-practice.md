[Linked List](../README.md) | [Repository root](../../README.md)

# Practice: Carry a Value Down a Tree

## What this set is for

The row's route is a depth first walk that carries state down as it descends and uses it at the leaves. The two problems here practise exactly that part: a value is carried down a tree, updated at each node, and read at a leaf. Neither problem flattens a chain, and this page says so plainly rather than pretending otherwise.

Both are free on LeetCode, Easy, and neither is used anywhere else in this repository or in the handbook.

![Diagram: Two problems that carry state down](../diagrams/fl-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1022 sums path numbers"]
 A --> B["112 asks for a target sum"]
 B --> C["Both carry state down"]
 C --> D["Neither flattens a chain"]
```

</details>

## Easy: 1022 Sum of Root To Leaf Binary Numbers

Each node holds a zero or a one, and every root to leaf path reads as a binary number whose most significant bit is the root. The answer is the sum of those numbers. The tree holds between one and a thousand nodes. The official examples are the tree one zero one zero one zero one answering twenty two, because the four paths read four, five, six and seven, and a single zero answering zero.

The carried value is the number read so far: shift it left one place and add the node's bit, and at a leaf that value is one of the terms of the sum. That is the same shape as the flatten's splice, where what is carried down a level is the place the run will be joined into.

Read [the solution](../solutions/sum-of-root-to-leaf-binary-numbers-1022.md) after trying it. The problem is at https://leetcode.com/problems/sum-of-root-to-leaf-binary-numbers/

## Easy: 112 Path Sum

A tree and a target are given, and the answer is whether some root to leaf path adds up to the target. The tree holds between zero and five thousand nodes, values and the target are between minus a thousand and a thousand, and an empty tree answers false. The official examples are the tree five four eight eleven thirteen four seven two one with target twenty two answering true, the tree one two three with target five answering false, and an empty tree with target zero answering false.

The carried value is the target minus what the path has used so far, and at a leaf the question is whether nothing is left. Writing it that way removes the need to hold a running total beside the target.

Read [the solution](../solutions/path-sum-112.md) after trying it. The problem is at https://leetcode.com/problems/path-sum-112/

## What to notice in both

- The state is carried down the descent, not returned up it, which is what a depth first walk makes natural.
- A leaf is where the carried value is read, and both problems define a leaf as a node with no children.
- The empty tree is a real case in 112 and answers false, which is not the same as a path of length zero.
- Neither problem has a child link to splice, so neither is a flatten.

## Where the row's own problem lives

The row's own problem is the multilevel flatten, and this repository already holds it in the chapter's solution set at [Flatten a Multilevel Doubly Linked List](../solutions/flatten-a-multilevel-doubly-linked-list-430.md), so no practice slot is spent on it here.
