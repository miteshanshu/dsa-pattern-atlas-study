[Trees](../README.md) | [Repository root](../../README.md)

# 26. Count Nodes in Complete Tree

## The problem in one line

A complete tree is full on every level but possibly the last, so counting it is a walk that finishes one perfect subtree at each step instead of visiting every node.

## What a complete tree promises

Every level except the last is full, and the last level is filled from the left. That promise is what makes counting cheap: a subtree is either perfect, and then its count is known from its height alone, or one of its two subtrees is perfect while the other still has to be counted.

## The height comparison

At each node, take the height of the left subtree and the height of the right one, both found by following left children only.

- If the two heights are equal, the left subtree is perfect, so its count is two to that height minus one, and only the right subtree has to be counted.
- If the left height is larger, the right subtree is perfect at its own height, and only the left subtree has to be counted.

Either way one subtree is answered in one step, so the walk descends one level at a time rather than visiting every node.

## On the lesson tree

The six-node tree holds one at the root, two and three below it, and four, five and six under the two. Its left height is two and its right height is one, so the right subtree is perfect with three nodes and the walk descends into the left. There the two heights are equal, so the left subtree is perfect with one node and the walk descends into the right. Three visits answer six nodes.

A perfect seven-node tree answers in three visits as well, because every level compares equal and only the rightmost path is walked. Twelve nodes answer in four visits, and a single node in one. A plain walk over the same trees visits every node, which is six, seven and twelve.

## The code

The count, one perfect subtree at a time:

```java
    private int count(CountNode node) {
        if (node == null) {
            return 0;
        }
        visits++;
        int leftHeight = height(node.left);
        int rightHeight = height(node.right);
        if (leftHeight == rightHeight) {
            perfects++;
            return (1 << leftHeight) + count(node.right);
        }
        perfects++;
        return (1 << rightHeight) + count(node.left);
    }
```

The engine with the count, the plain walk, the completeness verdict and the builder is in [CountTree](../src/main/java/atlas/atcount/CountTree.java) and the files beside it.

## What it costs

Each visit takes two height readings, and each reading follows one left spine, so a visit costs the height. The walk visits at most one node per level, so the time is the height squared, which on a tree of `n` nodes is the logarithm squared. The extra space is the height for the recursion, because the walk descends one path. A plain walk over every node is linear, so the promise of completeness is worth the logarithm squared only on large trees.

## Where it goes wrong

- Counting the left subtree when the right one is the perfect side, which counts the wrong piece.
- Using the height of the whole subtree instead of the height of each side.
- Forgetting the plus one for the node itself, so every answer is one short.
- Reading the height by walking both children, which turns the cheap count into a linear one.
- Running it on a tree that is not complete, where neither subtree need be perfect.

The [height page](../explanations/count-heights.md) and the [cost page](../explanations/count-cost.md) take the two halves apart, the [comparison](../comparisons/count-forms.md) sets the forms side by side, the [count ledger](../worked-examples/count-ledger.md) follows every visit of the lesson, and the [guide](../../patterns/height-comparison-recursion.md) carries the technique.

![Diagram: counting by heights](../diagrams/26-count-nodes-in-complete-tree.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read both heights] --> B[One side is perfect]
  B --> C[Add its known count]
  C --> D[Descend into the other]
  D --> E[One visit per level]
```

</details>
