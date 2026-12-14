[Trees](../README.md) | [Repository root](../../README.md)

# The depth-first code

## Why it is a preorder

The preorder reads a node before its subtrees, so a reader that takes the first token as the root and then reads two subtrees in the same order lands on exactly the right token every time. No length or index is needed, because the markers say where each subtree ends.

## Writing

The writer appends the node's value, then writes the left subtree, then the right subtree. When a child is empty it writes a marker instead, and returns. Every node therefore contributes one value and every empty place one marker, so a tree of `n` nodes contributes `2n + 1` tokens.

## Reading

The reader takes the next token. A marker means an empty child. A value means a node, whose left child is read from the tokens that follow and whose right child from what is left after that. The recursion ends when the tokens run out, which cannot happen early because the writer emitted exactly the markers the reader consumes.

## The counting

The lesson's five values and six empty places make eleven tokens, and the writer visits five nodes. A single node costs three tokens: the value and its two empty children. An empty tree costs one marker.

## Space

The reader holds the tokens in a queue, so its extra space is the text. The recursion holds one path, so its own space is the height. Neither is avoidable without changing the code.

![Diagram: the depth-first code](../diagrams/code-dfs.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Write the value] --> B[Write the left subtree]
  B --> C[Write the right subtree]
  C --> D[A marker for each empty child]
  D --> E[Read one token per step]
```

</details>
