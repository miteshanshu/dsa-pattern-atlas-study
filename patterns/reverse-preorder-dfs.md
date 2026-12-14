[Patterns](../README.md) | [Repository root](../README.md)

# Reverse Preorder DFS

## Central idea and why it works

A preorder reads a node, then its left subtree, then its right subtree. To build that order from the end, walk the opposite way: the right child first, then the left, then the node. Each node met that way is the next one from the end of the order, so one tail reference links it to the node that comes after it.

The rules:

- Recurse into the right child before the left.
- Do the work at the node after both subtrees, never before.
- Keep the tail as the last node processed, and point the current node's right child at it.
- Clear the left child in the same step, so the result is a chain rather than a tree.
- Return the tail, which is the head of the finished order.

## Complexity and when to choose it

One visit per node, so the time is linear, and the recursion holds one path, so the extra space is the height. Choose it when a tree has to be rewritten into the order a preorder reads, or when a later node's answer depends on the node after it.

## Template implementation

The row's engine: the walk, one node at a time.

```java
    private void walk(FlatNode node) {
        if (node == null) {
            return;
        }
        visits++;
        walk(node.right);
        walk(node.left);
        node.left = null;
        node.right = tail;
        links++;
        tail = node;
    }
```

## Where it goes wrong

- Visiting the node before its subtrees, which links it to the wrong tail.
- Walking left before right, which produces the mirror of the order wanted.
- Returning the first node visited instead of the tail, which is the last node of the chain.
- Leaving the left child in place, so the answer is still a tree.
- Assuming a right chain is unchanged: the walk still rewrites every node.

The two forms are taken apart on the [reverse walk page](../18-trees/explanations/flat-reverse.md) and the [rewiring page](../18-trees/explanations/flat-rewire.md), and the [lesson](../18-trees/notes/24-flatten-binary-tree.md) flattens one tree both ways.

![Diagram: the reverse walk](diagrams/reverse-preorder-dfs.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Right first] --> B[Then left]
  B --> C[Then the node]
  C --> D[Link it to the tail]
  D --> E[Return the tail]
```

</details>
