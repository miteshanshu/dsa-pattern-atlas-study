# The recursion and a loop with a stack

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: the methods](../diagrams/tree-traversal-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Recursion: the call stack holds the path"] --> B
 B["Loop: our own stack holds the path"] --> C
 C["Same lists for all three orders"] --> D
 D["Postorder needs a trick in a loop"] --> E
 E["Depth limit moves, not vanishes"]
```

</details>

## Two ways to walk a tree

- The recursion of the lesson. The call stack of the machine holds the nodes whose calls have not returned.
- A loop with a stack of our own. The stack holds the nodes that wait. The class `TreeOracle` has all three orders this way.

## How the loop works for each order

- Preorder: pop a node, add its value, push its right child and then its left child, so the left child is popped first.
- Inorder: go left as far as possible and push every node on the way, then pop a node, add its value and go to its right child.
- Postorder: do the preorder variant that pushes the left child first, so the order is node, right, left, and reverse the list at the end. That is a trick. It gives the right list, but a node is added before its children are walked, so it cannot be used when the node must wait for what its children report, as in problem 1325.

## Same lists

The recursion and the loops give the same lists for 600 random trees of up to 39 nodes with values from -9 to 9, and the practice tests compare problem 144 with the loop for 500 more. They are built from different ideas, one with the machine stack and one with a stack we manage, so the match is a useful check. They share one assumption: both read the same tree, so they do not check the tree builder.

## Where each wins

- The recursion is the shortest, and its shape matches the proof. It is the only form that lets a node use what its children return without extra bookkeeping.
- The loop has no limit from the call stack. Its own stack still grows with the height, but it lives on the heap, which is much larger than a thread stack. Problem 144 asks for this form as a follow-up.
- The loop is harder to write for postorder, and harder to change when the work needs both children.

## The cost

Both make `n` visits and hold at most `h` nodes at once for a tree of height `h`. The recursion makes `2n + 1` calls. The loop makes `n` pops. Both are linear in `n`.

## Measured against the tests

The tests compare the three orders with the loops for random trees, check `2n + 1` calls and `3n` events for the trace, run chains of 5000 nodes, and compare 113 and 1325 with a stack of partial paths and with repeated removal of leaves. The depth that the default stack holds is not a tested promise of the repository. It was measured once on the build machine.
