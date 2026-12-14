[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for a code

## Two problems, two codes

Both problems write a tree out and read it back, and they differ in what the text has to carry.

- [297, Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) allows any code, because the tree is general, so the text has to carry the shape.
- [449, Serialize and Deserialize BST](https://leetcode.com/problems/serialize-and-deserialize-bst/) works on a search tree, so the ordering itself carries the shape and the text can be the values alone.

## How to work them

For 297, write a preorder with a marker for every empty child, then read it back with one token per step: a marker returns an empty child, a value returns a node whose two children are read from what follows.

For 449, write the preorder of the search tree with no markers, then read it back while carrying the allowed range: a value joins the current subtree only if it lies between the bounds, and the bounds tighten as the recursion descends.

## Order

Do 297 first, because it is the general code and the markers make the shape explicit. Then do 449, where the ordering replaces the markers and the reader has to carry bounds instead.

## What to watch

- 297 must write a marker for a missing child, or the shape is lost.
- 297's reader must not treat a marker as a value.
- 449 must rebuild with bounds, not by looking for a split value.
- Both must return the same shape they were given, including a single node and a tree that leans one way.

![Diagram: two problems on one walk](../diagrams/code-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[297 writes markers] --> B[Any tree can be read back]
  B --> C[449 writes values only]
  C --> D[The bounds rebuild the shape]
```

</details>
