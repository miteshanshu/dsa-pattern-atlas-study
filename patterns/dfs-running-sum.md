[Patterns](../README.md) | [Repository root](../README.md)

# DFS With a Running Sum

## Central idea and why it works

A root-to-leaf path only grows, so everything a question asks about the path can be built as the walk descends. The walk carries a running state from the root, applies each node to it, and reads the finished state at a leaf. Nothing has to be returned, because no node below can change what is above it.

The state is whatever the question asks about the path: the sum of the values, a mask of which digits appeared an odd number of times, or the smallest and largest value seen so far. The rules:

- Pass the state as a parameter, never a field, so each branch gets its own copy.
- Apply the current node before you use the state or pass it on.
- Read the state only at a leaf, since an internal node has no complete path.
- Count or compare at the leaf and let the count return up the way any recursion does.

## Complexity and when to choose it

Every node is visited once, so the cost is linear in the nodes, and the extra space is the height of the tree plus the size of the state. Choose it when the question is about whole root-to-leaf paths: their sums, their digits, their extremes. Prefer a returned value when the answer at a node depends on what is below it, as the diameter and the tree DP rows do.

## Template implementation

The row's engine: the sum carried down and read at the leaf.

```java
    private void walk(RunNode node, int sum) {
        visits++;
        int next = sum + node.value;
        if (node.left == null && node.right == null) {
            leaves++;
            if (next == target) {
                paths++;
            }
            return;
        }
        if (node.left != null) {
            walk(node.left, next);
        }
        if (node.right != null) {
            walk(node.right, next);
        }
    }
```

## Where it goes wrong

- Reading the state at an internal node, which counts a prefix as a path.
- Applying the node after the comparison, so every path is one value short.
- Keeping the state in a field, so the second branch starts where the first one finished.
- Copying the whole path at every leaf when one number or one mask carries the same information.
- Treating a node with one child as a leaf, which closes a path that does not end there.

Two carried states are taken apart on the [sum page](../18-trees/explanations/run-sum.md) and the [mask page](../18-trees/explanations/run-mask.md), and the [first lesson](../18-trees/notes/13-root-to-leaf-path-sum.md) walks one tree through three of them.

![Diagram: a state carried down](diagrams/dfs-running-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Carry the running state down] --> B[Update it with this node]
  B --> C[Read it at the leaf]
  C --> D[Never return a value upward]
```

</details>
