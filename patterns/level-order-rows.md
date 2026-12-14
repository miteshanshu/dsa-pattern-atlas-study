[Patterns](../README.md) | [Repository root](../README.md)

# Level Order Rows

## Central idea and why it works

A level walk holds one whole level in the queue at a time. Read the level into a list before building the next one, and the list is the row of that level, left to right, so its first entry is the left edge and its last entry is the right edge. One walk gives both views.

The rules:

- Read the level into a list and finish with it before pushing any child.
- Take the first entry for the left view and the last entry for the right view.
- Build the next level from the children of the current one, in the same left to right order.
- Count one level per round, so the number of rounds is the height of the tree.

## Complexity and when to choose it

Every node is visited once, so the cost is linear in the nodes, and the extra space is the widest level for the list. Choose it when the question is about a whole level at once: an edge value, a level sum, a per-level check, or the number of levels. Prefer a depth-first walk when the question is about one path, or when the widest level would not fit comfortably.

## Template implementation

The row's engine: the level is taken as a list, its first value is recorded, and the next level is built from it.

```java
    /** The first value on each level, top to bottom. */
    public List<Integer> leftByLevel(LrvNode root) {
        reset();
        List<Integer> found = new ArrayList<>();
        if (root == null) {
            return found;
        }
        List<LrvNode> level = new ArrayList<>();
        level.add(root);
        while (!level.isEmpty()) {
            found.add(level.get(0).value);
            List<LrvNode> next = new ArrayList<>();
            for (LrvNode node : level) {
                visits++;
                if (node.left != null) {
                    next.add(node.left);
                }
                if (node.right != null) {
                    next.add(node.right);
                }
            }
            level = next;
            levels++;
        }
        return found;
    }
```

## Where it goes wrong

- Pushing children while still reading the current level, which mixes two levels in one list.
- Taking the first entry of the queue instead of the first entry of the level, which is not the same node.
- Reading the level's size after pushing, so the round boundary moves.
- Forgetting that a level can hold one node, where the first and the last are the same.

The left edge is taken apart on the [left view page](../18-trees/explanations/lrv-left.md), the depth-first alternative on the [depth page](../18-trees/explanations/lrv-depth.md), and the [lesson](../18-trees/notes/20-left-and-right-view.md) walks one tree through both.

![Diagram: one pass per level](diagrams/level-order-rows.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read the level before building the next] --> B[Take the ends of the level]
  B --> C[Build the next level from its children]
  C --> D[One pass per level]
```

</details>
