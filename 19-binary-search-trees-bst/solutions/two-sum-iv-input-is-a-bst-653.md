[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 653. Two Sum IV - Input is a BST

## The statement

Given the root of a binary search tree and a target, return true if two values of the tree add up to the target, and false otherwise.

## Hints

1. The walk in order gives the values sorted, so the question becomes a pair question on a sorted list.
2. Two pointers answer that in one pass: add the smallest and the largest and let the sum decide which one moves.
3. A pair needs two different values, so the pointers must never meet on the same node.

## The solution

```java
public final class Q653 {

    private Q653() {
    }

    /**
     * Whether two values of the tree add up to the target, decided on the order the tree promises.
     *
     * <p>The walk in order gives the values sorted, and a sorted list answers the question with two
     * pointers: the smallest and the largest are added, and the sum decides which pointer moves,
     * because a sum that is too small can only grow by moving the low pointer up.</p>
     */
    public static boolean findTarget(BstNode root, int k) {
        List<Integer> order = new ArrayList<>();
        collect(root, order);
        int low = 0;
        int high = order.size() - 1;
        while (low < high) {
            int sum = order.get(low) + order.get(high);
            if (sum == k) {
                return true;
            }
            if (sum < k) {
                low++;
            } else {
                high--;
            }
        }
        return false;
    }

    private static void collect(BstNode node, List<Integer> order) {
        if (node == null) {
            return;
        }
        collect(node.left, order);
        order.add(node.value);
        collect(node.right, order);
    }
}
```

## What it costs

One walk reads every node, and the two pointers move at most once per value, so the time is linear in the size and the space is one list of the values plus the height of the walk.

## On the official examples

- The tree `[5, 3, 6, 2, 4, null, 7]` with the target 9 gives true, because two and seven are in the tree.
- The same tree with the target 28 gives false, because the two largest values are six and seven and they add to thirteen.

## What to watch

- Searching the tree for each value, which costs a descent per value instead of one walk.
- Moving the wrong pointer, which skips the only pair that adds up.
- Allowing the same node twice, which would answer true for a target of twice one value.

![Diagram: two pointers on the order](../diagrams/kth-solution-653.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk the tree in order] --> B[The values arrive sorted]
  B --> C[Add the two ends]
  C --> D[Move the pointer the sum asks for]
  D --> E[Two different values that add up]
```

</details>

## Where to read next

[897](increasing-order-search-tree-897.md) writes the same order back as a chain of links.
