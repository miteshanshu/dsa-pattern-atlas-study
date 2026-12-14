[Patterns](../README.md) | [Repository root](../README.md)

# Postorder Height Tracking

## Central idea and why it works

Many questions about a tree are answered by a number that travels up from the leaves. A postorder walk visits both subtrees first, so at every node it already holds the two numbers its children returned, and it can do two different things with them: keep a candidate for the answer, and return one number to the node above.

The pattern is the separation of those two jobs. The candidate is about a path that turns at this node, so it may use both sides. The returned number is about a path that passes through this node on its way up, so it may use only one side.

The rules:

- Visit both subtrees before doing anything with the node.
- Build the candidate from both sides, and keep it if it beats the best so far.
- Return one side only, usually the larger, sometimes clamped at zero.
- Keep the best in a field, because it is not what the recursion returns.

## Complexity and when to choose it

Every node is visited once, so the cost is linear, and the extra space is the height of the tree. Choose it for the diameter, the maximum path sum, the longest univalue path, or any question phrased as the best path that turns somewhere. Prefer a plain depth walk when only the depth is wanted, and a queue when the question is about levels.

## Template implementation

The row's engine: both sides in, one side out, a best kept.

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

## Where it goes wrong

- Returning the best instead of the height, so the node above adds two numbers that are not heights.
- Using both sides in the returned value, which builds a path that goes down two branches of one subtree.
- Keeping the best only at the root, when the longest path may turn lower down.
- Forgetting the clamp when the numbers can be negative.
- Starting the best at zero when a single negative node is a valid answer.

The two questions are taken apart on the [height page](../18-trees/explanations/diam-height.md) and the [sum page](../18-trees/explanations/diam-sum.md), and the [first lesson](../18-trees/notes/10-diameter-of-binary-tree.md) walks one tree through both.

![Diagram: one pass, a height and a best](diagrams/postorder-height-tracking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A postorder walk returns a height from every subtree] --> B[The node above uses both heights]
  B --> C[A path that turns at the node is both sides added]
  C --> D[The walk keeps the best such path it has seen]
  D --> E[Only one side may be carried upward]
  E --> F[So one pass answers the question]
```

</details>
