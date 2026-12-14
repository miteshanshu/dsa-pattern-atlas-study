[Trees](../README.md) | [Repository root](../../README.md)

# 102. Binary Tree Level Order Traversal

## The statement

Given the root of a binary tree, return its level order traversal as a list of lists, where each inner list holds the values of one level, from left to right and top to bottom.

## Hints

1. A queue holds the nodes of the level about to be read, so its size at the start of a level is that level's width.
2. Take exactly that many nodes out before pushing any more, or two levels will end up in one list.
3. An empty tree has no levels, so the loop must not run at all.

## The solution

```java
public final class Q102 {

    private Q102() {
    }

    public static List<List<Integer>> levelOrder(LevelNode root) {
        List<List<Integer>> found = new ArrayList<>();
        Deque<LevelNode> queue = new ArrayDeque<>();
        if (root != null) {
            queue.add(root);
        }
        while (!queue.isEmpty()) {
            int width = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int at = 0; at < width; at++) {
                LevelNode node = queue.remove();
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
        return found;
    }
}
```

## Why it is right

At the start of each pass the queue holds exactly the nodes of one level, because every node of the level before it pushed its children and nothing else. Reading the size then fixes the width, and taking that many nodes reads the whole level and nothing more, so each pass produces one level and leaves the next one queued.

## Cost

One visit per node, so the cost is linear, and the queue holds at most one level, so the extra space is the widest level rather than the height.

## Edges

- `[3, 9, 20, null, null, 15, 7]` answers `[[3], [9, 20], [15, 7]]`.
- `[1]` answers `[[1]]`, and the empty tree answers an empty list.
- A chain answers one list per node, each holding a single value.
- A tree whose only child is on the right still reads the child on the next level.

![Diagram: size, take, push](../diagrams/lo-solution-102.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Take the queue's size] --> B[Read that many nodes into a list]
  B --> C[Push their children]
  C --> D[Add the list and repeat]
```

</details>
