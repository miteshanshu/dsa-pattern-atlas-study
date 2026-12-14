[Patterns](../README.md) | [Repository root](../README.md)

# BFS With Column Mapping

## Central idea and why it works

When a question is about where nodes sit rather than what they hold, the walk has to carry a position with every node. The root sits at column zero, a left child moves one column left and a right child one column right, so each node's column is decided by the turns on its path and needs no second walk.

A level walk then gives the reading order for free. It meets one row before the next, and inside a row from left to right, so appending each value to its own column's list keeps the rows in order, and reading the columns by number puts them left to right.

The rules:

- Carry the column in the queue beside the node, never recompute it from the value.
- Group values in a map keyed by column, read in key order.
- Append during the level walk, so rows stay in order inside a column.
- Rebase positions per level when the numbers are indices, or they double every level.

## Complexity and when to choose it

Every node is visited once, so the cost is linear in the nodes, and the extra space is the widest level for the queue plus one entry per value in the answer. Choose it when the answer is grouped by position, when a level's extent matters, or when completeness has to be decided. Prefer a plain depth-first walk when the question is about one path, and a plain level walk when the position does not matter.

## Template implementation

The row's engine: the column carried through a level walk and grouped in a sorted map.

```java
            for (int at = 0; at < size; at++) {
                VrtNode node = nodes.poll();
                int column = columns.poll();
                int row = depth.poll();
                visits++;
                lowest = Math.min(lowest, column);
                highest = Math.max(highest, column);
                byColumn.computeIfAbsent(column, key -> new ArrayList<>()).add(node.value);
                if (node.left != null) {
                    nodes.add(node.left);
                    columns.add(column - 1);
                    depth.add(row + 1);
                }
                if (node.right != null) {
                    nodes.add(node.right);
                    columns.add(column + 1);
                    depth.add(row + 1);
                }
            }
```

## Where it goes wrong

- Recomputing the column from the value, which mixes position with content.
- Reading the columns in insertion order, which follows the walk rather than the page.
- Sorting a column by value, which moves a deeper node above a shallower one.
- Using a depth-first walk and appending, which mixes rows inside a column.
- Numbering children without rebasing each level, so the positions overflow.

The two halves are taken apart on the [column page](../18-trees/explanations/vrt-columns.md) and the [order page](../18-trees/explanations/vrt-order.md), and the [first lesson](../18-trees/notes/17-vertical-order-traversal.md) walks one tree column by column.

![Diagram: the column walk](diagrams/bfs-column-mapping.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Carry a column with each node] --> B[Walk level by level]
  B --> C[Group the values by column]
  C --> D[Read the columns in order]
```

</details>
