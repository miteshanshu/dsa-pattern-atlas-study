[Patterns](../README.md) | [Repository root](../README.md)

# Reverse Inorder Traversal

## Central idea and why it works

The walk in order reads the left subtree, the node and the right subtree, and the rule of a search tree makes that order increasing. Exchanging the two sides reads the right subtree, the node and the left subtree, and the same rule makes that order decreasing, because everything on the right of a node is larger than it. The mirror walk is therefore the cheapest way to read a search tree from the top: the largest value is its first visit and the kth largest is its kth.

The rules:

- Follow the right child on the way down and the left child after the visit, which is the whole difference from the walk in order.
- Keep the previous value when the question is about order, so each value is compared with the one above it.
- Keep a count when the question is about a position, so the walk can stop at the kth value.
- Keep a running total when the question is about sums of larger values, because the decreasing order is the order those sums are built in.
- Use an explicit stack when the shape may be a chain, because the loop keeps no pending calls.
- Remember that the shape decides the cost: a right chain makes this walk as deep as the tree is tall.

## Complexity and when to choose it

The walk reads every node once in the worst case, so the time is the size of the tree, and it stops at the kth value when only a position is wanted, which costs k visits. The space is the height of the recursion or the stack.

Choose the mirror walk for a position from the top of the order, for the sum of everything larger than each value, and for the prefix of the order that runs downwards. Choose the plain walk for the same questions from the bottom.

## Template implementation

The row's mirror loop, which follows the right edge and stops at the kth value:

```java
        ArrayDeque<BstNode> stack = new ArrayDeque<>();
        BstNode node = root;
        int seen = 0;
        while (node != null || !stack.isEmpty()) {
            while (node != null) {
                stack.push(node);
                pushes++;
                node = node.right;
            }
            node = stack.pop();
            visits++;
            seen++;
            if (seen == k) {
                return node.value;
            }
            node = node.left;
        }
```

The same walk used to build a running total, from the row's practice:

```java
        BstNode right = convert(node.right, sum);
        sum[0] += node.value;
        BstNode fresh = new BstNode(sum[0]);
        fresh.right = right;
        fresh.left = convert(node.left, sum);
```

## Where it goes wrong

- Following the left child first, which returns the values increasing instead of decreasing.
- Stopping at the kth visit of the wrong walk, which answers the kth smallest value.
- Keeping only the node's own value when the question asks for the sum of everything above it.
- Writing a total before the right subtree is converted, which loses the values not yet added.
- Assuming the transformed tree is still a search tree, when the values have been turned around.
- Recursing down a long chain, where the loop would hold the same stack without the calls.
- Sorting the whole tree when the walk can stop at k.

The mirror is taken apart on the [eighth lesson](../19-binary-search-trees-bst/notes/08-kth-largest-element.md), and [the mirror](../19-binary-search-trees-bst/explanations/lg-order.md) shows it at work.

![Diagram: the walk from the top](diagrams/reverse-inorder-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read right, then node, then left] --> B[The values arrive decreasing]
  B --> C[So the first visit is the largest]
  C --> D[A count gives a position from the top]
  D --> E[A running total gives sums of larger values]
  E --> F[The shape decides the cost]
```

</details>
