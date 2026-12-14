[Trees](../README.md) | [Repository root](../../README.md)

# The recursion

## The recording comes last

The recursive walk is the inorder walk with the recording moved to the end: call on the left child, call on the right child, then record the value. That placement is the whole of postorder, and it is the reason postorder is the walk for questions whose answer at a node needs its children's answers first.

On the lesson tree the walk descends to four and records it, then five, then two, then six, then three, then one. The root is last, which is the property to remember: a postorder walk ends with the node it started from.

## What the frames hold

Each call keeps its node and how far it has got through its two children, and the recording happens only after both have returned. The deepest the frames reach is three, the height of the tree plus one for the call that finds an empty child.

That depth is the recursion's cost. On a chain of ten thousand nodes it is ten thousand frames, which is why the stack forms exist even though the recursion is the shortest code.

## Where it goes wrong

- Recording before the children, which is preorder.
- Recording between the children, which is inorder.
- Treating the root as special, when the root is simply the last node recorded.
- Using it on a chain of unknown length.

![Diagram: children first, then the node](../diagrams/ps-recursive.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Call the walk on the left child] --> B[Call the walk on the right child]
  B --> C[Record the node]
  C --> D[An empty child returns at once]
```

</details>
