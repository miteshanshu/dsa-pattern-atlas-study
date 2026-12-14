[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one minimum depth

## The tree

```
        1
       / \
      2   3
     / \
    4   5
```

## The queue, level by level

The queue starts with one. The first pass reads one node, which has two children, so it pushes two and three and counts one level. The second pass reads two, which has children, then three, which has none, and three is a leaf, so the answer is two.

Three visits, two levels and a largest queue of two, and the rest of the tree was never read.

## The recursion, node by node

Four and five are leaves, so each answers one, and two answers two because both of its children exist. Three is a leaf and answers one. One has two children, so it takes the smaller of two and one and answers two.

Five visits were made, because the recursion finished both sides before it compared them.

## The one-child tree

Take away three, so the root has a left subtree and no right child. The queue now reads one, then two, then four, and answers three. The recursion answers three as well, because its one-child case follows the only path instead of taking the missing side as zero.

## What the ledger proves

Both forms agree on both trees, and the counters say what each cost: three visits against five on the first tree. The lesson's demo prints the same numbers, which is why the row's tests can assert them exactly.

![Diagram: two levels to a leaf](../diagrams/mind-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The first level holds the root] --> B[The second level holds a leaf]
  B --> C[So the minimum depth is two]
  C --> D[The longest path is still three]
```

</details>
