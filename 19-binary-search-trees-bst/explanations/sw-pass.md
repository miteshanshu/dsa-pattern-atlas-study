[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The pass that remembers one value

## What the pass is

The walk in order visits the values from smallest to largest, so at every step the only value that matters is the one just visited. The pass therefore keeps one remembered previous node, compares the new value against it, and writes down the places where the new value is smaller.

| Step | Remembered | What the step records |
| --- | --- | --- |
| The first value | the value itself | nothing, there is no pair yet |
| An increasing pair | the new value | nothing |
| A descending pair | the new value | a descent, and the two values it names |

## The lesson tree, pair by pair

The broken tree reads 60, 30, 40, 50, 20, 70 and 80, which is six adjacent pairs.

| Pair | Increasing | Descents so far |
| --- | --- | --- |
| 60, 30 | no | one |
| 30, 40 | yes | one |
| 40, 50 | yes | one |
| 50, 20 | no | two |
| 20, 70 | yes | two |
| 70, 80 | yes | two |

The first descent names 60 and 30, and the second names 50 and 20. The two values that were actually exchanged are 60 and 20, which is the larger value of the first descent and the smaller value of the last. The middle values 30 and 50 are innocent: they only appear next to a misplaced value.

## Why one remembered value is enough

The order is a single sequence, so every pair in it is a pair of neighbours. Nothing else has to be remembered, and nothing has to be carried down the recursion: the bound that a range reading would carry is exactly the value the walk visited last, once the walk is in order.

## The mistakes the invariant catches

- Comparing against the parent instead of the previous value, which accepts a tree whose violation sits higher up.
- Resetting the remembered value between the two subtrees, which drops the pair that straddles the root.
- Keeping the pair from the first descent only, which repairs neighbours in the order and misses a pair that is far apart.

![Diagram: the pass that remembers one value](../diagrams/sw-pass.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Remember the previous node] --> B[Compare the new value with it]
  B --> C[Smaller than the previous means a descent]
  C --> D[Write the pair the descent names]
  D --> E[Remember the new value and go on]
```

</details>

## Where to read next

- [Why both ends are kept](sw-ends.md)
- [The walk, the array and the bounds](../comparisons/sw-readings.md)
- [The row that teaches the pass](../notes/15-recover-swapped-bst.md)
