[Trees](../README.md) | [Repository root](../../README.md)

# 08. Maximum Depth

## The problem in one line

The maximum depth of a tree is the number of nodes on the longest path from the root down to a leaf. An empty tree is zero deep and a single node is one deep.

## Why the two walks agree

A depth is a number about a path, and two different walks can produce it.

The recursion asks each subtree for its own depth and takes the larger, then adds one for the node it is standing on. An empty subtree answers zero, which is the base case that stops the recursion, so a leaf answers one and the root ends up with the longest path beneath it.

The queue counts levels instead. It drains one level at a time, exactly as the [level order lesson](06-level-order-traversal.md) does, and the number of passes is the number of levels, which is the depth. That form never asks a subtree anything; it measures the tree from the outside.

## The two forms on the lesson tree

On the six-node tree, one with two and three below it, four and five below two and six on three's right, the recursion answers three from six visits with a deepest level of three, and the queue answers three from six visits with a largest queue of three and three levels.

## The code

The recursion, which is the shortest statement of the rule:

```java
    public static int maxDepth(DepthNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }
```

The engine with its counters, the queue form and the array-form oracle are in [Depth](../src/main/java/atlas/atdepth/Depth.java) and [DepthOracle](../src/main/java/atlas/atdepth/DepthOracle.java).

## What it costs

Both forms visit every node once, so the cost is linear. The recursion's extra space is the height of the tree, because that is how deep the call stack goes; the queue's extra space is the widest level, because that is the most it ever holds. On a chain the recursion is the expensive one, and on a wide tree the queue is.

## Where it goes wrong

- Answering zero for a single node, which happens when the empty case is used as the answer rather than as the base case.
- Adding one to the smaller subtree instead of the larger.
- Counting edges instead of nodes, which is one less than the depth the problem asks for.
- Assuming the queue's largest size is the depth, when it is the widest level.

The [recursion page](../explanations/md-recursive.md) and the [queue page](../explanations/md-bfs.md) take the two forms apart, and the [comparison](../comparisons/md-forms.md) sets them side by side.

![Diagram: depth is the longest path](../diagrams/08-maximum-depth.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The depth is the number of nodes on the longest path down] --> B[An empty tree is zero deep]
  B --> C[A node is one deeper than its deeper subtree]
  C --> D[So the answer is one plus the larger of the two]
  D --> E[A queue can count the levels instead]
```

</details>
