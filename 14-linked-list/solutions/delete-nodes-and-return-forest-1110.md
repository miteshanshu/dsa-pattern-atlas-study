[Linked List](../README.md) | [Repository root](../../README.md)

# 1110 Delete Nodes And Return Forest

## What the problem asks

A binary tree with distinct values and a list of values to delete, and the answer is the forest that remains, as the roots of its trees in any order. The official examples are the tree one to seven without three and five, answering the tree one, two and four, then six, then seven, and the tree one, two with three under the two and four, answering one tree. The official statement is at https://leetcode.com/problems/delete-nodes-and-return-forest/ and the method name delNodes is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

A node is a root of the forest when its parent is deleted or when it has no parent, so the answer is decided from the parent's side.

</details>

<details>
<summary>Hint two</summary>

A post-order walk can cut as it returns: if a child is deleted, clear the link and keep the child's own children as new roots.

</details>

<details>
<summary>Hint three</summary>

The root itself needs the same test, because it has no parent to clear a link for it.

</details>

## The solution

The set of values to delete is built once. The root is added to the forest when it survives, and then the walk cuts: for each child, if the child is deleted, the parent's link to it is cleared and the walk continues into the child so its own children are examined, and if the child survives the walk continues normally. When the walk reaches a node that is deleted, its surviving children are added to the forest, because their parent is gone.

Every link is written at most once and the tree is walked once, so time is the node count and the space is the recursion's depth.

![Diagram: Cut and promote the children](../diagrams/oe-solution-1110.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk down the tree"]
 A --> B["Cut the named nodes"]
 B --> C["Children become roots"]
 C --> D["Return the forest"]
```

</details>

## Complexity

One walk over the tree, so time is the node count, and one set lookup per node. The extra space is the deletion set and the recursion's depth.

## Where it goes wrong

- Adding a deleted node's children as roots before checking whether they are deleted themselves.
- Forgetting the root's own test, which returns a forest that still holds a deleted root.
- Clearing the parent's link but not walking into the deleted child, which loses the children below it.
- Collecting nodes first and filtering afterwards, which is correct and does more work than the cut.
