[Stack](../README.md) | [Repository root](../../README.md)

# Practice for the previous greater row

## What the row already holds

The row's own question is the previous greater position for every position, and both routes for it are complete here, so no practice slot is spent on the plain version. The two picks are the same stack used for a cost and for a pair of bounds.

## Pick one: 1130 Minimum Cost Tree From Leaf Values, Medium

An array of leaf values, and the answer is the smallest sum of the products at the internal nodes of a binary tree whose leaves are the array in order. The official examples are six, two, four answering thirty two, and four, eleven answering forty four, and the method name mctFromLeafValues follows the official template. The official statement is at https://leetcode.com/problems/minimum-cost-tree-from-leaf-values/.

The lesson is a decreasing stack of leaves with a sentinel above them. A leaf that is popped is charged its value times the smaller of its two neighbours, which are the top of the stack and the arriving leaf, so one pop settles a leaf against both sides at once. The sentinel closes the leaves that never meet a greater value.

## Pick two: 2281 Sum of Total Strength of Wizards, Hard

An array of strengths, and the answer is the sum over every subarray of its smallest value times its total, modulo one billion and seven. The official examples are one, three, one, two answering forty four, and five, four, six answering two hundred and thirteen, and the method name totalStrength follows the official template.

The lesson is two passes of the same stack. The first gives every position the nearest strictly smaller value to its left, and the second, walking from the right, gives the nearest smaller or equal value to its right. Those two bounds say exactly which subarrays have this position as their leftmost smallest value. Prefix sums and a prefix of the prefix sums then add the totals of all of them in one step per position.

## How the two fit the row

Both keep a decreasing stack and both pop with the same comparison the row uses, which is that a value not greater cannot answer.

- 1130 charges a popped leaf against the smaller of two neighbours, which is the row's previous greater value and the next greater value together.
- 2281 bounds a wizard with the previous strictly smaller value and the next smaller or equal value, which is the row's rule mirrored, and it is the reason both comparisons appear in one problem.
- Neither is the row's own question, and each page says plainly which part of the row it uses.

## What to do

1. Walk 1130 with a stack of leaves and check the official examples by hand before running anything.
2. Walk 2281 with the two passes and check both official examples by hand.
3. Change 2281's comparisons to see why the strictness differs on each side, and say why the answer would double count without it.
4. Change 1130's sentinel to a check for an empty stack and say why the sentinel is shorter.

![Diagram: 1130 charges each popped leaf](../diagrams/pg-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1130 charges each popped leaf"]
 A --> B["2281 bounds each wizard"]
 B --> C["Both pop what cannot answer"]
```

</details>

