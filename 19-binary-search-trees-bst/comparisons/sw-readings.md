[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The walk, the array and the bounds

## Three readings of the same tree

| Reading | What it keeps | Space |
| --- | --- | --- |
| The walk with one remembered value | the previous node | the height |
| The collected order | every node, by position | the whole tree |
| The bounds recursion | a range per call | the height |

All three answer the repair question, and all three agree on every tree this row checked. What separates them is where the pair is named: the walk names nodes, the array names positions, and the bounds reading names neither, which is why it answers the validation question but not the repair.

## What each reading is for

- The walk is the one to write in an interview: one pass, two references, no extra storage.
- The array is the one to reach for when the order is needed twice, and it makes the two ends visible as indexes.
- The bounds reading is the one that answers whether the tree is a search tree at all, which is a different question with the same pass underneath.

## The cost that separates them

The walk and the bounds reading cost the height in space and one comparison per adjacent pair in time. The array costs the whole tree in space for the same comparisons, and it cannot start until the walk has finished.

## Where the array reading is the wrong tool

The array reading hides the thing the row is about. With the values in an array, the misplaced pair is a pair of indexes, and it is easy to repair the array instead of the tree. The tree is what has to come back correct, and this chapter's node holds a value that never changes, so a repair is a rebuild with the two values exchanged rather than an assignment into a slot.

![Diagram: the three readings](../diagrams/sw-readings.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The walk keeps the previous node] --> B[The array keeps every value]
  B --> C[The bounds keep a range per call]
  C --> D[All three agree on every tree]
  D --> E[Only the walk names the two nodes]
```

</details>

## Where to read next

- [The pass that remembers one value](../explanations/sw-pass.md)
- [The ledger of this row](../worked-examples/sw-ledger.md)
- [The row that teaches the pass](../notes/15-recover-swapped-bst.md)
