[Trees](../README.md) | [Repository root](../../README.md)

# 863. All Nodes Distance K in Binary Tree

## The statement

Given the root of a binary tree, the value of a target node and an integer k, return the values of all nodes exactly k steps from the target. The answer may be in any order.

## Hints

1. From the target you can move down to either child and up to the parent, so the walk needs a way up.
2. Record every node's parent first, then walk out from the target one step at a time.
3. Stop when the distance reaches k, and return what the walk holds at that moment.

## The solution

```java
package atlas.attop;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** LeetCode 863, All Nodes Distance K in Binary Tree: a walk out from the target in every direction. */
public final class Q863 {

    private Q863() {
    }

    public static List<Integer> distanceK(TopNode root, int target, int k) {
        List<Integer> found = new ArrayList<>();
        if (root == null) {
            return found;
        }
        Map<Integer, Integer> parent = new HashMap<>();
        TopNode start = link(root, -1, parent, target);
        if (start == null) {
            return found;
        }
        Set<Integer> seen = new HashSet<>();
        Deque<TopNode> queue = new ArrayDeque<>();
        Deque<Integer> steps = new ArrayDeque<>();
        queue.add(start);
        steps.add(0);
        seen.add(start.value);
        while (!queue.isEmpty()) {
            TopNode node = queue.poll();
            int step = steps.poll();
            if (step == k) {
                found.add(node.value);
                continue;
            }
            for (TopNode next : new TopNode[] {node.left, node.right}) {
                if (next != null && seen.add(next.value)) {
                    queue.add(next);
                    steps.add(step + 1);
                }
            }
            Integer above = parent.get(node.value);
            if (above != null && above != -1 && seen.add(above)) {
                queue.add(find(root, above));
                steps.add(step + 1);
            }
        }
        return found;
    }

    private static TopNode link(TopNode node, int above, Map<Integer, Integer> parent, int target) {
        if (node == null) {
            return null;
        }
        parent.put(node.value, above);
        TopNode found = node.value == target ? node : null;
        TopNode left = link(node.left, node.value, parent, target);
        TopNode right = link(node.right, node.value, parent, target);
        if (found != null) {
            return found;
        }
        return left != null ? left : right;
    }

    private static TopNode find(TopNode node, int value) {
        if (node == null) {
            return null;
        }
        if (node.value == value) {
            return node;
        }
        TopNode left = find(node.left, value);
        return left != null ? left : find(node.right, value);
    }
}
```

## Why it is right

The parent map turns the tree into an undirected graph without building it: from any node the walk can step to either child or to the parent. A breadth-first walk over that graph reaches every node at its true distance, so the nodes held when the distance reaches k are exactly the ones k steps away.

## Cost

Recording parents costs one visit per node, and the walk visits each node at most once, so the cost is linear in the nodes with a map of the same size.

## Edges

- `[3, 5, 1, 6, 2, 0, 8, null, null, 7, 4]` with target `5` and `k` `2` answers `[7, 4, 1]` in any order.
- `[1]` with target `1` and `k` `3` answers an empty list.
- A target with `k` zero answers the target alone, and `k` one answers its children and its parent.

![Diagram: the walk out](../diagrams/top-solution-863.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Record every parent] --> B[Walk out from the target]
  B --> C[Stop at distance k]
  C --> D[So every direction is covered]
```

</details>
