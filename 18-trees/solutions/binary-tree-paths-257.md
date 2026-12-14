[Trees](../README.md) | [Repository root](../../README.md)

# 257. Binary Tree Paths

## The statement

Given the root of a binary tree, return all root-to-leaf paths in any order, each written as the values from the root down to the leaf joined by arrows.

## Hints

1. The walk descends with the path so far, adding this node's value before it goes further.
2. A leaf is where a path ends, so a leaf is the only place a path is recorded.
3. The first value has no arrow before it, which is the one piece of formatting the walk has to get right.

## The solution

```java
public final class Q257 {

    private Q257() {
    }

    /** One string per leaf, holding the values from the root down to it. */
    public static List<String> binaryTreePaths(PreNode root) {
        List<String> paths = new ArrayList<>();
        build(root, "", paths);
        return paths;
    }

    private static void build(PreNode node, String sofar, List<String> paths) {
        if (node == null) {
            return;
        }
        String here = sofar.isEmpty() ? Integer.toString(node.value) : sofar + "->" + node.value;
        if (node.left == null && node.right == null) {
            paths.add(here);
            return;
        }
        build(node.left, here, paths);
        build(node.right, here, paths);
    }
}
```

## Why it is right

Every node is reached once with the path that leads to it, and the path is extended before the walk descends, so a leaf is recorded with the whole route from the root. The empty prefix is the signal that the node is the root, which is what keeps the first value free of an arrow.

## Cost

One visit per node and one string built per edge, so the cost is linear in the number of nodes times the length of a path. The recursion is as deep as the tree is tall, and the paths themselves take the space of the answer.

## Edges

- `[1, 2, 3, null, 5]` answers `1->2->5` and `1->3`.
- A single node answers its own value, with no arrow at all.
- The empty tree answers nothing, because there is no leaf to end a path.
- A root with two leaves answers two paths, one for each leaf.

![Diagram: carry the path down](../diagrams/po-solution-257.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Carry the path so far] --> B[Add this node's value]
  B --> C[A leaf ends a path]
  C --> D[Otherwise carry it to both children]
```

</details>
