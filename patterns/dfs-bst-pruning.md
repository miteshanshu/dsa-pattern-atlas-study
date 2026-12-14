[Patterns](../README.md) | [Repository root](../README.md)

# DFS + BST Pruning

![Diagram: the rule that rules a subtree out](diagrams/dfs-bst-pruning.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A search tree says where each subtree stands] --> B[A range rules some subtrees out]
  B --> C[Skip the side the rule rules out]
  C --> D[Visit the side that can hold the range]
  D --> E[Pruning never changes the answer]
```

</details>

## Central idea and why it works

A search tree puts every value of a node's left subtree below the node and every value of its right subtree above it. That sentence is a promise about a whole subtree, not about a single node, and it is what lets a walk dismiss a subtree without looking inside it.

So a walk over a search tree compares a node with the thing it is looking for, and when the comparison has already decided that one side cannot hold the answer, only the other side is entered. The pruned side is not skipped because it is unlikely to matter: it is skipped because the rule proves it cannot.

The pattern is not one algorithm. It is the shape of every search that carries a bound into a tree and then uses the bound to stop: a range sum, the search for a value, the kth value by subtree counts, the floor and the ceiling, the shapes a range allows.

## Complexity and when to choose it

The walk visits each node it enters once, so the time is the number of nodes it enters and the space is the height of the recursion. Pruning removes subtrees from that count and never changes the answer, so the pruned walk visits no more nodes than a full traversal of the same tree and always adds the same values.

On a balanced tree a narrow range costs about the path to the range plus the values inside it, which is what makes the reading worth having. On a chain the rule has no side to skip, so the walk visits every node and the pruning saves no visits at all: the counts of prunes and visits say exactly which of the two shapes a run met.

Choose it when the tree is a search tree and the question is about a range, a value, a position or a count that the rule can compare against. It is the wrong tool on a binary tree that is not ordered, where nothing about a node says where its subtree's values stand, and there the full traversal is the honest reading.

## Template implementation

```java
    private void walk(BstNode node, int low, int high) {
        if (node == null) {
            return;
        }
        visits++;
        if (node.value < low) {
            prunes++;
            walk(node.right, low, high);
            return;
        }
        if (node.value > high) {
            prunes++;
            walk(node.left, low, high);
            return;
        }
        sum += node.value;
        walk(node.left, low, high);
        walk(node.right, low, high);
    }
```

## Pitfalls

- Pruning the side that can still hold the answer, which loses values instead of saving visits.
- Returning from a node inside the range, which skips the values on both sides that the range still needs.
- Reading a prune as a visit saved, when on a chain the walk prunes five subtrees and still visits every node.
- Applying the rule to a tree that is not a search tree, where the comparison proves nothing.
- Counting the prunes as nodes rather than as subtrees, which overstates what the walk avoided.

## Where to read next

- [Ordering Invariant](ordering-invariant.md) is the rule this pattern uses.
- [Recursive DFS](recursive-dfs.md) is the walk it prunes.
- [Postorder Tree DP](postorder-tree-dp.md) is the reading that reports up instead of carrying a bound down.
- [The row that writes this guide](../19-binary-search-trees-bst/notes/20-range-sum-of-bst.md)
