[Patterns](../README.md) | [Repository root](../README.md)

# DFS With Backtracking

## Central idea and why it works

When the answer is the paths themselves rather than a number about them, the walk has to build each path as it goes and then undo it. One buffer holds the path from the root to the current node: a node is added when the walk enters it, and removed when the walk leaves. A leaf is where the buffer is a complete answer, so a leaf is where it is recorded.

The rules:

- Add the current choice before descending, so every child sees a buffer that includes its parent.
- Record only where the answer is complete, usually a leaf.
- Record a copy, not the buffer, because the buffer keeps changing.
- Remove the choice on the way back, so the next branch starts clean.

## Complexity and when to choose it

Each node is visited once and each edge is added and removed once, so the walk itself is linear in the nodes, and the buffer never holds more than the height of the tree. The total cost is that walk plus the size of what is written out, which can be much larger than the tree. Choose it when the answer is a list of paths, a word read off a path, or a route between two nodes. Prefer a carried value when one number or one mask answers the question, as the running-sum row does.

## Template implementation

The row's engine: one buffer pushed and popped around each visit, and copied at a leaf.

```java
    private void collect(PathsNode node, List<Integer> path, List<List<Integer>> found) {
        visits++;
        path.add(node.value);
        deepest = Math.max(deepest, path.size());
        if (node.left == null && node.right == null) {
            leaves++;
            found.add(new ArrayList<>(path));
            copies++;
            path.remove(path.size() - 1);
            return;
        }
        if (node.left != null) {
            collect(node.left, path, found);
        }
        if (node.right != null) {
            collect(node.right, path, found);
        }
        path.remove(path.size() - 1);
    }
```

## Where it goes wrong

- Forgetting the pop, so the next branch starts with the previous path still in the buffer.
- Storing the buffer instead of a copy, so every recorded path is the same list.
- Recording at an internal node, which lists prefixes as answers.
- Returning early from a leaf without removing its value.
- Building a fresh list at every node, which copies each prefix once per descendant.

The two halves are taken apart on the [buffer page](../18-trees/explanations/walk-buffer.md) and the [copy page](../18-trees/explanations/walk-copies.md), and the [first lesson](../18-trees/notes/14-all-root-to-leaf-paths.md) walks one tree through three outputs.

![Diagram: one buffer, undone on the way back](diagrams/dfs-backtracking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Push the choice before descending] --> B[Record it at the leaf]
  B --> C[Undo it on the way back]
  C --> D[The next branch starts clean]
```

</details>
