[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 01. BST Properties

## The problem in one line

A search tree is a binary tree with one rule: every value in a node's left subtree is smaller than the node, and every value in its right subtree is larger, so a walk in order reads the whole tree sorted.

## What the rule says

The rule is about subtrees, not about children. A node's left child is smaller than the node, and so is every value below that left child, however deep it sits. The same holds on the other side. Two consequences follow immediately.

- Reading the tree left, node, right visits the values from smallest to largest, so the sorted order is free once the shape is right.
- A search can throw away a whole subtree at each step, because a value larger than the node cannot be anywhere in its left subtree.

The second consequence is why the structure exists. A balanced search tree answers a question in the logarithm of its size, and a chain of the same values answers it in linear time.

## The cheap reading and the correct one

The first reading of the rule compares each node with its own two children. That reading is easy to write and wrong. Take a root of ten with a left child of five and a right child of fifteen, and hang a six under the fifteen. Every parent is on the correct side of its own children: six is smaller than fifteen, and fifteen is larger than ten. The tree still breaks the rule, because six sits in the right subtree of ten and is smaller than ten.

The correct reading carries an open interval down from the root. The root begins with no bound at either end. Going left lowers the top of the interval to the node's value, going right raises the bottom, and every node must sit strictly inside the interval its ancestors allow. The six above is allowed only the interval between ten and fifteen, so it is caught at the node itself.

The same two readings disagree on an equal value. If a node repeats an ancestor's value, the cheap reading can accept it and the bounded one refuses it, because the interval is open at both ends.

## The lesson tree

Seven values are inserted in the order fifty, thirty, seventy, twenty, forty, sixty and eighty. Fifty becomes the root, thirty and seventy hang below it, and the remaining four become leaves, so the tree has seven nodes and a height of two.

- A walk in order reads twenty, thirty, forty, fifty, sixty, seventy and eighty in seven visits.
- The smallest value is twenty and the largest is eighty, found in four steps in total, two down the left edge and two down the right.
- Finding forty takes three steps, and finding a value that is not there, forty-five, also takes three, because the search ends at the leaf where it would have been.
- Both readings of the rule accept the tree, and no node breaks it.

The wrong shape above is built from a level-order array rather than by insertion, because no insertion would ever place a six under a fifteen when ten is above it. Its walk in order reads five, ten, six, fifteen and twenty, which is not sorted, and the inversion it shows is the pair ten and six.

## The code

The interval travels down with every call, and both ends are open:

```java
    private static boolean bounded(BstNode node, long low, long high) {
        if (node == null) {
            return true;
        }
        if (node.value <= low || node.value >= high) {
            return false;
        }
        return bounded(node.left, low, node.value) && bounded(node.right, node.value, high);
    }
```

The engine that builds the tree, reads it in order, searches it and reports the first node outside its interval is in [BstEngine](../src/main/java/atlas/atbst/BstEngine.java), and the node every row of this chapter shares is in [BstNode](../src/main/java/atlas/atbst/BstNode.java).

## The shapes an array can mean

A judge prints a tree as a level-order array with holes written as nulls, and the same array can be read two ways. In the slot form the children of slot `i` sit at `2i + 1` and `2i + 2`, so a hole keeps its slot and a value after it stays where the array put it. In the queue form a hole is skipped and the next value goes to the next node that still has room.

The difference matters. The array `[3, 0, 4, null, 2, null, null, 1]` in the queue form puts two under the left subtree of three, with one under two, and that is the shape the source means. The slot form cannot even build it, because the one would hang below a hole. This row keeps both builders so a source's own form can be used rather than guessed.

## What it costs

| Reading | Time | Space |
| --- | --- | --- |
| Search and insert | the height | none |
| Inorder walk | one per node | the height |
| Local check | one per node | the height |
| Bounded check | one per node | the height |

A balanced tree of `n` values has a height near the logarithm of `n`, so the searches cost that much. A tree built from sorted insertions is a chain, its height is `n - 1`, and every cost becomes linear.

![Diagram: the rule and the bounds](../diagrams/01-bst-properties.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Left subtree holds smaller values] --> B[Right subtree holds larger values]
  B --> C[Inorder reads them in order]
  C --> D[An ancestor sets the bounds]
  D --> E[A child checks its own two children]
  E --> F[The bounds decide the rule]
  F --> G[One open interval per node]
```

</details>

## Where this row leads

The next rows use the rule rather than describe it: search follows one side at a time, insert descends to a missing reference, delete replaces a node with its successor, the extremes are the two ends of the edges, and validation is the bounded reading of this page. Read [why the cheap check fails](../explanations/bp-local-global.md) and [how the interval travels](../explanations/bp-bounds.md) before the two practice problems.
