[Stack](../README.md) | [Repository root](../../README.md)

# Worked Example: Nine Nodes, Three Orders

## The tree

The lesson tree is written in level order as `1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9`.

- `1` has children `2` and `3`.
- `2` has children `4` and `5`.
- `5` has children `6` and `7`.
- `3` has no left child and a right child `8`, whose left child is `9`.
- `4`, `6`, `7` and `9` are leaves.

## Preorder

- Push `1`, pop it, record `1`, push `3` then `2`. Stack: `2 3`.
- Pop `2`, record it, push `5` then `4`. Stack: `4 5 3`.
- Pop `4`, record it. Stack: `5 3`.
- Pop `5`, record it, push `7` then `6`. Stack: `6 7 3`.
- Pop `6`, then `7`, then `3`. On `3`, push `8`, then pop it, push `9`, pop it.
- The answer is `1, 2, 4, 5, 6, 7, 3, 8, 9`, with nine pushes, nine pops and a stack that never held more than three nodes.

## Inorder

- Push `1`, then `2`, then `4`. Stack: `4 2 1`.
- Pop `4`, record it, its right side is empty, so pop `2` and record it.
- Push `6` and `5` from `5`'s side: push `5`, then `6`. Pop `6`, record it, pop `5`, record it, then push `7` and pop it.
- Back at `1`: record it, then walk the right side, which pushes `3`, then `8`, then `9`.
- The answer is `4, 2, 6, 5, 7, 1, 3, 9, 8`.

## Postorder

- Each popped node is written to the front, and children are pushed left first and then right.
- The stack order is `1`, then `2`, then `4` and `5`, then `6` and `7`, then `3`, then `8`, then `9`, and each value lands at the front as it is popped.
- The answer is `4, 6, 7, 5, 2, 9, 8, 3, 1`, which is the postorder the official example for 145 gives for the same tree.

## What the ledger shows

- The three orders are permutations of the same nine values, and the postorder matches the official answer exactly.
- The deepest path is `1`, `2`, `5`, `6`, so the depth is four, while the stack never held more than three nodes.
- The counts are nine visits, nine pushes and nine pops for every one of the three walks.
- The n-ary lesson tree `1, null, 3, 2, 4, null, 5, 6` gives `1, 3, 5, 6, 2, 4` with six pushes and six pops, which is the official answer for 589.


![Diagram: the ledger for the nine node tree](../diagrams/idf-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Tree of nine nodes"]
 A --> B["Preorder gives 1 first"]
 B --> C["Postorder gives 4 first"]
 C --> D["The stack never holds more than 3"]
```

</details>
