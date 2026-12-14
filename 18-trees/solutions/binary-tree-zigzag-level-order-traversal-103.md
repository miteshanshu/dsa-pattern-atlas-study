[Trees](../README.md) | [Repository root](../../README.md)

# 103. Binary Tree Zigzag Level Order Traversal

## The statement

Given the root of a binary tree, return its zigzag level order traversal: the values of each level in a list, from left to right for the first level, right to left for the next, alternating after that.

## Hints

1. The walk is the level order walk; the queue and its size do not change.
2. The level number decides the direction, and the level number is how many levels have already been added.
3. Reverse the level after it has been read and before it is added.

## The solution

```java
public final class Q103 {

    private Q103() {
    }

    public static List<List<Integer>> zigzagLevelOrder(ZigNode root) {
        List<List<Integer>> found = new ArrayList<>();
        Deque<ZigNode> queue = new ArrayDeque<>();
        if (root != null) {
            queue.add(root);
        }
        while (!queue.isEmpty()) {
            int width = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int at = 0; at < width; at++) {
                ZigNode node = queue.remove();
                level.add(node.value);
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            if (found.size() % 2 == 1) {
                Collections.reverse(level);
            }
            found.add(level);
        }
        return found;
    }
}
```

## Why it is right

Each pass reads exactly one level in left to right order, because the queue holds the children of the level before and children are pushed left before right. The answer's size at the start of the pass is the level number, so reversing when it is odd turns exactly the levels the statement asks for.

## Cost

One visit per node, so the cost is linear, and the queue holds at most one level. The reversal touches only the odd levels, which adds no more than the total number of nodes.

## Edges

- `[3, 9, 20, null, null, 15, 7]` answers `[[3], [20, 9], [15, 7]]`.
- `[1]` answers `[[1]]`, and the empty tree answers an empty list.
- `[1, 2, 3]` answers `[[1], [3, 2]]`, so the second level is the one that turns.
- A right-only chain answers one single value per level, in the same order as a plain level order.

![Diagram: size, read, reverse](../diagrams/zz-solution-103.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Take the queue's size] --> B[Read that many nodes into a list]
  B --> C[Push their children]
  C --> D[Reverse the list on odd levels]
  D --> E[Add the list and repeat]
```

</details>
