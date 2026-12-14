[Patterns](../README.md) | [Repository root](../README.md)

# Level Order With a Queue

## Central idea and why it works

A level order walk reads a tree one level at a time, and a queue is what makes that possible. The queue holds the children of the level just read, so its contents are always exactly the next level, and its size at the start of a pass is that level's width. Taking that many nodes out, and pushing each node's children behind the ones still waiting, reads one level and lines up the next without ever mixing them.

The rules:

- Start with the root in the queue, and an empty queue means the walk is over.
- Read the queue's size before the pass, because the size changes as children are pushed.
- Take exactly that many nodes, so one pass is one level.
- Push a node's left child before its right child, so a level reads left to right.
- A marker can end a level instead of a count, at the price of one extra entry per level.

## Complexity and when to choose it

Every node is visited once, so the cost is linear, and the queue holds at most one level, so the extra space is the widest level rather than the height. Choose it for anything phrased as a level, a width, a row, a view from one side, or a shortest number of steps in an unweighted tree or graph. Prefer a depth-first walk when the question is about a path or a subtree rather than a row.

## Template implementation

The row's engine: the size read, then exactly that many nodes.

```java
    public List<List<Integer>> bySize(LevelNode root) {
        visits = 0;
        queueMax = 0;
        markers = 0;
        levels = 0;
        List<List<Integer>> found = new ArrayList<>();
        Deque<LevelNode> queue = new ArrayDeque<>();
        if (root != null) {
            queue.add(root);
        }
        while (!queue.isEmpty()) {
            int width = queue.size();
            if (width > queueMax) {
                queueMax = width;
            }
            List<Integer> level = new ArrayList<>();
            for (int at = 0; at < width; at++) {
                LevelNode node = queue.remove();
                visits++;
                level.add(node.value);
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            found.add(level);
            levels++;
        }
        return found;
    }
```

## Where it goes wrong

- Reading the size inside the loop, which mixes two levels in one list.
- Pushing children before taking the node out, which reads a level twice.
- Using a stack instead of a queue, which turns the walk depth first.
- Forgetting that the queue's largest size is the widest level, not the height.
- Counting the marker as a node, which adds a gap or crashes.

The two forms are taken apart on the [size page](../18-trees/explanations/lo-queue.md) and the [marker page](../18-trees/explanations/lo-marker.md), and the [first lesson](../18-trees/notes/06-level-order-traversal.md) walks one tree both ways.

![Diagram: one level at a time](diagrams/level-order-queue.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A queue reads a tree one level at a time] --> B[It holds the children of the level just read]
  B --> C[Its size is the width of the next level]
  C --> D[Take exactly that many nodes out]
  D --> E[Push each node's children behind]
  E --> F[A marker can end a level instead of a count]
```

</details>
