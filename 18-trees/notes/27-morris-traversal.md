[Trees](../README.md) | [Repository root](../../README.md)

# 27. Morris Traversal

## The problem in one line

An inorder walk normally needs a stack or a recursion to remember the way back, and a threaded walk borrows the tree's own empty right references to do the same job with no extra space.

## The borrowed reference

Every node whose left subtree exists has a rightmost node in that subtree. That node's right reference is empty, so the walk can point it back at the node above and use it as a way home. The tree is changed while the walk runs and given back as it finishes, so the walk costs no memory beyond two references.

## The rules

At each step, look at the current node.

- If it has no left child, read it and move to its right child.
- Otherwise find the rightmost node of its left subtree. If that node's right reference is empty, point it at the current node and move left, which is a thread being made.
- If that reference already points at the current node, the left subtree has been read: clear the reference, read the current node and move right, which is a thread being given back.

## On the lesson tree

The lesson tree is a balanced search tree of fifteen values, one to fifteen. Its inorder is one to fifteen, and the walk makes seven threads and gives all seven back, in twenty-two steps of the outer loop.

A right chain makes no threads at all, because no node has a left child, and it takes one step per node. A left chain of three makes two threads and takes five steps, because each thread has to be found and then given back.

## The code

The walk, one thread at a time:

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

The engine with the walk, the shape reader and the tree builders is in [Morris](../src/main/java/atlas/atmorris/Morris.java) and the files beside it.

## What it costs

Each edge of the tree is crossed a constant number of times while a thread is found, made and given back, so the time is linear in the nodes. The extra space is two references, which is what the walk exists for. The price is that the tree is briefly modified, so the walk cannot be run concurrently with another reader and must give every thread back.

## Where it goes wrong

- Leaving a thread in place, which turns the tree into a loop for the next reader.
- Reading the node when the thread is made instead of when it is given back, which breaks the order.
- Looking for the rightmost node without stopping at the current node, which walks into the thread itself.
- Assuming a right chain still needs threads, when it needs none.
- Using it where a stack is fine, since the constant space is its only advantage.

The [thread page](../explanations/mor-thread.md) and the [cost page](../explanations/mor-cost.md) take the two halves apart, the [comparison](../comparisons/mor-forms.md) sets the forms side by side, the [thread ledger](../worked-examples/mor-ledger.md) follows every thread of the lesson, and the [guide](../../patterns/threaded-binary-tree-traversal.md) carries the technique.

![Diagram: a borrowed reference](../diagrams/27-morris-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Find the rightmost of the left] --> B[Point it back at the node]
  B --> C[Walk left]
  C --> D[Read, then clear the thread]
  D --> E[Two references, no stack]
```

</details>
