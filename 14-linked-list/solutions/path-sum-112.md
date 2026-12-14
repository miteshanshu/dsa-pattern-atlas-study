[Linked List](../README.md) | [Repository root](../../README.md)

# 112 Path Sum

## What the problem asks

A tree, a target sum, and a yes or no: is there a root to leaf path whose values add to the target. The tree holds between zero and five thousand nodes, values and the target are between minus a thousand and a thousand, and an empty tree answers false. The official statement is at https://leetcode.com/problems/path-sum/ and the method name hasPathSum is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Carry what is left of the target rather than a running total, so the question at a leaf is whether nothing is left.

</details>

<details>
<summary>Hint two</summary>

A leaf is a node with no children, and that is the only place the answer can become true.

</details>

<details>
<summary>Hint three</summary>

An empty tree is not a path of length zero, so it answers false before any subtraction happens.

</details>

## The solution

The walk takes the remaining target. At each node the node's value is subtracted, and if the node has no children the answer is whether the remainder is zero. Otherwise the walk tries the left child and, if that fails, the right one.

Writing the carry as what is left removes the need to pass a total alongside the target, and it makes the leaf test a comparison with zero rather than a comparison of two numbers.

![Diagram: Subtract down, test zero at the leaf](../diagrams/fl-solution-112.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Subtract as you descend"]
 A --> B["At a leaf, is it zero"]
 B --> C["Try left, then right"]
 C --> D["Empty is false"]
```

</details>

## Cost

One visit per node in the worst case, so time is the node count, and the extra space is the recursion depth. The short circuit on the left child can stop early, which does not change the worst case.

## What it teaches the row

The flatten has to decide, at each node, whether the work below it is finished, and this problem is that decision in its simplest form: carry the state down, and read it at the bottom. The empty tree case is the one worth keeping, because a missing node is not a zero length path in either problem.
