[Trees](../README.md) | [Repository root](../../README.md)

# 25. Serialize and Deserialize

## The problem in one line

Writing a tree out is one walk that records a marker wherever a child is missing, and reading it back is the same walk in reverse, taking one token per node.

## Why the markers are needed

A list of values alone does not say where one subtree ends and the next begins. A marker for every empty child does: a marker says that a place in the tree is empty, so the reader knows to stop going down that side. The preorder form puts a marker after every node with no child, which makes the code read exactly like the walk that wrote it.

## The two codes

The depth-first code writes a node, then its left subtree, then its right subtree, and writes a marker in place of every empty child. The lesson's five-node tree becomes `1,2,#,#,3,4,#,#,5,#,#`: eleven tokens for five values and six markers.

The level code writes one row at a time, with a marker for each missing child, and drops the markers at the end because they say nothing the reader cannot infer. The same tree becomes `1,2,3,#,#,4,5`, which is also eleven tokens.

## Reading them back

The depth-first reader takes the first token as the root, then reads its left subtree from the tokens that follow, then its right subtree from what is left. A marker returns an empty child at once.

The level reader takes the first token as the root, keeps a queue of nodes waiting for children, and gives each of them the next two tokens. A marker leaves that side empty.

## The search-tree form

When the tree is a search tree, the preorder alone is enough. The reader knows every value below a node must be smaller on the left and larger on the right, so it carries the allowed bounds down the recursion and rebuilds the tree without a single marker. A seven-node search tree costs seven tokens instead of thirteen.

## The code

The writer, one marker per empty child:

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

The engine with both codes, the search-tree form and the array forms is in [Codec](../src/main/java/atlas/atcode/Codec.java) and the files beside it.

## What it costs

Both codes write one token per value and one per empty place, so the text is linear in the nodes, and both readers take one token per step, so reading is linear too. The depth-first reader holds the tokens in a queue and the recursion holds a path, so its extra space is the tokens plus the height. The level reader holds the nodes waiting for children, which is the widest row.

## Where it goes wrong

- Writing values without markers, so a tree cannot be told from another with the same preorder.
- Dropping the markers in the middle as well as the end of a level code, which loses the shape.
- Reading a marker as a value, which breaks on the first empty child.
- Taking the level tokens one at a time instead of two per waiting node.
- Forgetting that a search tree needs no markers but a general tree does.
- Assuming a separator never appears inside a value, which is why the separator has to be a character the values cannot contain.

The [depth-first page](../explanations/code-dfs.md) and the [level page](../explanations/code-levels.md) take the two codes apart, the [comparison](../comparisons/code-forms.md) sets them side by side, the [code ledger](../worked-examples/code-ledger.md) writes the lesson out token by token, and the [guide](../../patterns/bfs-dfs-encoding.md) carries the technique.

![Diagram: writing a tree out](../diagrams/25-serialize-and-deserialize.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One token per value] --> B[A marker per empty child]
  B --> C[Preorder writes the shape]
  C --> D[Level order trims the tail]
  D --> E[The same walk reads it back]
```

</details>
