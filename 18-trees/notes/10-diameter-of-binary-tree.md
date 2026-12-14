[Trees](../README.md) | [Repository root](../../README.md)

# 10. Diameter of Binary Tree

## The problem in one line

The diameter is the longest path between any two nodes of a tree, counted in edges, and it does not have to pass through the root.

## Why one pass is enough

Every path in a tree turns at exactly one node: it goes up from one end, reaches a highest point, and comes down to the other end. At that node the path is as long as the two subtree heights added.

So a walk that returns a height from every subtree has, at each node, both numbers it needs. It records the sum as a candidate for the answer, then returns one plus the larger height to the node above, because a path that continues upward may only use one side.

That is the whole shape of the row: a postorder walk, a height returned, and a best kept on the way up. The [height page](../explanations/diam-height.md) takes the walk apart and the [sum page](../explanations/diam-sum.md) shows the same walk answering a different question.

## On the lesson tree

The six-node tree, one with two and three below it, four and five below two and six on three's right, answers four edges, from six visits. The path is four, two, one, three, six, which uses both sides of the root and one side of each node below it.

The same walk answers a maximum path sum of seventeen on the same tree, which is the path five, two, one, three, six. Nothing about the walk changes except what is kept.

## The code

The walk, which returns a height and keeps the best:

```java
    private int height(PathNode node) {
        if (node == null) {
            return 0;
        }
        visits++;
        int left = height(node.left);
        int right = height(node.right);
        if (left + right > best) {
            best = left + right;
        }
        return 1 + Math.max(left, right);
    }
```

The engine with both questions, the array-form oracle and the two practice problems are in [Height](../src/main/java/atlas/atpath/Height.java), [PathOracle](../src/main/java/atlas/atpath/PathOracle.java), [Q124](../src/main/java/atlas/atpath/Q124.java) and [Q687](../src/main/java/atlas/atpath/Q687.java).

## What it costs

One visit per node, so the cost is linear, and the extra space is the height of the tree, because the calls nest as deep as the tree goes. Recomputing a height at every node instead would be quadratic.

## Where it goes wrong

- Returning the best path instead of the height, which makes the node above add two numbers that are not heights.
- Counting nodes instead of edges, which is one more than the answer.
- Taking the smaller side when returning upward.
- Updating the best only at the root, when the longest path may turn lower down.

![Diagram: one pass, a height and a best](../diagrams/10-diameter-of-binary-tree.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A path between two nodes turns at one node] --> B[Its length is the two subtree heights added]
  B --> C[The postorder walk returns a height]
  C --> D[And keeps the best path it has seen]
  D --> E[So one pass answers the question]
```

</details>
