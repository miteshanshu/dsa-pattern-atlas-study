[Stack](../README.md) | [Repository root](../../README.md)

# Practice: Two Orders a Stack Alone Cannot Do

## How these were chosen

Both problems are free on LeetCode, neither had been used in either repository, and both ask for the traversal that is hardest to produce from a single stack, which is why they belong to this row rather than to a row about recursion.

145 asks for a postorder, where a parent has to wait for both children, and 589 asks for an n-ary preorder, where the children have to be pushed in reverse so the first one leaves first.

## 145. Binary Tree Postorder Traversal

The answer has to visit the left subtree, then the right subtree, then the node. With one stack the node comes off before its children, so the value is written to the front of the answer instead of the back, and the pushes go left then right.

- The official examples answer `3, 2, 1` for `1, null, 2, 3`, the nine node order `4, 6, 7, 5, 2, 9, 8, 3, 1`, nothing for an empty tree, and `1` for a single node.
- The follow up on the problem asks for the iterative form, which is exactly this row.

Read the solution: [145. Binary Tree Postorder Traversal](../solutions/binary-tree-postorder-traversal-145.md).

## 589. N-ary Tree Preorder Traversal

The answer has to visit a node and then each of its children from the first to the last. The stack pushes the children from the last to the first, so the first child is on top and leaves first.

- The official examples answer `1, 3, 5, 6, 2, 4` for `1, null, 3, 2, 4, null, 5, 6`, and the fourteen node order `1, 2, 3, 6, 7, 11, 14, 4, 8, 12, 5, 9, 13, 10`.
- The input form is a level order where every null ends a node's children, which the node builder in this package parses.

Read the solution: [589. N-ary Tree Preorder Traversal](../solutions/n-ary-tree-preorder-traversal-589.md).

## How to work them

- Write the stack contents after every push and pop before writing any code.
- For 145, decide whether the answer is built forwards with two stacks or backwards with one.
- For 589, write the children's order on paper first, then decide the push order that produces it.
- Run both official examples, then an empty tree and a single node.


![Diagram: what each problem practises](../diagrams/idf-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["145 needs the children first"]
 A --> B["589 pushes children in reverse"]
 B --> C["Both use one stack"]
```

</details>
