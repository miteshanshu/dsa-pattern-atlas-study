[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 19. Largest BST in Binary Tree

## The problem in one line

The largest search tree inside a binary tree is found from the leaves up, because whether a subtree is a search tree is decided by what its two children report, not by anything above it.

## What a subtree has to report

A node is a search tree when both of its subtrees are search trees and its own value sits strictly between the largest value of the left subtree and the smallest of the right one. So each call returns four facts about its own subtree.

| Fact | Why the parent needs it |
| --- | --- |
| Whether it is a search tree | a parent cannot be one unless both children are |
| How many nodes it holds | the largest size is the answer to one question |
| Its smallest value | the parent's own value must be below the right subtree's smallest |
| Its largest value | the parent's own value must be above the left subtree's largest |

An empty child reports itself as a search tree with no nodes, which is what makes a leaf a search tree without a special case.

## The lesson tree

The tree reads 10 at the root, 5 and 15 below it, then 1 and 8 under the 5, and 7 under the 15.

| Reading | Value |
| --- | --- |
| Nodes visited | 6 |
| Largest search subtree | 3 nodes |
| Its sum | 14 |
| The whole tree | not a search tree, because 7 sits in the right subtree of 10 |

The subtree of 5 with children 1 and 8 is the largest search tree, and the chapter's lesson tree, 50, 30, 70, 20, 40, 60 and 80, is a search tree whole, so its report is all seven nodes and a sum of 350.

## Why the walk has to be from below

A top-down walk would have to test every subtree, and testing one costs a walk of its own, which makes the work quadratic. The postorder walk answers the same question once per node: the children's reports already say whether their subtrees are search trees, so the parent only compares three values.

| Reading | Work | What it repeats |
| --- | --- | --- |
| Postorder reports | one visit per node | nothing |
| Testing every subtree | a walk per node | the same subtrees |

## The code

```java
private Report report(BstNode node) {
    if (node == null) {
        return new Report(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE, 0);
    }
    visits++;
    Report left = report(node.left);
    Report right = report(node.right);
    int size = left.size + right.size + 1;
    int sum = left.sum + right.sum + node.value;
    boolean search = left.search && right.search && left.max < node.value && node.value < right.min;
    if (search) {
        if (size > largestSize) {
            largestSize = size;
        }
        if (sum > bestSum) {
            bestSum = sum;
        }
        return new Report(true, size, Math.min(left.min, node.value), Math.max(right.max, node.value), sum);
    }
    return new Report(false, size, 0, 0, sum);
}
```

## What it costs

| Question | Time | Space |
| --- | --- | --- |
| The whole walk | one visit per node | the height, for the recursion |
| Each node's own work | four comparisons | one report |

![Diagram: the report that goes up the tree](../diagrams/19-largest-bst-in-binary-tree.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Ask both children for their reports] --> B[A search tree needs both children to be ones]
  B --> C[The value must sit between their range]
  C --> D[The node reports its own range and size]
  D --> E[The largest report that is a search tree wins]
```

</details>

## Where to read next

- [The report that goes up the tree](../explanations/lb-report.md)
- [Why one pass is enough](../explanations/lb-cost.md)
- [Postorder reports or testing every subtree](../comparisons/lb-forms.md)
- [The ledger of this row](../worked-examples/lb-ledger.md)
- [Practice route](../problem-sets/lb-practice.md)
- [The guide this row writes](../../patterns/postorder-tree-dp.md)
