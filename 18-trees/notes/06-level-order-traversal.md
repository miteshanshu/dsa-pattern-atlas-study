[Trees](../README.md) | [Repository root](../../README.md)

# 06. Level Order Traversal

## The problem in one line

A level order walk reads a tree one level at a time, top to bottom and left to right, which a queue does by holding the children of the level it has just read.

## Why it works

Every walk so far has gone down one branch as far as it could. Level order does the opposite: it finishes a level before it starts the next one, so the answer comes out as rows rather than as paths. That is the shape a question about widths, averages, views or shortest distances wants.

The queue is what makes it work. It starts with the root. When the root is taken out, its two children go in behind it, so they are read next. When they are taken out, their children go in behind them, so the next level is already lined up. The queue therefore always holds exactly the children of the levels already read, which is why its size at the start of a level is that level's width.

The one thing the walk has to know is where a level ends. There are two standard answers. The first reads the queue's size before the level and takes exactly that many nodes. The second pushes a marker after the last node of each level and stops a level when the marker comes out.

## The two forms on the lesson tree

On the six-node tree both forms answer `[[1], [2, 3], [4, 5, 6]]`. The size form costs six visits, never holds more than three nodes and reports three levels. The marker form costs six visits, pushes three markers and never holds more than four entries, because the marker sits in the queue with the nodes.

## The code

The size form, which is the one to write by default.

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

The [size form](../explanations/lo-queue.md) and the [marker form](../explanations/lo-marker.md) are each taken apart on their own page, the [comparison](../comparisons/lo-forms.md) weighs them, and the [worked ledger](../worked-examples/lo-ledger.md) walks the six-node tree level by level.

## Where it goes wrong

- Reading the queue's size after the loop has started, which mixes two levels together.
- Pushing the children before taking the node out, which reads a level twice.
- Treating the marker as a node, which adds a gap to the level or crashes on it.
- Forgetting the last marker, so the final level is never closed.
- Using a stack instead of a queue, which turns the walk into a depth-first one.

![Diagram: one level at a time](../diagrams/06-level-order-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Put the root in a queue] --> B[Read the queue's size]
  B --> C[Take that many nodes out]
  C --> D[Their children go in behind]
  D --> E[So one level is read at a time]
```

</details>
