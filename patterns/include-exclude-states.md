[Patterns](../README.md) | [Repository root](../README.md)

# Include/Exclude States

## Central idea and why it works

When a parent's choice depends on what its children did, one number per subtree is not enough. The subtree reports which of a few situations it is in, and the parent picks its own situation from those. The name comes from the simplest case, where a node is either included or excluded, and the shape generalises to any small set of states.

The rules:

- Decide the states before writing the recursion, and keep the set as small as the parent actually needs.
- Read every child's state before deciding the node's own.
- Make the decision forced wherever it can be, so no search is needed.
- Handle the root separately, because it has no parent to fall back on.

## Complexity and when to choose it

One visit per node and a constant per state, so the time is linear and the extra space is the height. Choose it when the parent has a real choice or a real dependency on its children, and use a single aggregate when it does not.

## Template implementation

The row's engine: three states, decided after both children.

```java
    private int watch(DpNode node) {
        if (node == null) {
            return COVERED;
        }
        visits++;
        int left = watch(node.left);
        int right = watch(node.right);
        if (left == NEEDS || right == NEEDS) {
            cameras++;
            return CAMERA;
        }
        if (left == CAMERA || right == CAMERA) {
            return COVERED;
        }
        return NEEDS;
    }
```

## Where it goes wrong

- Returning one number when the parent needs to tell situations apart.
- Deciding the state before the children are read, which loses the dependency.
- Forgetting the root's own case, since nothing above it can help.
- Adding states the parent never reads, which costs work for nothing.
- Weighing a choice that is already forced by a child's state.

The three states are taken apart on the [state page](../18-trees/explanations/dp-states.md), and the [lesson](../18-trees/notes/28-tree-dp.md) runs them over one tree.

![Diagram: a few states](diagrams/include-exclude-states.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read the children] --> B[Each reports a state]
  B --> C[The parent picks its own]
  C --> D[The root handles itself]
```

</details>
