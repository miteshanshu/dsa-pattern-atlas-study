[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 1315. Sum of Nodes with Even-Valued Grandparent

## The statement

Given a binary tree, return the sum of the values of the nodes whose grandparent holds an even value.

## Hints

1. A node needs the value two levels above it, and nothing else about its ancestors.
2. Carry the parent and the grandparent down the recursion, and the question is answered at each node in constant time.
3. A node on the first two levels has no grandparent, so it never counts.

## The solution

```java
public final class Q1315 {

    private Q1315() {
    }

    /**
     * The sum of the values whose grandparent holds an even value.
     *
     * <p>An ancestor is only useful two levels below where it was met, so the walk carries the
     * last two values down the recursion: the parent and the grandparent. Nothing has to be stored
     * on the nodes, and every node is read once.</p>
     */
    public static int sumEvenGrandparent(BstNode root) {
        return walk(root, null, null);
    }

    private static int walk(BstNode node, Integer parent, Integer grandparent) {
        if (node == null) {
            return 0;
        }
        int inside = grandparent != null && grandparent % 2 == 0 ? node.value : 0;
        return inside + walk(node.left, node.value, parent) + walk(node.right, node.value, parent);
    }
}
```

## What it costs

Every node is visited once, so the time is linear in the size, and the space is the height of the recursion plus two carried values.

## On the official example

- The fifteen-node tree sums to eighteen, because the nodes with an even grandparent are the nine, the one and the four below the two, and the five below the three.

## What to watch

- Storing the ancestors on the nodes, which changes the tree for a question that only needs them on the way down.
- Using the parent instead of the grandparent, which counts one level too high.
- Counting the first two levels, which have no grandparent at all.

![Diagram: two values carried down](../diagrams/sc-solution-1315.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Carry the parent and the grandparent] --> B[At each node, look two levels up]
  B --> C[Add the value when that ancestor is even]
  C --> D[Pass this value down as the parent]
```

</details>

## Where to read next

[744](find-smallest-letter-greater-than-target-744.md) asks the same row's other half, the successor in a sorted array.
