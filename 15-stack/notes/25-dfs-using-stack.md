[Stack](../README.md) | [Repository root](../../README.md)

# DFS Using Stack

## The row and what it asks

The row before this one kept a history in two stacks. This row walks a tree: every node is visited before its children, or after them, and the order has to come out exactly right without a single recursive call.

A recursive walk keeps its pending work in the call stack, one frame per node still waiting to be finished. This row makes that stack a real one, so the pending nodes are values in a `Deque` and the order they leave decides the order the tree is read.

The row has one mapped technique, [Iterative Depth-First Search](../../patterns/iterative-depth-first-search.md), and it had no guide before it, so this row creates the guide and its diagram.

## Why a stack is the right container

Depth first means the most recent thing pushed is the next thing visited. A stack gives exactly that: the last value in is the first one out, so pushing a node's children as it is visited puts the left child on top, and the walk goes down the left side before it ever comes back.

A queue would give the opposite habit: the oldest waiting node leaves first, so the tree would be read level by level. The container is the whole difference between depth first and breadth first, and the row's comparison page says so plainly.

## Three orders, one container

The order the values are recorded in is the only thing that changes between the three walks.

- Preorder records a node when it is popped, then pushes its right child and then its left, so the left child is on top.
- Inorder pushes the whole left spine first, pops one node, records it, and then walks the right subtree the same way.
- Postorder records a node when it is popped, but writes it to the front of the answer, and pushes its left child before its right, so the answer ends up left, right, root.

An n-ary node has a list of children instead of two, so they are pushed from the last to the first, and the first child leaves the stack first.

## What the row counts

- One push and one pop per node, so both counts equal the number of nodes.
- The visits, which is the same number again.
- The deepest the stack ever got, which for a balanced tree is about the height and for a chain is the number of nodes.

## The lesson sequence

The tree is `1` with children `2` and `3`, `2` with children `4` and `5`, `5` with children `6` and `7`, and `3` with a right child `8` whose left child is `9`.

- Preorder gives `1`, `2`, `4`, `5`, `6`, `7`, `3`, `8`, `9`.
- Inorder gives `4`, `2`, `6`, `5`, `7`, `1`, `3`, `9`, `8`.
- Postorder gives `4`, `6`, `7`, `5`, `2`, `9`, `8`, `3`, `1`.
- Every walk makes nine pushes and nine pops, the stack never holds more than three nodes, and the deepest path is four nodes.

## What the answer has to keep true

- All three orders agree with the recursive walks on hundreds of random trees, in the tests and in the native harness.
- Every walk visits every node exactly once, which the counts and the lengths both check.
- An empty tree gives an empty answer and a depth of zero, and a single node is its own three orders.
- A chain of a hundred nodes walks without any recursion, because the stack is heap memory rather than call frames.
- The stack depth reported is the deepest the stack actually got, not an estimate from the height.

## Where this goes next

This is the last row of chapter 15. The practice problems here ask for the two orders that are hardest to get from a stack alone: a postorder, where the parent has to wait for both children, and an n-ary preorder, where the children have to be pushed in reverse.


![Diagram: the pending nodes on a stack](../diagrams/25-dfs-using-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The walk needs a place to wait"]
 A --> B["A stack holds the nodes still to visit"]
 B --> C["The top is visited next"]
 C --> D["Children go on in reverse"]
```

</details>
