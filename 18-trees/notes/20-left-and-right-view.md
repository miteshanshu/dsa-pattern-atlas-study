[Trees](../README.md) | [Repository root](../../README.md)

# 20. Left and Right View

## The problem in one line

The left view is the first node of every level and the right view is the last, and either can be read by a level walk or by a depth-first walk that carries the depth.

## Two edges of the same rows

The [level order row](06-level-order-traversal.md) printed every level as a line. This row keeps one node from each line: the first for the left view and the last for the right. Nothing about the tree changes between the two views, only which end of the row is read.

The two views answer a plain question. If you stood at the left of the tree and looked across, you would see the first node of each level; from the right you would see the last one.

## On the lesson tree

The lesson tree has one at the root, two and three below it, four and five under two, and six under three's right. Its levels are one, then two and three, then four, five and six.

The left view is one, two, four and the right view is one, three, six, from six visits and three levels. The level walk reads the ends of each row. The depth-first walk reaches the same two sets by recording the first node it meets at each depth, walking left first for one view and right first for the other.

## The code

The level walk records the first entry of each level:

```java
    /** The first value on each level, top to bottom. */
    public List<Integer> leftByLevel(LrvNode root) {
        reset();
        List<Integer> found = new ArrayList<>();
        if (root == null) {
            return found;
        }
        List<LrvNode> level = new ArrayList<>();
        level.add(root);
        while (!level.isEmpty()) {
            found.add(level.get(0).value);
            List<LrvNode> next = new ArrayList<>();
            for (LrvNode node : level) {
                visits++;
                if (node.left != null) {
                    next.add(node.left);
                }
                if (node.right != null) {
                    next.add(node.right);
                }
            }
            level = next;
            levels++;
        }
        return found;
    }
```

The depth-first walk records the first visit at each depth:

```java
    private void sweep(LrvNode node, int depth, List<Integer> found) {
        if (node == null) {
            return;
        }
        visits++;
        if (depth == found.size()) {
            found.add(node.value);
        }
        levels = Math.max(levels, depth + 1);
        sweep(node.left, depth + 1, found);
        sweep(node.right, depth + 1, found);
    }
```

The engine with all four walks, the array-form oracle and the two practice problems are in [LrvViews](../src/main/java/atlas/atlrv/LrvViews.java) and the files beside it.

## What it costs

Both walks visit every node once, so the cost is linear in the nodes. The level walk holds the widest level, and the depth-first walk holds the height, which is smaller on a narrow tree and larger on a wide one.

## Where it goes wrong

- Reading the first entry of the queue instead of the first entry of the level.
- Pushing children before the current level is finished, which mixes two levels.
- Recording the last visit at a depth instead of the first, which gives the wrong edge.
- Swapping the two recursive calls, which swaps the two views.

The [level order guide](../../patterns/level-order-rows.md) and the [depth guide](../../patterns/dfs-depth.md) carry the two techniques, and the [comparison](../comparisons/lrv-forms.md) sets them side by side.

![Diagram: the two views of one tree](../diagrams/20-left-and-right-view.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk one level at a time] --> B[Take the first for the left]
  B --> C[Take the last for the right]
  C --> D[Or walk depth first]
  D --> E[The first visit at a depth wins]
```

</details>
