[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for the vocabulary

## Two problems, one idea

Both problems are about a relation between nodes, not about a traversal order, which is why they belong to the first row of the chapter.

- [2236, Root Equals Sum of Children](../solutions/root-equals-sum-of-children-2236.md) hands you a root and its two children and asks whether the root's value is their sum. The only words it uses are root, child and value.
- [404, Sum of Left Leaves](../solutions/sum-of-left-leaves-404.md) asks for the sum of the leaves that are left children. It needs leaf, parent and child, and it needs the side each child came from.

## How to work them

For 2236, read the two children off the root's links and add them. The problem's constraint says the tree has exactly three nodes, so a tree with a grandchild is not a tree this problem describes, and a careful solution says so rather than summing something the statement never asked about.

For 404, carry the side down the walk. A node knows nothing about whether it arrived from the left, so the walk has to remember that for it. When a node with no children is reached, it is added only if it came from the left; every other leaf adds nothing.

## Order

Do 2236 first, because it needs nothing beyond reading two links. Then do 404, which needs the same reading plus one extra piece of state. Together they cover the four words this row teaches, and the height and depth of the row are practised on the [worked ledger](../worked-examples/tt-ledger.md).

## What to watch

- 2236 refuses a tree that is not three nodes, rather than answering for a shape the statement excludes.
- 404 must not add the root when the root is the only node, because the root is not a left child.
- 404 must not add a right leaf, which is the mistake the comparison between the two problems is meant to catch.

![Diagram: the two problems](../diagrams/tt-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[2236 compares the root with its two children] --> B[404 keeps a leaf only when it is a left child]
  B --> C[Both read the parent and child links]
  C --> D[Both are one walk over the nodes]
```

</details>
