[Trees](../README.md) | [Repository root](../../README.md)

# 572. Subtree of Another Tree

## The statement

Given a large tree and a small tree, decide whether some node of the large tree, together with all of its descendants, has the same shape and values as the small tree.

## Hints

1. The question at one node is exactly the same-tree check of problem 100.
2. The large tree has to be searched, because the matching node could be anywhere.
3. Try the check at the current node first, then search the left side and the right side.

## The solution

```java
public final class Q572 {

    private Q572() {
    }

    public static boolean isSubtree(SimNode root, SimNode subRoot) {
        if (root == null) {
            return false;
        }
        if (Q100.isSameTree(root, subRoot)) {
            return true;
        }
        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }
}
```

## Why it is right

Every node of the large tree is tried as the top of a candidate subtree, and at each one the same-tree check decides the whole subtree below it. Those candidates cover every possible subtree, because a subtree is defined by its top node. So the answer is true exactly when one candidate matches, and false when none does. The empty large tree has no candidate, so it answers false.

## Cost

The same-tree check costs the size of the small tree in the worst case and it is run once per node of the large tree, so the worst case is the product of the two sizes. Most starts fail at the first comparison, so the usual cost is far lower. The space is the height of the large tree.

## Edges

- The first example answers `true`, because the four with its two children matches.
- The second example answers `false`, because the candidate four has an extra leaf below it, so the shapes differ.
- A large tree and a small tree of the same single value answer `true`.
- A small tree of one value that does not appear answers `false`.

![Diagram: the search around the check](../diagrams/sim-solution-572.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Try the roots first] --> B[Then the left side]
  B --> C[Then the right side]
  C --> D[A whole match anywhere]
```

</details>
