[Trees](../README.md) | [Repository root](../../README.md)

# 919. Complete Binary Tree Inserter

## The statement

Design a structure that holds a complete binary tree, inserts a value at the first free place so the tree stays complete, and returns the root and the parent of each inserted node.

## Hints

1. The first free place is the first node whose left child is missing, or whose right child is missing.
2. Keep a queue of the nodes that still have a free child, and never keep one that has both.
3. Insert at the front of that queue, left before right, and push the new node behind it.

## The solution

```java
public final class Q919 {

    private final CountNode root;
    private final List<CountNode> open = new ArrayList<>();

    public Q919(CountNode root) {
        this.root = root;
        List<CountNode> all = new ArrayList<>();
        all.add(root);
        for (int at = 0; at < all.size(); at++) {
            CountNode node = all.get(at);
            if (node == null) {
                continue;
            }
            if (node.left == null || node.right == null) {
                open.add(node);
            }
            all.add(node.left);
            all.add(node.right);
        }
    }

    public int insert(int value) {
        CountNode node = new CountNode(value);
        while (!open.isEmpty() && open.get(0).left != null && open.get(0).right != null) {
            open.remove(0);
        }
        CountNode parent = open.get(0);
        if (parent.left == null) {
            parent.left = node;
        } else {
            parent.right = node;
        }
        open.add(node);
        return parent.value;
    }

    public CountNode get_root() {
        return root;
    }
}
```

## Why it is right

A complete tree fills its last level from the left, so the next free place is always the first node in level order that is missing a child. The queue holds exactly those nodes in that order: a node joins it when it has no children, and it is dropped once both children exist. Inserting at the front therefore fills the tree in level order, left before right, which is what keeps it complete.

## Cost

The constructor walks the tree once, so it is linear in the nodes. An insert takes one step at the front of the queue, so it is constant apart from the queue's own shift.

## Edges

- The first example inserts three and then four, answering parents one and two, with the root unchanged.
- A tree of one node takes three as its left child and four as its right.
- A full level moves the insertion to the next parent in the queue.

![Diagram: the first free place](../diagrams/count-solution-919.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Queue the nodes with a free child] --> B[Insert at the front]
  B --> C[Left before right]
  C --> D[Return the parent]
```

</details>
