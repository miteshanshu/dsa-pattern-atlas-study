[Patterns](../README.md) | [Repository root](../README.md)

# Height Comparison + Recursion

## Central idea and why it works

When a tree carries a promise about its shape, a recursion can use that promise to answer a whole subtree without visiting it. A complete tree is the standard case: at every node one of its two subtrees is perfect, so its count comes from its height alone and only the other side has to be counted.

The rules:

- Read the height of each side by following its left children, which costs the height and nothing more.
- Compare the two heights: equal means the left side is perfect, taller means the right side is.
- Add the perfect side's count, which is two to its height minus one, without visiting its nodes.
- Recurse into the other side only, because it is the only one that can still be partial.

## Complexity and when to choose it

One visit per level, and each visit reads two heights, so the time is the height squared, which on `n` nodes is the logarithm squared. The extra space is the height for the recursion. Choose it when the shape is guaranteed and the tree is large; a plain walk is linear and simpler, and it is the only correct answer when the shape is not guaranteed.

## Template implementation

The row's engine: the count, one perfect subtree at a time.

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

## Where it goes wrong

- Descending into the perfect side, which counts the wrong piece.
- Reading the height of the whole subtree instead of each side.
- Measuring the height by walking both children, which makes the count linear again.
- Forgetting the node itself, so every answer is one short.
- Running it on a tree that is not complete, where neither side need be perfect.

The two heights are taken apart on the [height page](../18-trees/explanations/count-heights.md), the cost on the [cost page](../18-trees/explanations/count-cost.md), and the [lesson](../18-trees/notes/26-count-nodes-in-complete-tree.md) counts one tree visit by visit.

![Diagram: one visit per level](diagrams/height-comparison-recursion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read both heights] --> B[One side is perfect]
  B --> C[Add it without visiting]
  C --> D[Recurse into the other]
  D --> E[One visit per level]
```

</details>
