[Trees](../README.md) | [Repository root](../../README.md)

# The recursion

## One call per node

The recursive walk is three lines: record the node, call the walk on the left child, call the walk on the right child. An empty child returns at once, which is the only base case the walk needs.

What makes it preorder is the position of the recording. If the value is recorded before the two calls, the node comes first. Move the recording between the calls and the walk becomes inorder; move it after both and the walk becomes postorder. The three orders are one walk with the recording moved, which is why they are taught together.

## What the frames hold

Each call keeps its node and how far it has got through its two children. On the lesson tree the frames go one, two, four, then back to two, then five, then back to one, then three, then six. The deepest the frames ever get is three, which is the height of the tree plus one for the call that finds the empty child.

That depth is the recursion's real cost. On a balanced tree it is the logarithm of the node count, which is nothing; on a chain of ten thousand nodes it is ten thousand frames, which is a stack overflow in most languages. The recursion is the shorter code and the wrong tool for a tree whose shape is unknown.

## The counters

The lesson's walk counts six visits, one per node, and a maximum depth of three. Both numbers are read off the same pass, so the recursion answers "what is the order" and "how deep did it go" without a second walk.

## Where it goes wrong

- Recording after the children, which is postorder.
- Recording the empty child, which adds a value that is not in the tree.
- Assuming the depth is the number of nodes rather than the height.
- Using the recursion on a chain of unknown length.

![Diagram: record, then descend](../diagrams/po-recursive.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Call the walk on the node] --> B[Record the node's value]
  B --> C[Call the walk on the left child]
  C --> D[Call the walk on the right child]
  D --> E[An empty child returns at once]
```

</details>
