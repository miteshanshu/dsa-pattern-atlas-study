[Trees](../README.md) | [Repository root](../../README.md)

# The pointer form

## One node, two references

A node holds one value and two references, one to its left child and one to its right child. A reference that points at nothing means that child is missing. The whole tree is then a single reference to its root, and a missing root is the empty tree.

That is all the structure there is. Every edge in the drawing is one reference, so the pointer form costs one link per edge and nothing for a child that is absent. The shape is carried by the references rather than by the positions, which is why any shape at all can be stored, however lopsided.

## Reading the lesson tree

The lesson's tree has four at the root, two and seven below it, and one, three, six and nine at the bottom. In the pointer form the root's left reference points at the node holding two, and its right reference points at the node holding seven. The node holding two points at one and three, the node holding seven points at six and nine, and the four leaves point at nothing on both sides.

Every one of those facts is read in no steps: a reference is either there or it is not. What costs steps is finding a node by its value, because the references only run downwards. A search for the node holding nine has to walk from the root, and on this tree that is three edges.

## Building one

Building a pointer tree is a matter of creating a node and then setting its two references, which is why the form suits trees that are built as they are read. A node that is created before its children can be pointed at later, and a node that is never created is simply a reference that stays empty.

The cost of that flexibility shows up when the tree is deep: a chain of ten thousand nodes is ten thousand references, and a walk down it is ten thousand steps. The form does not care whether the tree is balanced, which is both its strength and its risk.

## Where it goes wrong

- Leaving a reference unset when a child is meant to exist, which silently cuts a subtree off.
- Pointing two parents at one node, which turns a tree into a graph with a shared child.
- Walking a reference that is empty without checking it first.
- Treating a missing root as an error rather than as the empty tree.

![Diagram: one node and two references](../diagrams/rp-nodes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A node holds one value] --> B[It holds a left reference]
  B --> C[It holds a right reference]
  C --> D[An empty reference means no child]
  D --> E[The whole tree is one reference to its root]
```

</details>
