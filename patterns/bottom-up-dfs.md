[Patterns](../README.md) | [Repository root](../README.md)

# Bottom-Up DFS

## Central idea and why it works

A bottom-up walk visits both subtrees first and then decides something at the node using what they returned. The decision is a fact about the subtree, not a question asked again: a height, a range of values, or a marker that says this subtree has already failed.

That is what makes it a single pass. A top-down check that asks for a height at every node measures the same subtree once per ancestor, which is quadratic on a lopsided tree, and lopsided trees are exactly the case balance questions care about.

The rules:

- Visit both subtrees before deciding anything at the node.
- Return one fact that describes the whole subtree.
- Reserve a value that a real answer can never take, such as minus one for a height, to mean failure.
- Once a subtree fails, pass the failure straight up without looking further.

## Complexity and when to choose it

Every node is visited once, so the cost is linear, and the extra space is the height of the tree. Choose it for balance, for search-order checks, for the lowest common ancestor, and for anything else phrased as a property that holds at every node. Prefer a top-down walk when the question is about a path from the root, such as a target sum.

## Template implementation

The row's engine: a height returned, a sentinel for failure.

```java
    private int height(BalNode node) {
        if (node == null) {
            return 0;
        }
        visits++;
        int left = height(node.left);
        int right = height(node.right);
        if (left < 0 || right < 0 || Math.abs(left - right) > 1) {
            sentinelHits++;
            return -1;
        }
        return 1 + Math.max(left, right);
    }
```

## Where it goes wrong

- Treating the sentinel as a real answer, so the node above compares it with a height.
- Checking only the root, when any node inside may break the property.
- Asking for a subtree's height again at every node instead of returning it.
- Using one number where the fact needs two, as a range does.
- Allowing equal values in a search tree, whose definition is strict.

The two checks are taken apart on the [height page](../18-trees/explanations/bal-height.md) and the [bounds page](../18-trees/explanations/bal-bounds.md), and the [first lesson](../18-trees/notes/11-check-balanced-tree.md) walks one tree through both.

![Diagram: one fact up per subtree](diagrams/bottom-up-dfs.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A bottom-up walk returns a fact from every subtree] --> B[The node above uses those facts without asking again]
  B --> C[A height, a range, or a sentinel for failure]
  C --> D[So the whole tree is checked in one pass]
  D --> E[Top-down would recheck the same subtree many times]
```

</details>
