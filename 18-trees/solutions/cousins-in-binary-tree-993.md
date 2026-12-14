[Trees](../README.md) | [Repository root](../../README.md)

# 993. Cousins in Binary Tree

## The statement

Given the root of a binary tree with unique values and two values in it, answer whether the two nodes are cousins: the same depth under different parents.

## Hints

1. Walk one level at a time, so every node taken in one round sits at the same depth.
2. Carry the parent's value beside each node, because a sibling has the same depth and must still be rejected.
3. Stop as soon as both values have been seen, and answer true only when the depths match and the parents differ.

## The solution

```java
public final class Q993 {

    private Q993() {
    }

    public static boolean isCousins(BtmNode root, int x, int y) {
        if (root == null) {
            return false;
        }
        Deque<BtmNode> nodes = new ArrayDeque<>();
        Deque<Integer> parents = new ArrayDeque<>();
        nodes.add(root);
        parents.add(-1);
        int depth = 0;
        int xDepth = -1;
        int yDepth = -1;
        int xParent = -2;
        int yParent = -2;
        while (!nodes.isEmpty()) {
            int size = nodes.size();
            for (int i = 0; i < size; i++) {
                BtmNode node = nodes.poll();
                int parent = parents.poll();
                if (node.value == x) {
                    xDepth = depth;
                    xParent = parent;
                }
                if (node.value == y) {
                    yDepth = depth;
                    yParent = parent;
                }
                if (node.left != null) {
                    nodes.add(node.left);
                    parents.add(node.value);
                }
                if (node.right != null) {
                    nodes.add(node.right);
                    parents.add(node.value);
                }
            }
            if (xDepth >= 0 && yDepth >= 0) {
                break;
            }
            depth++;
        }
        return xDepth >= 0 && xDepth == yDepth && xParent != yParent;
    }
}
```

## Why it is right

The outer loop takes a whole level at a time, so every node handled in one round is at the same depth and the depth counter is that level's depth. Each node records its own parent when it is taken, so a sibling can be recognised by an equal parent. The search stops as soon as both values are known, and the answer compares the two depths and then the two parents, which is the definition of cousins.

## Cost

One visit per node until both values are found, so the cost is linear in the nodes, and the extra space is the widest level for the two queues.

## Edges

- `[1, 2, 3, 4]` with four and three answers `false`, because four is deeper than three.
- `[1, 2, 3, null, 4, null, 5]` with five and four answers `true`, because both sit at depth two under different parents.
- `[1, 2, 3, null, 4]` with two and three answers `false`, because they are siblings at depth one.

![Diagram: depth and parent on one walk](../diagrams/btm-solution-993.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk one level at a time] --> B[Keep depth and parent]
  B --> C[Compare depth, then parent]
  C --> D[Same depth, other parent]
```

</details>
