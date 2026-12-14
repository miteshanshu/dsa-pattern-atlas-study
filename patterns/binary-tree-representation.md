[Patterns](../README.md) | [Repository root](../README.md)

# Binary Tree Representation

## Central idea and why it works

A binary tree can be written as nodes that hold two references, or as slots in an array where the children of slot `i` sit at `2i + 1` and `2i + 2`. The pointer form follows the shape: one reference per edge, nothing spent on a missing child, and any shape at all can be stored. The array form follows the position: no reference is stored, a parent is one subtraction away, and a gap keeps its slot so the arithmetic stays true. Both describe the same tree, and converting either way is one walk.

The rules:

- In the pointer form a node holds its value and two references, and an empty reference means the child is missing.
- In the array form the root sits in slot zero, and the children of slot `i` sit at `2i + 1` and `2i + 2`.
- The parent of slot `i` is `(i - 1) / 2`, and the root has no parent.
- A gap keeps its slot, because skipping it would move every value after it.
- Build the pointer form from the last slot backwards, so a child exists before the parent that points at it.
- Build the array form by walking the tree and recording each node at the index its position implies, then trimming to the widest index used.
- Choose the array form for complete trees and the pointer form for everything else.

## Complexity and when to choose it

A pointer tree costs one link per edge and one visit per node for any walk, with the recursion as deep as the tree is tall. An array tree costs one slot per position, so a complete tree of `n` nodes costs `n` slots and a chain of `n` nodes costs up to `2^n`. Choose the pointer form when the shape is unknown or lopsided, and the array form when the structure is deliberately complete, as in a heap, or when a question is about positions rather than shapes.

## Template implementation

The row's engine: the slot arithmetic that replaces every reference.

```java
    public int leftOf(int index) {
        check(index);
        return 2 * index + 1;
    }
```

## Where it goes wrong

- Writing both children at `2i + 1`, which puts them in one slot.
- Skipping a gap, which shifts every value after it and changes the tree.
- Trimming the array by the number of values instead of the widest index, which drops the last gaps.
- Using the array form for a deep chain, where the slots double at every level.
- Leaving a reference unset in the pointer form, which cuts a subtree off silently.
- Treating a missing root as an error rather than as the empty tree.

The two forms are taken apart on the [pointer page](../18-trees/explanations/rp-nodes.md) and the [array page](../18-trees/explanations/rp-array.md), and the [first lesson](../18-trees/notes/02-binary-tree-representation.md) shows both for one tree.

![Diagram: two forms of one tree](diagrams/binary-tree-representation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A binary tree is nodes and edges] --> B[The pointer form stores two references per node]
  B --> C[A missing child is an empty reference]
  C --> D[The array form stores one slot per position]
  D --> E[The children of slot i sit at 2i plus 1 and 2]
  E --> F[A gap marks a missing child]
  F --> G[Both forms describe the same tree]
```

</details>
