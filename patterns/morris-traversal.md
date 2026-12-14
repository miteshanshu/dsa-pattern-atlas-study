[Patterns](../README.md) | [Repository root](../README.md)

# Morris Traversal

## Central idea and why it works

An inorder walk needs somewhere to keep the nodes it has descended past, and the recursion and the stack both spend space proportional to the tree's height. A binary tree of n nodes has n+1 empty references, so Morris's walk borrows them: for a node with a left subtree it finds the rightmost node of that subtree, points that node's empty right reference back at the current node, and walks left. That borrowed reference is a thread, and it leads back to the node that is due to be read once its left subtree is finished.

The rules:

- A node with no left subtree is read at once, because nothing to its left is unread.
- Otherwise find the rightmost node of the left subtree, which is the node immediately before the current one in inorder.
- If that node's right reference is empty, point it at the current node and walk left.
- If it already points at the current node, the left subtree is finished: give the reference back, read the current node, and walk right.
- Never leave a thread in place, because a later walk would follow it into a loop.

## Complexity and when to choose it

Every node is visited once and every edge at most twice, so the cost is linear and the extra space is two references, whatever the tree looks like. Choose it when the space is the constraint and the walk can be finished in one pass. Prefer the recursion or the stack when the tree must not be changed, when the walk has to pause between values, or when the code has to be obvious to a reader.

## Template implementation

The row's engine: the walk that threads, reads and unthreads in one pass.

```java
    public List<Integer> morris(InNode root) {
        visits = 0;
        threadsMade = 0;
        threadsRemoved = 0;
        List<Integer> order = new ArrayList<>();
        InNode node = root;
        while (node != null) {
            if (node.left == null) {
                visits++;
                order.add(node.value);
                node = node.right;
                continue;
            }
            InNode before = node.left;
            while (before.right != null && before.right != node) {
                before = before.right;
            }
            if (before.right == null) {
                before.right = node;
                threadsMade++;
                node = node.left;
            } else {
                before.right = null;
                threadsRemoved++;
                visits++;
                order.add(node.value);
                node = node.right;
            }
        }
        return order;
    }
```

## Where it goes wrong

- Threading a node that has no left subtree, which has no predecessor to thread from.
- Searching for the predecessor without stopping at the thread, so the search runs past it.
- Leaving a thread behind, which changes the tree and can loop a later walk.
- Reading the node before its left subtree, which is preorder.
- Using it on a tree that another thread of execution is reading at the same time.

The third form is taken apart on the [threaded page](../18-trees/explanations/in-morris.md), and the [first lesson](../18-trees/notes/04-inorder-traversal.md) walks one tree all three ways.

![Diagram: thread, read, unthread](diagrams/morris-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Inorder needs no stack if the tree lends space] --> B[A node with no left child is read at once]
  B --> C[Otherwise find the rightmost node of its left subtree]
  C --> D[Point that node's empty right reference at the current one]
  D --> E[Walk left, and later follow the thread back]
  E --> F[Give the reference back before reading the node]
```

</details>
