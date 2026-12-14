[Trees](../README.md) | [Repository root](../../README.md)

# 337. House Robber III

## The statement

A thief has found a neighbourhood laid out as a binary tree, with one entrance at the root. Every house holds some money, and the thief may not rob two directly linked houses. Return the largest haul possible.

## Hints

1. A house may be robbed only if its parent was not, so a subtree's worth depends on something outside it.
2. Have each subtree report both cases: robbed, and not robbed.
3. A robbed root adds its children's not-robbed values; a skipped root takes the better entry of each child.

## The solution

```java
public final class Q337 {

    private Q337() {
    }

    public static int rob(DpNode root) {
        int[] answer = haul(root);
        return Math.max(answer[0], answer[1]);
    }

    private static int[] haul(DpNode node) {
        if (node == null) {
            return new int[] {0, 0};
        }
        int[] left = haul(node.left);
        int[] right = haul(node.right);
        int take = node.value + left[1] + right[1];
        int skip = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        return new int[] {take, skip};
    }
}
```

## Why it is right

Each subtree reports the best haul it can make in both cases. A node that robs itself forbids both children, so it must use their not-robbed entries, and a node that skips itself leaves each child free, so it takes the better entry of each. By induction from the leaves, the root's two entries cover every legal choice, and the larger is the answer.

## Cost

One visit per node, so the cost is linear, and the extra space is the height of the tree times two numbers.

## Edges

- `[3, 2, 3, null, 3, null, 1]` answers `7`.
- `[3, 4, 5, 1, 3, null, 1]` answers `9`.
- The empty tree answers `0`, and a single house answers its own value.
- `[3, 4]` answers `4`, because the child beats the parent.

![Diagram: two entries per subtree](../diagrams/tdp-solution-337.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Ask each subtree for taken and skipped] --> B[Taken is this value plus both skipped]
  B --> C[Skipped is the better of each child]
  C --> D[Return both and let the parent choose]
```

</details>
