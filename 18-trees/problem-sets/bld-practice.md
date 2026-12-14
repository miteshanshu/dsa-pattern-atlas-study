[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for a build

## Two problems, one split

Both problems build a tree from two traversals, and they differ in which traversal names the root.

- [105, Construct Binary Tree from Preorder and Inorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) reads the root from the front of the preorder.
- [106, Construct Binary Tree from Inorder and Postorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-inorder-and-postorder-traversal/) reads the root from the back of the postorder.

## How to work them

For 105, map every value to its inorder position, take the root from the front of the preorder piece, split the inorder at that position, and give the left call the next `leftSize` values.

For 106, map the same way, take the root from the back of the postorder piece, split the inorder, and build the right subtree first because its piece touches the root.

## Order

Do 105 first, because the root comes from the front and the pieces run forwards. Then do 106, where the root comes from the back and the right piece has to be taken first.

## What to watch

- 105 must build the left subtree before the right, and 106 the right before the left.
- The sizes come from the inorder split, not from the length of the piece.
- A single value builds one leaf, and the constraints promise at least one value.
- The values are unique, which is what makes the split unambiguous.

![Diagram: two problems on one split](../diagrams/bld-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[105 reads the front] --> B[106 reads the back]
  B --> C[Both split the inorder]
  C --> D[One lookup per node]
```

</details>
