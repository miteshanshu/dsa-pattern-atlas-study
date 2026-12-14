[Patterns](../README.md) | [Repository root](../README.md)

# Mirror Recursion

## Central idea and why it works

A mirror check compares two subtrees at once, and the pairing is the whole idea: the left child of one is compared with the right child of the other, and the right child of one with the left child of the other. Two subtrees mirror each other when their values match and both of those crossed pairs mirror each other.

The rules:

- Compare two nodes at a time, never one.
- Return true when both are empty, and false when only one is.
- Compare the values before recursing, so a mismatch stops the walk at once.
- Cross the children on the way down: left with right, and right with left.

## Complexity and when to choose it

The walk stops at the first mismatch, so a tree that fails near the root costs almost nothing, and a true mirror costs one comparison per pair of positions, which is linear in the nodes. The extra space is the height of the tree for the recursion. Choose it when the question relates one part of a tree to another part of the same tree, or one tree to another, and when a mismatch can be detected locally.

## Template implementation

The row's engine: the crossed comparison, one pair at a time.

```java
    private boolean mirror(SymNode a, SymNode b) {
        pairs++;
        if (a == null || b == null) {
            return a == b;
        }
        if (a.value != b.value) {
            return false;
        }
        return mirror(a.left, b.right) && mirror(a.right, b.left);
    }
```

## Where it goes wrong

- Comparing left with left, which is a same-tree check rather than a mirror check.
- Returning true as soon as one side is empty, instead of requiring both.
- Recursing before comparing the values, which does more work than it needs to.
- Forgetting that the two children of the root are the first pair, not the root itself.

The crossing is taken apart on the [mirror page](../18-trees/explanations/sym-mirror.md), the cost on the [cost page](../18-trees/explanations/sym-cost.md), and the [lesson](../18-trees/notes/21-symmetric-tree.md) walks two trees through the check.

![Diagram: the crossed comparison](diagrams/mirror-recursion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Compare two subtrees] --> B[Cross the children]
  B --> C[Stop on a mismatch]
  C --> D[A mirror passes every pair]
```

</details>
