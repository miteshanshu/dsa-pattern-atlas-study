[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 99. Recover Binary Search Tree

## The statement

Two values of a binary search tree were exchanged by mistake. Restore the tree without changing its structure.

## Hints

1. The walk in order of a search tree increases, so the exchanged values are the ones that break the increase.
2. Keep the larger value of the first break and the smaller value of the last break, because two values that are far apart in the order break it twice.
3. Exchange those two values and leave every link where it is.

## The solution

```java
public final class Q99 {

    private Q99() {
    }

    /**
     * Exchanges the two misplaced values and returns the root, keeping every link where it was.
     *
     * <p>The walk in order of a search tree increases, so the two misplaced values show up as the
     * values that break the increase. The first break names the larger of the pair and the last
     * break names the smaller, which is why the two ends are kept rather than the first pair
     * alone: two values that are far apart in the order break it twice.</p>
     */
    public static BstNode recoverTree(BstNode root) {
        List<BstNode> order = new ArrayList<>();
        collect(root, order);
        BstNode first = null;
        BstNode second = null;
        for (int i = 1; i < order.size(); i++) {
            if (order.get(i).value < order.get(i - 1).value) {
                if (first == null) {
                    first = order.get(i - 1);
                }
                second = order.get(i);
            }
        }
        if (first == null) {
            return root;
        }
        return rebuild(root, first, second);
    }

    private static void collect(BstNode node, List<BstNode> order) {
        if (node == null) {
            return;
        }
        collect(node.left, order);
        order.add(node);
        collect(node.right, order);
    }

    private static BstNode rebuild(BstNode node, BstNode first, BstNode second) {
        if (node == null) {
            return null;
        }
        int value = node == first ? second.value : node == second ? first.value : node.value;
        BstNode fresh = new BstNode(value);
        fresh.left = rebuild(node.left, first, second);
        fresh.right = rebuild(node.right, first, second);
        return fresh;
    }
}
```

## What it costs

The walk in order reads every node once and holds one reference per node, and the rebuild reads every node once more. The time is linear in the size and the space is the height of the walk plus the list of nodes.

## On the official examples

- `[1, 3, null, null, 2]` becomes `[3, 1, null, null, 2]`, because the walk is three, two, one and the pair to exchange is the three and the one.
- `[3, 1, 4, null, null, 2]` becomes `[2, 1, 4, null, null, 3]`, because the two is in the right subtree of the three and smaller than it.

## What to watch

- Taking the first pair of neighbours that descends, which is wrong when the two values are far apart and the order breaks twice.
- Swapping the nodes rather than the values, which changes the structure the problem asks to keep.
- Assuming the two exchanged values are always a parent and its child, which is true of the first official example and false of the second.

![Diagram: the two breaks](../diagrams/val-solution-99.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk the tree in order] --> B[Find where the order descends]
  B --> C[Keep the first larger value]
  C --> D[Keep the last smaller value]
  D --> E[Exchange the two values]
```

</details>

## Where to read next

[938](range-sum-of-bst-938.md) uses the bounds of a range instead of the order of the walk.
