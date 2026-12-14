[Trees](../README.md) | [Repository root](../../README.md)

# 958. Check Completeness of a Binary Tree

## The statement

Given the root of a binary tree, decide whether it is complete: every level full except possibly the last, and the last filled from the left.

## Hints

1. Read the tree in level order, and put every child in the queue, including the missing ones.
2. Once a missing child has been met, no real node may follow.
3. So one flag is enough: a gap seen, and a node after it.

## The solution

```java
public final class Q958 {

    private Q958() {
    }

    public static boolean isCompleteTree(VrtNode root) {
        if (root == null) {
            return true;
        }
        Deque<VrtNode> queue = new LinkedList<>();
        queue.add(root);
        boolean sawGap = false;
        while (!queue.isEmpty()) {
            VrtNode node = queue.poll();
            if (node == null) {
                sawGap = true;
                continue;
            }
            if (sawGap) {
                return false;
            }
            queue.add(node.left);
            queue.add(node.right);
        }
        return true;
    }
}
```

## Why it is right

A complete tree is exactly a tree whose level order, read with the gaps written in, has no value after the first gap. Adding missing children to the queue is what makes the gaps visible in that order.

So the walk fails at the first real node that follows a gap, and otherwise the tree is complete.

## Cost

One queue entry per slot of the last level, so the cost is linear in the nodes, and the extra space is the widest level.

## Edges

- `[1, 2, 3, 4, 5, 6]` is complete.
- `[1, 2, 3, 4, 5, null, 7]` is not, because seven is not as far left as it could be.
- A single node is complete, and so is the empty tree.

![Diagram: the first gap](../diagrams/vrt-solution-958.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk the tree by level] --> B[Put every child in the queue]
  B --> C[After a gap no node may follow]
  C --> D[So one gap decides the answer]
```

</details>
