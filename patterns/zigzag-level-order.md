[Patterns](../README.md) | [Repository root](../README.md)

# Zigzag Level Order

## Central idea and why it works

A zigzag walk is a level order walk with one extra rule: the level number decides which way the level is written. The queue is untouched, so its size at the start of a pass is still the width of the next level and taking exactly that many nodes still reads one level. What changes is only the direction, and the direction is a property of the level's position, not of the tree.

The rules:

- Read every level in the same left to right order, because children are pushed left before right.
- Track the level number, which is the number of levels already in the answer.
- Write even levels as they were read, and odd levels backwards.
- Turn a level either by reversing it after it is read, or by building it with front inserts, which needs no queue at all.

## Complexity and when to choose it

Every node is visited once, so the cost is linear, and the queue holds at most one level. Choose it for anything phrased as a zigzag, a snake, a spiral or an alternating direction over rows of a tree. Prefer the plain level order walk when the direction never changes, and the bottom-up walk when only the order of the levels turns.

## Template implementation

The row's engine: the level read, then the flip.

```java
    public List<List<Integer>> byFlip(ZigNode root) {
        reset();
        List<List<Integer>> found = new ArrayList<>();
        Deque<ZigNode> queue = new ArrayDeque<>();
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
                ZigNode node = queue.remove();
                visits++;
                level.add(node.value);
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            if (levels % 2 == 1) {
                Collections.reverse(level);
                flips++;
            }
            found.add(level);
            levels++;
        }
        return found;
    }
```

## Where it goes wrong

- Reversing the level after it has been added, which leaves the answer unchanged.
- Deciding the direction from the queue's size or from a running node count instead of the level number.
- Reversing every level, which gives the first level backwards and the root last.
- Reversing before the children are pushed, which changes the next level's order.

The two forms are taken apart on the [flip page](../18-trees/explanations/zz-flip.md) and the [comparison](../18-trees/comparisons/zz-forms.md), and the [first lesson](../18-trees/notes/07-zigzag-traversal.md) walks one tree both ways.

![Diagram: one level at a time, turning](diagrams/zigzag-level-order.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A level order walk reads a tree one level at a time] --> B[The level number decides the direction]
  B --> C[Even levels are written left to right]
  C --> D[Odd levels are written right to left]
  D --> E[A reversal after the level, or a front insert during it]
  E --> F[Both produce the same alternating lists]
```

</details>
