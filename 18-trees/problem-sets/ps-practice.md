[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for the postorder walk

## Two problems, one idea

Both problems need a node's children dealt with before the node itself, which is what postorder is for.

- [872, Leaf-Similar Trees](../solutions/leaf-similar-trees-872.md) compares the leaves of two trees in left-to-right order, which is the order a postorder walk meets them.
- [1325, Delete Leaves With a Given Value](../solutions/delete-leaves-with-a-given-value-1325.md) deletes leaves and then checks the parent that may have become a leaf, which is postorder done for its side effects.

## How to work them

For 872, collect each tree's leaves with a walk that records a value only when the node has no children, then compare the two lists. The left-to-right order falls out of visiting the left child before the right.

For 1325, the walk cleans both children and then asks whether this node is now a matching leaf. Returning nothing for such a node deletes it, and because the parent is checked after its children, a parent that has just become a leaf is caught in the same pass.

## Order

Do 872 first, because it only reads. Then do 1325, which deletes and shows why the node has to be handled last. Together they cover the row's two techniques, with the stack forms practised on the [worked ledger](../worked-examples/ps-ledger.md).

## What to watch

- 872 must record a leaf, not a node with one child.
- 1325 must check the parent after both children, not before.
- 1325 must delete repeatedly, because a parent can become a matching leaf after its children go.

![Diagram: the two problems](../diagrams/ps-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[872 compares the leaves of two trees] --> B[1325 deletes leaves until none matches]
  B --> C[Both read the children before the node]
  C --> D[Both act on a leaf after its subtree]
```

</details>
