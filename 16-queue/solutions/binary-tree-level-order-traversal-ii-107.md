[Queue](../README.md) | [Repository root](../../README.md)

# 107. Binary Tree Level Order Traversal II

## What the problem asks

A binary tree is given, and its values are wanted row by row from the leaves up, so the deepest row comes first and the root comes last. Inside a row the values stay in left-to-right order.

The official contract is at https://leetcode.com/problems/binary-tree-level-order-traversal-ii/ and its examples answer `15 7`, `9 20`, `3`, then `1`, and then no rows for an empty tree.

## Three hints, in order

- The rows themselves are wanted in the opposite order, not the values inside them, so the walk does not change.
- Walk the tree one row at a time with the queue's width read first, and keep each row as its own list.
- Answer the rows from the last one back to the first, which is one loop over the list of rows and no second walk.

## The solution

```java
    public static List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> levels = LevelWalk.levels(root);
        List<List<Integer>> flipped = new ArrayList<>(levels.size());
        for (int row = levels.size() - 1; row >= 0; row--) {
            flipped.add(levels.get(row));
        }
        return flipped;
    }
```

The walk is the row's own, unchanged, and the only work this problem adds is reading the rows back to front. Nothing inside a row is touched, so the left-to-right order the walk produced survives.

## What it costs

- One visit per node, so the walk is linear in the tree.
- One list per row plus one entry per value, which is the answer itself.
- One loop over the rows to flip them, which costs the depth rather than the size.

## What the tests check

- All three official examples, including the empty tree, which answers no rows.
- A single node, whose one row is the answer in either order.
- A leaning chain, where every row holds one value and the flip is visible at once.
- A tree of two rows, where the flip has to move a whole row rather than a single value.

![Diagram: walk the rows, then flip them](../diagrams/lo-solution-107.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk the rows"]
 A --> B["Flip the list"]
 B --> C["Answer from the leaves"]
```

</details>
