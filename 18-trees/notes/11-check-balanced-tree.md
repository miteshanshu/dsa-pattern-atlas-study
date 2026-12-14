[Trees](../README.md) | [Repository root](../../README.md)

# 11. Check Balanced Tree

## The problem in one line

A tree is height-balanced when, at every node, the two subtrees differ in height by at most one. The question is a check, not a count.

## Why bottom-up is the point

The obvious way to check balance is to ask every node for the height of both its subtrees and compare. That is correct, but the same subtree is measured again at every node above it, so the work grows with the square of the tree.

A bottom-up walk measures each subtree once. It returns a height upward, and it uses a sentinel for the answer that cannot be expressed as a height: minus one means this subtree is already unbalanced somewhere. The node above then only has to check its two numbers, and once a subtree reports the sentinel, every node above it can pass the sentinel straight up without looking further.

## On the lesson tree

The six-node tree, one with two and three below it, four and five below two and six on three's right, is balanced: both sides of the root are two deep, and every node below has sides that differ by at most one. Six visits, no sentinel.

A tree whose root has a single left branch three levels deep is not balanced, and the walk reports the sentinel twice, once at the node that first sees the difference and once more as it travels up.

The same shape answers a different question: a search tree is checked by returning the lowest and highest value of each subtree, so the node above can confirm that its left side sits below it and its right side above it, in one pass and without a range passed down.

## The code

The height with a sentinel:

```java
    private int height(BalNode node) {
        if (node == null) {
            return 0;
        }
        visits++;
        int left = height(node.left);
        int right = height(node.right);
        if (left < 0 || right < 0 || Math.abs(left - right) > 1) {
            sentinelHits++;
            return -1;
        }
        return 1 + Math.max(left, right);
    }
```

The engine with both questions, the array-form oracle and the two practice problems are in [BottomUp](../src/main/java/atlas/atbal/BottomUp.java), [BalOracle](../src/main/java/atlas/atbal/BalOracle.java), [Q236](../src/main/java/atlas/atbal/Q236.java) and [Q98](../src/main/java/atlas/atbal/Q98.java).

## What it costs

One visit per node, so the cost is linear, and the extra space is the height of the tree. Checking each node's height separately instead would be quadratic on a lopsided tree, which is exactly the case the question cares about.

## Where it goes wrong

- Asking for a height at every node, which measures the same subtree many times.
- Returning the sentinel as a height, so the node above compares minus one with a real number and reports the wrong thing.
- Checking only the root's two sides, when any node inside may be unbalanced.
- Using the same walk for a search tree without carrying the values a subtree covers.

The [height page](../explanations/bal-height.md) and the [bounds page](../explanations/bal-bounds.md) take the two checks apart, and the [comparison](../comparisons/bal-forms.md) sets them side by side.

![Diagram: one fact up per subtree](../diagrams/11-check-balanced-tree.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A bottom-up walk returns a fact from each subtree] --> B[A height, or a sentinel meaning unbalanced]
  B --> C[The node above needs no second visit]
  C --> D[So one pass answers the question]
  D --> E[The same shape checks a search tree with bounds]
```

</details>
