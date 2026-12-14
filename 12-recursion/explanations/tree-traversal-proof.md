# Why the walk is correct

[Recursion](../README.md) | [Repository root](../../README.md)

This page proves that a walk visits every node exactly once in the claimed order, and that the counts of the calls and the depth are right.

![Diagram: the invariant](../diagrams/tree-traversal-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Claim: a call lists its whole subtree"] --> B
 B["Base: a missing node lists nothing"] --> C
 C["Assume it for both children"] --> D
 D["Left list, node, right list"] --> E
 E["So it holds for the node"]
```

</details>

## What a call promises

Let `walk(node)` be a call. The promise is this. The call adds to the shared list the value of every node of the subtree of `node`, once each, and nothing else, in the chosen order, and it leaves the nodes unchanged. A missing node has an empty subtree.

## The proof by induction on the number of nodes

For a missing node the subtree is empty, the call adds nothing, and the promise holds. Assume it for every subtree with fewer nodes than the subtree of `node`. Both children have fewer nodes. So the call for the left child adds exactly the values of the left subtree, and the call for the right child adds exactly the values of the right subtree. The call for `node` adds its own value once. In preorder that is before the two calls, so the list gets the node, the left values and the right values, in that order. In inorder it is between them, and in postorder after them. Every value of the subtree is added once, because the node, the left subtree and the right subtree share no node. The promise holds.

## Why the three orders differ

The three orders list the same values. They differ only in the position of the node among its two subtrees. That is why the tree of `1` with children `2` and `3` gives `1 2 3`, `2 1 3` and `2 3 1`. A chain that always goes right gives the same list in preorder and inorder, and the reverse in postorder. A chain that always goes left gives the reverse of preorder in inorder and in postorder. The tests use chains of 5000 nodes to check that the orders of a deep tree still have the right length.

## The calls

A walk makes one call for each node and one call for each missing child. A tree with `n` nodes has `n - 1` links between nodes and `n + 1` missing children, since every node has two child places and `n - 1` of the `2n` places are taken. So the calls are `n + (n + 1) = 2n + 1`. The tests count the calls by running a walk and compare with `2n + 1` for 600 random trees.

## The depth

A call waits until its children return, so the calls waiting at one moment are the calls along one path from the root, plus the call for the missing child at its end. For a tree of height `h`, counted in nodes, that is at most `h + 1`. The height is between about `log2(n)` and `n`, so the depth is that large too. A chain of 5000 nodes has 5001 calls waiting at the deepest moment.

## What the proof does not prove

It does not prove anything about the three practice problems. Their reductions have their own proofs, on the solution pages. It does not say that the recursion is safe for every tree: the stack limit is a property of the machine and not of the proof. And it does not cover trees with parent links or cycles, which are not trees of this lesson.
