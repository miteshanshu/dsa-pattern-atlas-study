[Trees](../README.md) | [Repository root](../../README.md)

# 100. Same Tree

## The statement

Given two roots, decide whether the two trees are the same. Two trees are the same when they have the same shape and every matching position holds the same value.

## Hints

1. Compare the two references first, and answer true when both are empty and false when only one is.
2. Compare the two values, because a difference in value ends the check at once.
3. Recurse into the left pair and the right pair, both of which must match.

## The solution

```java
public final class Q100 {

    private Q100() {
    }

    public static boolean isSameTree(SimNode p, SimNode q) {
        if (p == null || q == null) {
            return p == q;
        }
        if (p.value != q.value) {
            return false;
        }
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}
```

## Why it is right

At every position the two trees either both have a node, or both are empty, or exactly one has a node. The first two cases are decided directly, and the third is a shape difference that no deeper comparison could repair. When both have a node, the values decide the rest, and the same argument applies to the two children. So the walk answers correctly at every position, and a true answer at every position is exactly what being the same tree means.

## Cost

One comparison per pair of positions visited, so the worst case is linear in the smaller tree, and the extra space is the height of the recursion.

## Edges

- The first example, two identical three-node trees, answers `true`.
- The second example, a two on the left against a two on the right, answers `false`, because the shapes differ.
- The third example, the same values in different places, answers `false`.
- Two empty trees answer `true`, and one empty tree against one node answers `false`.

![Diagram: the check at one node](../diagrams/sim-solution-100.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Compare both roots] --> B[Both empty passes]
  B --> C[One empty fails]
  C --> D[Then both children]
```

</details>
