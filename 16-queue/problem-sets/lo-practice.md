[Queue](../README.md) | [Repository root](../../README.md)

# Practice: Read the Rows Two Ways

## What the two problems ask

- 107, Binary Tree Level Order Traversal II, gives a binary tree and asks for its rows from the leaves up, so the last row comes first and the root's row comes last.
- 515, Find Largest Value in Each Tree Row, gives a binary tree and asks for the largest value of every row, from the root's row down.

Both are answered by walking the tree one row at a time, and neither needs anything beyond the rows themselves.

## Why they belong to this row

- In 107 the rows are exactly what the walk answers, and the only extra step is reading them in the other order.
- In 515 each row is read once and reduced to its largest value, so the row boundary has to be exact or the largest value would be taken across two rows.
- Neither problem needs a mark, a distance or a container of its own, which is what makes them practice for this row rather than for the graph row before it.

## How to approach 107

- Walk the tree with the width read first, collecting each row as its own list.
- Answer the rows in reverse order, from the last row to the root's.
- Leave the rows themselves untouched, because each one is already in left-to-right order.

## How to approach 515

- Walk the tree the same way, one row at a time.
- Take the largest value of the row before moving to the next, starting the comparison from the smallest number an `int` can hold so a row of negative values still answers correctly.
- Answer one number per row, in the order the rows came out.

## What the tests check

- All official examples of both problems, which answer `15 7`, `9 20`, `3` and then `1`, and then no rows, for 107.
- The seven-node tree, a three-node tree and an empty tree for 515, which answer `1 3 9`, `1 3` and no numbers.
- A tree whose values are all negative for 515, which a comparison started at zero would get wrong.
- A single node and a leaning chain for both, where every row holds one value.
- An empty tree for both, which answers no rows rather than refusing.

## What to say about the cost

- Both walk each node once, so both are linear in the number of nodes.
- 107 keeps the rows and then reads them backwards, which costs one list and no extra pass over the values.
- 515 reads each row once as it comes out, so it holds one row's worth of values and one answer per row.
- Neither sorts anything, and neither keeps a container wider than the widest row.

![Diagram: one walk, two questions about the rows](../diagrams/lo-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["107 reads rows backwards"]
 A --> B["515 keeps each largest"]
 B --> C["Both walk one row at a time"]
```

</details>
