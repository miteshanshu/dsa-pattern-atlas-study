[Patterns](../README.md) | [Repository root](../README.md)

# Successor/Predecessor Replacement

## Central idea and why it works

When a node with two children has to leave a search tree, neither child can take its place: the left child is smaller than everything on the right and the right child is larger than everything on the left. The node's value has to be replaced by a value that sits between the two sides, and the rule offers exactly one candidate from each side. The successor is the smallest value of the right subtree, and the predecessor is the largest value of the left subtree. Both are easy to remove, because the leftmost node of a subtree has no left child and the rightmost has no right child.

The rules:

- Find the node first, with the same descent as a search.
- A leaf is one link set to null, and a node with one child lifts that child.
- A node with two children takes the successor's value and then removes the successor from the right subtree.
- The successor is the leftmost node of the right subtree, so it has no left child and leaves cleanly.
- The predecessor is the mirror case and gives another valid tree with the same values.
- Remove the replacement after taking its value, or the value appears twice.

## Complexity and when to choose it

A removal costs the depth of the tree to find the node, plus the height of the right subtree when a replacement is needed, because the successor has to be found and then removed. The extra space is the depth of the recursion, which is the height of the tree.

Choose the successor when a stable convention matters, as most libraries do, and the predecessor when the other side is shallower. Choose neither for a leaf or a one-child node, where the answer is a link change.

## Template implementation

The row's removal, with the replacement made before the recursion continues:

```java
    private BstNode remove(BstNode node, int value, boolean successor) {
        if (node == null) {
            return null;
        }
        steps++;
        path.add(node.value);
        if (value < node.value) {
            node.left = remove(node.left, value, successor);
            return node;
        }
        if (value > node.value) {
            node.right = remove(node.right, value, successor);
            return node;
        }
        if (node.left == null) {
            return node.right;
        }
        if (node.right == null) {
            return node.left;
        }
        replacements++;
        if (successor) {
            int next = smallest(node.right);
            BstNode lifted = new BstNode(next, node.left, node.right);
            lifted.right = remove(lifted.right, next, successor);
            return lifted;
        }
        int previous = largest(node.left);
        BstNode lifted = new BstNode(previous, node.left, node.right);
        lifted.left = remove(lifted.left, previous, successor);
        return lifted;
    }
```

## Where it goes wrong

- Returning null when the value is not found, which drops the whole tree.
- Lifting one child of a two-child node, which puts a whole side on the wrong side of the other.
- Copying the successor's value without removing the successor, which leaves the value twice.
- Choosing the successor of the node instead of the leftmost of its right subtree, which can pick a value that is not the smallest larger one.
- Forgetting that the root can be replaced, and that the new root is the successor when the root is removed.
- Assuming the removal keeps the tree balanced, when it can make one side taller than the other.

The removal is taken apart on the [fourth lesson](../19-binary-search-trees-bst/notes/04-delete-in-bst.md), and [the three shapes](../19-binary-search-trees-bst/explanations/del-shapes.md) and [why the successor works](../19-binary-search-trees-bst/explanations/del-successor.md) show the replacement at work.

![Diagram: the successor and the predecessor](diagrams/successor-predecessor-replacement.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The node's value must stay between its sides] --> B[Its successor is the next larger value]
  B --> C[Which has no left child]
  C --> D[So it leaves cleanly]
  D --> E[The predecessor is the mirror case]
  E --> F[Either keeps the order]
```

</details>
