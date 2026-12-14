[Linked List](../README.md) | [Repository root](../../README.md)

# 1022 Sum of Root To Leaf Binary Numbers

## What the problem asks

A binary tree whose nodes hold zero or one has to be summed over its root to leaf paths, with each path read as a binary number from the root down. The tree holds between one and a thousand nodes. The official statement is at https://leetcode.com/problems/sum-of-root-to-leaf-binary-numbers/ and the method name sumRootToLeaf is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

A path's number can be built as the walk descends: shift what is carried left one place and add the node's bit.

</details>

<details>
<summary>Hint two</summary>

The number is complete at a leaf, so that is where it joins the sum.

</details>

<details>
<summary>Hint three</summary>

Carry the value down rather than returning a value up, so no path has to be stored.

</details>

## The solution

The walk takes the value read so far and the node. At each node the value is shifted left one place and the node's bit is added. At a leaf that value is added to the total and the walk stops, because there is nothing below to read.

The total is a field rather than a returned value, which keeps the recursion to one carried number and no combining step. The problem states the answer fits in a thirty two bit integer, and the largest path a thousand nodes deep would not, so the stated bound is what the code relies on.

![Diagram: Shift, add the bit, add at the leaf](../diagrams/fl-solution-1022.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Carry the number down"]
 A --> B["Shift left, add the bit"]
 B --> C["At a leaf, add it in"]
 C --> D["Return the total"]
```

</details>

## Cost

One visit per node and one shift and add per node, so time is the node count and the extra space is the recursion depth. Nothing is stored per path.

## What it teaches the row

This is the carry the flatten uses, written as a problem. The flatten carries the place a run will be joined into as it descends a level, and this problem carries a number; both are state that only makes sense on the way down, and both are read at the bottom.
