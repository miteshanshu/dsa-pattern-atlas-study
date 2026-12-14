[Trees](../README.md) | [Repository root](../../README.md)

# 17. Vertical Order Traversal

## The problem in one line

Reading a tree by column means carrying a column number down with every node, then grouping the values by that number and reading the groups from left to right.

## Why a column travels with each node

The [previous row](16-boundary-traversal.md) read the outline, which is a question about edges. This row reads the tree as if its nodes were laid out on a page, and the position that matters is how far left or right a node sits.

A node's column is decided by the path that reaches it: the root sits at column zero, a left child is one column left, and a right child is one column right. That is a number that travels down with the node, so a level walk can record each value with its column and nothing has to be recomputed.

## Why the order holds

A level walk meets the nodes of one row before any node of the next, and inside a row it meets them left to right. Appending each value to its column's list in that order gives each column top to bottom, and reading the columns from the smallest number to the largest gives the left-to-right order.

## On the lesson tree

The lesson tree has one at the root, two and three below it, four and five under two, and six under three's right.

The columns run from minus two to two: four alone at minus two, two at minus one, one and five together at zero, three at plus one and six at plus two. Six visits, three levels.

## The code

The walk that carries the column:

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

The engine with the column map, the array-form oracle and the two practice problems are in [Columns](../src/main/java/atlas/atvrt/Columns.java), [VrtOracle](../src/main/java/atlas/atvrt/VrtOracle.java), [Q662](../src/main/java/atlas/atvrt/Q662.java) and [Q958](../src/main/java/atlas/atvrt/Q958.java).

## What it costs

One visit per node, so the cost is linear in the nodes, and the extra space is the widest level for the queue plus one list per column for the answer.

## Where it goes wrong

- Recomputing a column from the value instead of carrying it, which mixes the two.
- Reading the columns in the order they were first met, which is not left to right.
- Sorting a column by value, which reorders nodes that share a row.
- Moving both children the same way, so the tree reads as a chain.

The [column page](../explanations/vrt-columns.md) and the [order page](../explanations/vrt-order.md) take the two halves apart, and the [comparison](../comparisons/vrt-forms.md) sets three position questions side by side.

![Diagram: one column per node](../diagrams/17-vertical-order-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk the tree by level] --> B[Carry each node's column]
  B --> C[Group the values by column]
  C --> D[Read the columns left to right]
  D --> E[Top to bottom inside a column]
```

</details>
