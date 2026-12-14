[Trees](../README.md) | [Repository root](../../README.md)

# The inorder as a ruler

## Why the inorder decides the sizes

The inorder lists every value of the left subtree before the root and every value of the right subtree after it. So the root's position in the inorder is a count: the number of values before it is the size of the left subtree, and the number after it is the size of the right subtree.

That count is the only thing the build needs to cut the other traversal into two pieces.

## Cutting the preorder

The preorder holds the root first. The next `leftSize` values are the whole left subtree, in preorder, and the rest are the right subtree. So the two calls take the ranges that follow from the count.

## Cutting the postorder

The postorder holds the root last. The values before it are the left subtree followed by the right subtree, so the right piece sits immediately before the root and the left piece sits before that. The right subtree is built first because its piece is the one that touches the root.

## Why a map

Finding the root's position by scanning the inorder piece is a loop inside the recursion, and on a chain of values every piece is nearly the whole array. A map from value to position answers the same question in one step, built once before the recursion starts. That is the whole reason the technique is named after a map: the recursion is the easy half.

## The offsets

The preorder call carries four bounds: where its piece starts and ends, and where the matching inorder piece starts and ends. The left call starts one past the root and runs for `leftSize` values; the right call starts after that and runs to the end of the piece. The inorder bounds are the two sides of the split. Nothing else is needed, because the sizes come from the split.

![Diagram: the split](../diagrams/bld-split.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Root from the traversal] --> B[Its position in the inorder]
  B --> C[Count on the left]
  C --> D[Count on the right]
  D --> E[Cut the other traversal]
```

</details>
