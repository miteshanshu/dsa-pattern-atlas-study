[Patterns](../README.md) | [Repository root](../README.md)

# Subtree Aggregation

## Central idea and why it works

Many questions about a tree need one number from every subtree, not a table of states. The number comes up from the leaves, and the answer is read by combining each subtree's number with something known at the top, such as the total of the whole tree.

The rules:

- Read the aggregate once per node, from its children and its own value.
- Read the total first when the answer needs it, or keep every aggregate and combine at the end.
- Combine each subtree's aggregate with the rest of the tree, which is the total minus the aggregate.
- Reduce only the final answer, never the candidates being compared.

## Complexity and when to choose it

One visit per node for the aggregate and one more pass for the combinations, so the time is linear and the extra space is the height, or the number of nodes if every aggregate is kept. Choose it when the answer depends on a total rather than on a choice.

## Template implementation

The row's engine: one sum per subtree, combined with the rest.

```java
    private long gather(DpNode node, long whole) {
        if (node == null) {
            return 0;
        }
        long below = node.value + gather(node.left, whole) + gather(node.right, whole);
        long other = whole - below;
        splits++;
        if (below * other > best) {
            best = below * other;
        }
        return below;
    }
```

## Where it goes wrong

- Asking a subtree for its sum more than once, which turns a linear pass into a quadratic one.
- Comparing reduced numbers instead of the real ones.
- Forgetting that the root's own subtree is the whole tree, so it is not a split.
- Combining an aggregate with something that is not the rest of the tree.
- Keeping a table of states when one number would do.

The aggregate is taken apart on the [aggregate page](../18-trees/explanations/dp-aggregate.md), and the [lesson](../18-trees/notes/28-tree-dp.md) uses it to split one tree.

![Diagram: one number up](diagrams/subtree-aggregation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One number per subtree] --> B[Combined with the rest]
  B --> C[Best of every edge]
  C --> D[Reduce only the answer]
```

</details>
