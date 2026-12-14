[Trees](../README.md) | [Repository root](../../README.md)

# 637. Average of Levels in Binary Tree

## The statement

Given the root of a binary tree, return the average value of the nodes on each level, in an array where each entry is the average of one level, top to bottom.

## Hints

1. The walk is the level order walk; only the arithmetic is new.
2. A level's average is its sum divided by its width, and the width is the queue's size at the start of the level.
3. Both the sum and the division must be of real numbers, or the answer loses its fractions.

## The solution

```java
public final class Q637 {

    private Q637() {
    }

    public static List<Double> averageOfLevels(LevelNode root) {
        List<Double> averages = new ArrayList<>();
        Deque<LevelNode> queue = new ArrayDeque<>();
        if (root != null) {
            queue.add(root);
        }
        while (!queue.isEmpty()) {
            int width = queue.size();
            long sum = 0;
            for (int at = 0; at < width; at++) {
                LevelNode node = queue.remove();
                sum += node.value;
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            averages.add((double) sum / width);
        }
        return averages;
    }
}
```

## Why it is right

Each pass reads exactly one level, so the sum is that level's total and the width is its count. Dividing the two gives the level's average, and the loop ends when the queue empties, which is when the last level has been read.

## Cost

One visit per node, so the cost is linear, and the queue holds at most one level. The sum needs a long or a double because a level of large values can pass the range of an int.

## Edges

- `[3, 9, 20, null, null, 15, 7]` answers `3.0, 14.5, 11.0`.
- `[3, 9, 20, 15, 7]` gives the same three averages, because the levels are the same.
- A single node answers its own value, and the empty tree answers an empty list.
- A level of one node answers that node's value, whatever it is.

![Diagram: sum, then divide](../diagrams/lo-solution-637.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Take the queue's size] --> B[Sum that many nodes]
  B --> C[Push their children]
  C --> D[Divide the sum by the width]
```

</details>
