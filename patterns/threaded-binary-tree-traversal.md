[Patterns](../README.md) | [Repository root](../README.md)

# Threaded Binary Tree Traversal

## Central idea and why it works

An inorder walk has to come back to a node after reading its left subtree, and a stack or a recursion normally remembers that. A threaded walk borrows the tree itself: the rightmost node of a left subtree has an empty right reference, and that node is exactly the last one read before the walk returns upward, so the reference can hold the way home.

The rules:

- If the current node has no left child, read it and move right.
- Otherwise find the rightmost node of its left subtree, stopping at the current node as well as at an empty reference.
- If that reference is empty, point it at the current node and move left: the thread is made.
- If it already points at the current node, clear it, read the node and move right: the thread is given back.

## Complexity and when to choose it

Every edge is crossed a constant number of times, so the time is linear in the nodes, and the extra space is two references rather than the height. Choose it when constant space is the point, and avoid it when the tree must stay untouched while the walk runs, since the threads change it until they are cleared.

## Template implementation

The row's engine: the walk, one thread at a time.

```java
    public int[] inorder(MorNode root) {
        threads = 0;
        unthreads = 0;
        steps = 0;
        List<Integer> out = new ArrayList<>();
        MorNode current = root;
        while (current != null) {
            steps++;
            if (current.left == null) {
                out.add(current.value);
                current = current.right;
            } else {
                MorNode last = current.left;
                while (last.right != null && last.right != current) {
                    last = last.right;
                }
                if (last.right == null) {
                    last.right = current;
                    threads++;
                    current = current.left;
                } else {
                    last.right = null;
                    unthreads++;
                    out.add(current.value);
                    current = current.right;
                }
            }
        }
        int[] values = new int[out.size()];
        for (int at = 0; at < values.length; at++) {
            values[at] = out.get(at);
        }
        return values;
    }
```

## Where it goes wrong

- Leaving a thread in place, which turns the tree into a loop for the next reader.
- Reading a node when its thread is made instead of when it is cleared, which breaks the order.
- Searching for the rightmost node without stopping at the current node, so the search follows its own thread.
- Expecting a right chain to need threads, when it has no left child anywhere.
- Stopping the walk early and leaving the threads behind.

The thread is taken apart on the [thread page](../18-trees/explanations/mor-thread.md), the cost on the [cost page](../18-trees/explanations/mor-cost.md), and the [lesson](../18-trees/notes/27-morris-traversal.md) walks one tree thread by thread.

![Diagram: a borrowed reference](diagrams/threaded-binary-tree-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Find the rightmost of the left] --> B[Point it back]
  B --> C[Walk left]
  C --> D[Clear the thread and read]
  D --> E[Two references of space]
```

</details>
