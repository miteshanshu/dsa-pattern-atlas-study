[Trees](../README.md) | [Repository root](../../README.md)

# Two ways to flatten

## The forms

Both forms produce the same chain and differ in what they cost.

| Form | How it moves a subtree | Extra space |
| --- | --- | --- |
| Reverse preorder | Links each node to the tail, from the end of the order | The height |
| Iterative rewiring | Moves each left subtree under its own right end | Constant |

## The reverse preorder walk

The walk runs right, left, node, so the last node it meets is the head of the chain. Each node points its right child at the tail and becomes the tail. It is the shorter form to read, and its time is one visit per node, but it needs the call stack, so a chain of deep nodes is a risk.

## The iterative rewiring

The loop stays on the chain being built. At each node with a left child it finds the rightmost node of that left subtree, hangs the right subtree there, moves the left subtree to the right and clears the left. It is longer to read and its inner walk costs extra steps on a left chain, but its extra space is constant.

## Which to choose

The reverse walk is the default, because it is shorter and its time is one visit per node. The iterative form is worth writing when the tree may be deep enough to overflow the call stack, or when the question asks for constant extra space.

![Diagram: the two forms](../diagrams/flat-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk right, left, node] --> B[Link each node to the tail]
  B --> C[Or move each left subtree]
  C --> D[Constant space, more steps]
```

</details>
