# Tree Traversal

[Recursion](../README.md) | [Repository root](../../README.md)

## A call for a node

A binary tree is a node with a value, a left child and a right child, and either child may be missing. Traversal means visiting every node once, in an order. The PDF row is Tree Traversal and names one technique, DFS Recursion. DFS means depth first: go down one side of a node as far as possible before the other side.

The state of a call is one node. The call makes one call for the left child and one for the right child. A missing child is a call too, and it returns at once, which is the base case. The call also does its own work, and the only choice is when. Before the two calls is preorder, between them is inorder, and after them is postorder. The three orders use the same calls, and only the moment of the work moves.

For the tree `1` with children `2` and `3`, preorder is `1 2 3`, inorder is `2 1 3` and postorder is `2 3 1`. The tree has 3 nodes and the walk makes 7 calls, because each node makes a call for each child and the root is called once.

![Diagram: Tree Traversal](../diagrams/14-tree-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A call gets one node"] --> B
 B["Missing node: return at once"] --> C
 C["Call for the left child"] --> D
 D["Call for the right child"] --> E
 E["Work goes before, between or after"]
```

</details>

## Where the work goes

Preorder gives a node its turn before anything below it. It suits work that carries information downward, such as a path built so far. Inorder gives the left subtree its turn first, so on a search tree it lists the values in increasing order. Postorder gives a node its turn after both subtrees, so the node can use what they report. Problem 113 builds a path on the way down and takes a value back on the way up. Problem 1325 decides about a node only after both children have been cleaned.

## What the calls cost

A tree with `n` nodes has `n + 1` missing children, so a walk makes `2n + 1` calls. For 9 nodes that is 19. The calls waiting at one time are the calls on one path from the root, so at most the height plus one for the missing child at the bottom. A balanced tree is shallow. A chain of 5000 nodes is 5000 deep, and the stack of the thread must hold it. In this build the default stack held a chain of 4000 for problem 113 and overflowed at 8000, so the tests that use 5000 run on a thread with a larger stack. The practice page says more.

## What a call owns

A call owns its node and the promise that it visits that node and everything below it exactly once, in the chosen order. It does not own the list that collects the values. The list is shared, so a call appends to it and never rebuilds it. In problem 113 the shared path is also owned by the caller: whatever a call adds to the path, it removes before it returns.

## What the task asks

The PDF row names one technique, DFS Recursion, and no other row of the PDF names it. Three questions guide this lesson.

1. What is the state of a call, and which calls does a node make?
2. What does the moment of the work change?
3. How deep can the calls go, and what does that cost?

## The shape beyond one list

The same walk answers other questions. A call can return a value to its caller, such as the height. A call can carry a value down, such as the sum so far. A call can change the tree, such as a call that returns the node to keep. Problem 144 is the plain walk. Problem 113 carries a path down and undoes it on the way up. Problem 1325 returns the node to keep, and the caller stores it.

## Mistakes worth naming

- Forgetting the base case for a missing child, so the call reads a field of nothing.
- Adding the value at the wrong moment and getting a different order than the one asked for.
- Sharing a path list and recording it without a copy, so every recorded path changes later.
- Forgetting to take the value back from the path before returning.
- Assuming that recursion is safe for any tree. A long chain can overflow the stack.
- Counting only the nodes and not the calls for missing children.

## Habits that keep it correct

- Say what a call must do for its node before you write it.
- Write the base case first.
- Run a tree of 1, 2 and 3 nodes by hand, and a chain.
- Check the orders against a second method, such as a loop with a stack.
- Know the largest height the task allows.

## Questions to answer before moving on

- Which order lists a search tree in increasing order, and why?
- How many calls does a tree of 4 nodes make?
- Why does a call for problem 113 remove its value before it returns?
- What changes in the calls if the work moves from before to after?
- What is the deepest the calls can go for 5000 nodes?

## Where to go next

Read [why the walk is correct](../explanations/tree-traversal-proof.md), the [contract of the classes](../explanations/tree-traversal-contract.md), and the [comparison of the recursion and a loop with a stack](../comparisons/tree-traversal-versus-loop.md). Then follow the [worked ledger](../worked-examples/tree-traversal-ledger.md) and solve the [practice set](../problem-sets/tree-traversal-practice.md): 144, 113 and 1325. The guide is [DFS recursion](../../patterns/dfs-recursion.md). The earlier lesson [Generate Subsets](11-generate-subsets.md) also makes two calls per step, and the previous lesson is [Tower of Hanoi](13-tower-of-hanoi.md).
