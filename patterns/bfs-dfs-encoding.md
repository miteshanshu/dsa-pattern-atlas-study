[Patterns](../README.md) | [Repository root](../README.md)

# BFS/DFS Encoding

## Central idea and why it works

A tree is written out by one of its walks, and read back by the same walk. What makes the text unambiguous is the shape information carried with the values: a marker for every empty child in a general tree, or the bounds of a search tree when the order already fixes the shape.

The rules:

- Write the values in one walk, so the reader knows which value is the top of which subtree.
- Carry the shape explicitly, with a marker per empty child, unless the ordering already implies it.
- Read one token per step of the same walk, and let a marker return an empty child at once.
- Trim only the markers that the reader could never use, which are the ones at the end of a level code.
- Never let a separator appear inside a value.

## Complexity and when to choose it

One token per value and one per empty place, so the text is linear in the nodes, and reading is linear in the tokens. A depth-first code's reader holds the text and a path; a level code's reader holds one row. Choose the depth-first code when nothing but the text should be needed, the level code when the text must be short, and the search-tree form when the ordering is guaranteed.

## Template implementation

The row's engine: the writer, one marker per empty child.

```java
    private void write(CodeNode node, StringBuilder out) {
        if (out.length() > 0) {
            out.append(',');
        }
        if (node == null) {
            out.append('#');
            tokens++;
            return;
        }
        visits++;
        out.append(node.value);
        tokens++;
        write(node.left, out);
        write(node.right, out);
    }
```

## Where it goes wrong

- Writing values without markers, so two different trees produce the same text.
- Dropping markers in the middle of a level code as well as at the end.
- Reading a marker as a value, which fails on the first empty child.
- Taking level tokens one at a time instead of two per waiting node.
- Adding markers to a search-tree code, which makes the text longer for nothing.
- Using a separator that a value can contain.

The two codes are taken apart on the [depth-first page](../18-trees/explanations/code-dfs.md) and the [level page](../18-trees/explanations/code-levels.md), and the [lesson](../18-trees/notes/25-serialize-and-deserialize.md) writes one tree out both ways.

![Diagram: writing and reading](diagrams/bfs-dfs-encoding.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One walk writes] --> B[Markers carry the shape]
  B --> C[The same walk reads]
  C --> D[One token per step]
```

</details>
