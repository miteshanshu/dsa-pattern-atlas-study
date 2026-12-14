[Trees](../README.md) | [Repository root](../../README.md)

# 617. Merge Two Binary Trees

## The statement

You are given two binary trees. Imagine putting one over the other. Where two nodes overlap, their values add into a new node; where only one tree has a node, that node and everything below it stay as they are. Return the merged tree.

## Hints

1. The walk descends both trees at the same time, one node from each.
2. If either tree is missing at a position, the answer there is the other tree unchanged, so the whole subtree comes along for free.
3. Where both exist, the value is the sum and the two children are merged the same way.

## The solution

```java
public final class Q617 {

    private Q617() {
    }

    /** A tree of the sums where both trees have a node, and of the single node where one is missing. */
    public static BinNode mergeTrees(BinNode first, BinNode second) {
        if (first == null) {
            return second;
        }
        if (second == null) {
            return first;
        }
        BinNode merged = new BinNode(first.value + second.value);
        merged.left = mergeTrees(first.left, second.left);
        merged.right = mergeTrees(first.right, second.right);
        return merged;
    }
}
```

## Why it is right

The two null checks are the whole of the merge rule: a position where one tree has nothing is filled by the other tree, subtree included. Where both trees have a node, a new node holds the sum and its children are merged by the same rule, so every overlapping position ends up with the sum of its two values and every single position keeps its value.

## Cost

One visit per overlapping node, and nothing at all for the subtrees that exist on one side only, because they are returned by reference. The extra space is the depth of the overlap, so the cost is linear in the smaller of the two trees.

## Edges

- `[1, 3, 2, 5]` over `[2, 1, 3, null, 4, null, 7]` answers `[3, 4, 5, 5, 4, 7]`.
- `[1]` over `[1, 2]` answers `[2, 2]`, because the second tree's child comes along unchanged.
- A tree over an empty tree answers the first tree itself, and two empty trees answer nothing.
- Two nodes holding zero answer a single zero, not a gap.

![Diagram: merge, add, or keep](../diagrams/rp-solution-617.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[If one tree is missing, return the other] --> B[Add the two values]
  B --> C[Merge the two left children]
  C --> D[Merge the two right children]
  D --> E[Return the merged node]
```

</details>
