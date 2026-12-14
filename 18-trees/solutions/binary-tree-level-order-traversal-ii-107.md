[Trees](../README.md) | [Repository root](../../README.md)

# 107. Binary Tree Level Order Traversal II

## The statement

Given the root of a binary tree, return its level order traversal from the bottom up: the values of each level in a list, left to right, starting with the deepest level and ending with the root.

## Hints

1. The walk is the level order walk, and each level is read left to right as usual.
2. Only the order of the levels changes, so nothing inside a level is touched.
3. Collect the levels from the top down and reverse the list of levels at the end.

## The solution

```java
public final class Q107 {

    private Q107() {
    }

    public static List<List<Integer>> levelOrderBottom(ZigNode root) {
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
            found.add(level);
        }
        Collections.reverse(found);
        return found;
    }
}
```

## Why it is right

The walk produces the levels from the root down, one level per pass and each in left to right order. Reversing the list of levels puts the deepest level first and leaves every level's own order alone, which is exactly what the statement asks for.

## Cost

One visit per node, so the cost is linear, and the queue holds at most one level. The final reversal touches the level lists, not the values, so it costs nothing beyond the number of levels.

## Edges

- `[3, 9, 20, null, null, 15, 7]` answers `[[15, 7], [9, 20], [3]]`.
- `[1]` answers `[[1]]`, and the empty tree answers an empty list.
- `[1, 2, 3, 4, 5, 6]` answers `[[4, 5, 6], [2, 3], [1]]`.
- A chain answers one list per node with the deepest first.

![Diagram: collect, then reverse](../diagrams/zz-solution-107.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Take the queue's size] --> B[Read that many nodes into a list]
  B --> C[Push their children]
  C --> D[Add the list and repeat]
  D --> E[Reverse the list of levels at the end]
```

</details>
