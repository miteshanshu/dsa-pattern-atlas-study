[Patterns](../README.md) | [Repository root](../README.md)

# Simultaneous DFS

## Central idea and why it works

A simultaneous walk carries one reference per tree and moves them in the same direction, so the pair of positions is the state of the recursion. At every step the two references are compared, and the walk recurses only when both have a node and the values agree.

The rules:

- Compare two references at a time, never one.
- Return true when both are empty, and false when only one is.
- Compare the values before recursing, so a mismatch stops the walk at once.
- Move both references the same way: left with left, and right with right.

## Complexity and when to choose it

The walk stops at the first difference, so a mismatch near the root costs almost nothing, and a true answer costs one comparison per pair of positions, which is linear in the smaller tree. The extra space is the height of the tree for the recursion. Choose it when the question relates one tree to another tree, or one part of a tree to another part, and when a difference can be judged locally.

## Template implementation

The row's engine: the walk, one pair at a time.

```java
    private boolean step(SimNode one, SimNode other) {
        pairs++;
        if (one == null || other == null) {
            return one == other;
        }
        if (one.value != other.value) {
            return false;
        }
        return step(one.left, other.left) && step(one.right, other.right);
    }
```

## Where it goes wrong

- Comparing left with right, which answers a mirror question rather than a same-shape question.
- Returning true as soon as one side is empty, instead of requiring both.
- Comparing values only, which accepts the same values in different places.
- Forgetting that a search over a large tree restarts this walk at every node, and that the whole tree counts as a subtree of itself.

The pairing is taken apart on the [pairing page](../18-trees/explanations/sim-pairing.md), the cost on the [cost page](../18-trees/explanations/sim-cost.md), and the [lesson](../18-trees/notes/22-identical-trees.md) walks two trees through the check.

![Diagram: two trees stepped together](diagrams/simultaneous-dfs.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Step two trees together] --> B[Compare before recursing]
  B --> C[Stop at the first difference]
  C --> D[Restart the walk to search]
```

</details>
