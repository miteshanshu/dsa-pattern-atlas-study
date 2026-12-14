[Trees](../README.md) | [Repository root](../../README.md)

# 662. Maximum Width of Binary Tree

## The statement

Given the root of a binary tree, return the maximum width of the tree, where a level's width is the distance between its leftmost and rightmost nodes counting the gaps between them.

## Hints

1. Number each node the way a complete tree would number it: the root zero, a left child twice its parent's number, a right child twice its parent's number plus one.
2. A level's width is its last number minus its first plus one, gaps included.
3. Rebase each level at zero before numbering its children, or the numbers double every level and overflow.

## The solution

```java
public final class Q662 {

    private Q662() {
    }

    public static int widthOfBinaryTree(VrtNode root) {
        if (root == null) {
            return 0;
        }
        int best = 0;
        List<VrtNode> level = new ArrayList<>();
        List<Long> places = new ArrayList<>();
        level.add(root);
        places.add(0L);
        while (!level.isEmpty()) {
            best = Math.max(best, (int) (places.get(places.size() - 1) - places.get(0) + 1));
            List<VrtNode> next = new ArrayList<>();
            List<Long> nextPlaces = new ArrayList<>();
            for (int at = 0; at < level.size(); at++) {
                VrtNode node = level.get(at);
                long place = places.get(at) - places.get(0);
                if (node.left != null) {
                    next.add(node.left);
                    nextPlaces.add(2 * place);
                }
                if (node.right != null) {
                    next.add(node.right);
                    nextPlaces.add(2 * place + 1);
                }
            }
            level = next;
            places = nextPlaces;
        }
        return best;
    }
}
```

## Why it is right

The numbers are the positions the nodes would have in a complete tree of the same shape, so the difference between the last and the first on a level counts every slot between them, including the empty ones. The answer is the largest such difference.

Rebasing each level at zero subtracts the same number from every position on that level, which leaves the differences unchanged and keeps the numbers small.

## Cost

One visit per node, so the cost is linear in the nodes, and the extra space is the widest level for the two lists.

## Edges

- `[1, 3, 2, 5, 3, null, 9]` answers `4`.
- `[1, 3, 2, 5, null, null, 9, 6, null, null, null, null, null, 7]` answers `7`.
- `[1, 3, 2, 5]` answers `2`, and a single node answers `1`.

![Diagram: the widest level](../diagrams/vrt-solution-662.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Number each node by position] --> B[Rebase each level at zero]
  B --> C[Width is last minus first plus one]
  C --> D[Keep the widest level]
```

</details>
