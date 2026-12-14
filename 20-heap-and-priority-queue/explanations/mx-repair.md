[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The repair that moves the largest

## The three values at a node

The repair is the min heap's repair with one word changed: the largest of the node and its two children takes the node's place, and the walk continues from the child that value came from.

| Step | What is compared | What happens |
| --- | --- | --- |
| One | the node and its left child | the larger of the two is kept |
| Two | that larger value and the right child | the largest of the three is kept |
| Three | the node's value and the largest child | a swap, or the walk stops |

## The counts

| Shape | Comparisons | Swaps |
| --- | --- | --- |
| A repair on a max heap | 2 | 0 |
| One break at the root | 4 | 1 |
| A value that walks two levels | 4 | 2 |
| A leaf | 0 | 0 |

The counts match the min heap's on shapes of the same height, because the repair compares the same pairs and swaps the same number of times. What changes is which value is chosen at each step.

## What the repair does not do

It does not fix breaks that are not on its path, and the lesson array shows it in the other direction.

| Array | After one repair from the root | Holds |
| --- | --- | --- |
| 50, 30, 70, 20, 40, 60, 80 | 70, 30, 80, 20, 40, 60, 50 | no |
| 50, 70, 30, 20, 10 | 70, 50, 30, 20, 10 | yes |

The second array had one break and the repair is the whole answer; the first had several, and the repair walked one path.

![Diagram: the repair that moves the largest](../diagrams/mx-repair.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Look at the node and its two children] --> B[The largest of the three takes the place]
  B --> C[The walk continues from that child]
  C --> D[It stops at a leaf or when the node is already largest]
  D --> E[One path down is repaired]
```

</details>

## Where to read next

- [The rule turned round](mx-mirror.md)
- [Two directions, one structure](../comparisons/mx-forms.md)
- [The ledger of this row](../worked-examples/mx-ledger.md)
