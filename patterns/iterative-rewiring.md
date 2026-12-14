[Patterns](../README.md) | [Repository root](../README.md)

# Iterative Rewiring

## Central idea and why it works

A tree can be flattened without recursion or a stack by moving each left subtree to the right of its own node, and hanging the right subtree at the end of it. The loop never needs to remember where it came from, because it only ever moves forward along the chain it is building.

The rules:

- Step along the right references, one node at a time.
- At a node with a left child, find the rightmost node of that left subtree.
- Hang the node's right subtree under that rightmost node.
- Move the left subtree to the right, clear the left reference, then step right.

## Complexity and when to choose it

The outer loop takes one step per node, and the inner walk to the rightmost node of a left subtree costs a step per right edge it crosses, so the time is linear on a balanced tree and quadratic on a left chain. The extra space is constant, which is the reason to choose it: no recursion, no stack, no list.

## Template implementation

The row's engine: the loop and its three writes.

```java
    public FlatNode rewire(FlatNode root) {
        steps = 0;
        links = 0;
        FlatNode node = root;
        while (node != null) {
            steps++;
            if (node.left != null) {
                FlatNode last = node.left;
                while (last.right != null) {
                    last = last.right;
                }
                last.right = node.right;
                links++;
                node.right = node.left;
                links++;
                node.left = null;
                links++;
            }
            node = node.right;
        }
        return root;
    }
```

## Where it goes wrong

- Hanging the right subtree on the left subtree's root instead of its rightmost node, which loses the preorder.
- Moving the left subtree before the right subtree is attached, which drops it.
- Forgetting to clear the left reference, so the node still has two children.
- Stepping left after the moves instead of right, which walks a subtree that has already been moved.
- Using it on a tree whose left spine is very deep and expecting linear time.

The two forms are taken apart on the [rewiring page](../18-trees/explanations/flat-rewire.md) and the [reverse walk page](../18-trees/explanations/flat-reverse.md), and the [lesson](../18-trees/notes/24-flatten-binary-tree.md) runs both on one tree.

![Diagram: the rewiring loop](diagrams/iterative-rewiring.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Step along the chain] --> B[Find the left's rightmost]
  B --> C[Hang the right there]
  C --> D[Move the left over]
  D --> E[Clear and step right]
```

</details>
