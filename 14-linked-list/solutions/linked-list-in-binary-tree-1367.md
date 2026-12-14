[Linked List](../README.md) | [Repository root](../../README.md)

# 1367 Linked List in Binary Tree

## What the problem asks

A binary tree and a chain, and the answer is whether the chain appears in the tree as a downward path: a run of nodes from some node down through children, matching the chain in order. The official examples are the chain `[4,2,8]` answering true, the chain `[1,4,2,6]` answering true in the same tree, and the chain `[1,4,2,6,8]` answering false. The official statement is at https://leetcode.com/problems/linked-list-in-binary-tree/ and the method name isSubPath is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

A match can start at any node of the tree, so the tree walk has to try every node, not only the root.

</details>

<details>
<summary>Hint two</summary>

Separate the two questions: does the chain match starting here, and does it match somewhere below. The first is one helper, the second is the recursion over the tree.

</details>

<details>
<summary>Hint three</summary>

When the chain runs out, the match has succeeded, so an empty chain is true. That base case is what lets a chain that ends in the middle of the tree count.

</details>

## The solution

Two recursions, one inside the other. The inner one takes the chain and a tree node and asks whether the chain matches from that node downward: true when the chain is empty, false when the node is empty, otherwise the values must agree and either child may continue the match. The outer one asks that question at the current node, and if it fails, asks the same question of the left subtree and then the right.

The inner recursion tries both children at every step, which is why a downward path may bend: the chain does not have to follow one side of the tree.

![Diagram: Match here, then below](../diagrams/cl-solution-1367.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk the tree"]
 A --> B["Try a match at each node"]
 B --> C["Follow left or right"]
 C --> D["A spent list is a match"]
```

</details>

## Complexity

In the worst case the match helper is started at every node and each start walks up to the chain length, so time is the tree node count times the chain length. The extra space is the two recursion depths added together, which is bounded by the tree height plus the chain length.

## Where it goes wrong

- Trying the match only at the root, which fails the second official example.
- Following only one child in the match helper, which turns the downward path into a single branch.
- Returning false when the chain is empty, which rejects a chain that ends partway down the tree.
- Treating a tree node that runs out before the chain does as a match.
