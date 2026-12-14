[Patterns](../README.md) | [Repository root](../README.md)

# Extreme-Branch Traversal

## Central idea and why it works

The rule of a search tree says that everything smaller than a node is below it on the left and everything larger is below it on the right. The two consequences are the cheapest questions the structure can answer: the smallest value is the last node on the left edge, and the largest is the last node on the right edge. Neither end needs the other side of the tree to be read, so each costs the length of one branch rather than the size of the tree.

The rules:

- Follow the left edge for the smallest value and the right edge for the largest, and stop when that child is missing.
- Count one step per edge, so a root that is itself an end costs nothing on that side.
- Refuse an empty tree rather than returning a placeholder, because a placeholder cannot be told apart from a real value.
- Remember that the two edges are independent: one can be free while the other is as long as the tree is tall.
- Read the edge's values when the path itself is the answer, as a chain of ancestors from the root down to the end.
- Use the same idea on a range when a question asks for the extreme of a part rather than of the whole tree.

## Complexity and when to choose it

An end costs the length of its edge, which is at most the height of the tree and is zero when the root is that end. Both ends cost the sum of the two edge lengths. A walk in order costs the whole tree for the same two answers, so the edge is the right tool whenever only an extreme is wanted.

Choose the edge for the extremes, the floor and the ceiling, and the successor and predecessor at the ends of the tree. Choose a walk when the question needs the order rather than one value.

## Template implementation

The row's loop form of the smallest value, which follows the left edge to its end:

```java
    public int smallest(BstNode root) {
        if (root == null) {
            throw new IllegalStateException("an empty tree has no smallest value");
        }
        BstNode node = root;
        path.add(node.value);
        while (node.left != null) {
            steps++;
            node = node.left;
            path.add(node.value);
        }
        return node.value;
    }
```

## Where it goes wrong

- Walking the whole tree to find an end, which costs the size instead of the edge.
- Returning a placeholder for an empty tree, which then compares like a real value.
- Assuming the two ends cost the same, when a root that is one end makes that end free.
- Following the wrong child, which finds the other end.
- Counting the root as a step, which reports one more than the number of edges.
- Forgetting that a chain makes one edge as long as the tree is tall, which is the shape a search cannot afford.

The two edges are taken apart on the [fifth lesson](../19-binary-search-trees-bst/notes/05-find-minimum-and-maximum.md), and [the edges](../19-binary-search-trees-bst/explanations/ext-edges.md) and [the chain](../19-binary-search-trees-bst/explanations/ext-chain.md) show them at work.

![Diagram: one edge per end](diagrams/extreme-branch-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Smaller values are always left] --> B[So the smallest is leftmost]
  B --> C[Larger values are always right]
  C --> D[So the largest is rightmost]
  D --> E[Follow one edge, not the tree]
  E --> F[The cost is that edge's length]
```

</details>
