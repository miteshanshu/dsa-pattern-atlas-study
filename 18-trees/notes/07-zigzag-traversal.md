[Trees](../README.md) | [Repository root](../../README.md)

# 07. Zigzag Traversal

## The problem in one line

A zigzag walk reads a tree one level at a time, but it writes every other level backwards: the first level left to right, the second right to left, the third left to right again.

## Why it works

The queue does not change. It still holds the children of the level just read, and its size at the start of a pass is still that level's width, exactly as the [level order lesson](06-level-order-traversal.md) shows. What changes is only how the level is written down once it has been read.

That split is the whole idea. The direction is a property of the level's number, not of the walk: level zero is forward, level one is backward, level two is forward again. So the walk reads every level in the same order and the answer is assembled differently for the odd ones.

## The two forms on the lesson tree

On the six-node tree, one with two and three below it, four and five below two and six on three's right, the levels read as [[1], [2, 3], [4, 5, 6]]. The zigzag answer is [[1], [3, 2], [4, 5, 6]]: six visits, a queue of at most three, and one level turned round.

The [flip form](../explanations/zz-flip.md) reads a level and reverses it before adding it, which costs one reversal per odd level. The [front insert form](../comparisons/zz-forms.md) builds each level in place and puts an odd level's values at the front as it meets them, so no level is ever reversed, and it needs no queue at all.

## The code

The walk, with the flip at the end of each pass:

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

The full engine, its depth-first form and the counters are in [Zigzag](../src/main/java/atlas/atzig/Zigzag.java).

## What it costs

One visit per node, so the cost is linear. The queue holds one level, so the extra space is the widest level. The reversal touches each odd level once, which adds no more than the total number of nodes.

## Where it goes wrong

- Reversing the level after adding it to the answer, which leaves the answer unchanged.
- Reversing every level instead of every other one.
- Deciding the direction from the node's value or from the queue's size rather than from the level number.
- Reversing the level before the children are pushed, which changes the next level's order.

The [alternation page](../explanations/zz-alternate.md) takes the direction apart, and the [comparison](../comparisons/zz-forms.md) sets the two forms side by side.

![Diagram: every level turns](../diagrams/07-zigzag-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One level is read left to right] --> B[The next level is read right to left]
  B --> C[The level after that turns again]
  C --> D[So every level alternates direction]
  D --> E[The queue reads each level forward]
  E --> F[The direction decides how it is written out]
```

</details>
