[Patterns](../README.md) | [Repository root](../README.md)

# Tree DP With Postorder Traversal

## Central idea and why it works

Some tree questions cannot be answered by one number travelling up. Whether a node may be taken depends on its parent, or a subtree's cost depends on a choice made above it, so the subtree has to report more than one outcome. Tree DP is the answer: every node returns a small table for its subtree, and the parent combines the tables instead of asking the subtree anything again.

The size of the table is the number of states the parent needs to distinguish, and nothing more. Two states are common, such as taken and skipped, or balanced and not. Sometimes one signed number is enough, as when a subtree reports its surplus or shortfall and the parent only needs the size of the flow.

The rules:

- Visit both subtrees before building the table at the node.
- Return every state the parent will need, and only those.
- Combine the children's entries according to the state being built, never a single "best".
- Read the answer off the root's table, usually the best entry rather than the first.

## Complexity and when to choose it

Every node is visited once, so the cost is linear in the nodes times the size of the table, and the extra space is the height of the tree times the table. Choose it when the answer at a node depends on a choice made at its parent, or when a subtree's contribution has more than one form. Prefer a single returned number when one state carries everything, as the diameter does.

## Template implementation

The row's engine: two states per subtree, combined at the parent.

```java
    private int[] haul(DpNode node) {
        if (node == null) {
            return new int[] {0, 0};
        }
        visits++;
        states++;
        int[] left = haul(node.left);
        int[] right = haul(node.right);
        int take = node.value + left[1] + right[1];
        int skip = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        return new int[] {take, skip};
    }
```

## Where it goes wrong

- Returning one number when the parent needs two, which loses the state the answer depends on.
- Combining the wrong entries, as when a taken node adds its children's best values instead of their skipped ones.
- Reading the first entry of the root's table as the answer.
- Letting the table or the counter leak between calls, so a second tree inherits the first one's numbers.
- Growing the table beyond the states the parent actually needs, which costs space and invites mistakes.

The two tables are taken apart on the [robber page](../18-trees/explanations/tdp-rob.md) and the [coin page](../18-trees/explanations/tdp-coins.md), and the [first lesson](../18-trees/notes/12-maximum-path-sum.md) walks one tree through both.

![Diagram: a table from every subtree](diagrams/tree-dp-postorder.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A tree DP returns a small table from every subtree] --> B[The parent combines the tables instead of asking again]
  B --> C[The table holds the states the parent needs]
  C --> D[So each node is solved once]
  D --> E[The answer is read from the root's table]
```

</details>
