[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# One repair down a path

## The three values at a node

A repair looks at the node and its two children, finds the smallest of the three, and swaps it into the node's place. Then it repeats from the child the value came from, because that is the only place the rule can have been broken by the swap.

| Step | What is compared | What happens |
| --- | --- | --- |
| One | the node and its left child | the smaller of the two is kept |
| Two | that smaller value and the right child | the smallest of the three is kept |
| Three | the node's value and the smallest child | a swap, or the walk stops |

## The counts on the lesson array

| Reading | Comparisons | Swaps |
| --- | --- | --- |
| A repair on a heap | 2 | 0 |
| One break at the root | 4 | 1 |
| A value that walks two levels | 4 | 2 |
| A leaf | 0 | 0 |

The comparisons are one per existing child on the path, so a node with two children costs two and a leaf costs none. The swaps are the number of levels the value fell.

## What a repair does not do

It does not fix breaks that are not on its path. The lesson array has breaks at index 1 and index 3, and a repair from the root touches only the path through index 1, so the array is still not a heap afterwards.

| Array | After one repair from the root | Holds |
| --- | --- | --- |
| 50, 30, 70, 20, 40, 60, 80 | 30, 20, 70, 50, 40, 60, 80 | no |
| 30, 10, 20, 40, 50 | 10, 30, 20, 40, 50 | yes |

The second array had exactly one break, and there the repair is the whole answer. Repairing every node from the bottom up is what the build row does, and it works because a repair on a heap changes nothing.

![Diagram: the repair down a path](../diagrams/hp-repair.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Look at the node and its two children] --> B[The smallest of the three takes the place]
  B --> C[The walk continues from that child]
  C --> D[It stops at a leaf or when the node is already smallest]
  D --> E[One path down is repaired]
```

</details>

## Where to read next

- [The rule the array keeps](hp-invariant.md)
- [The array rule or sorted order](../comparisons/hp-forms.md)
- [The ledger of this row](../worked-examples/hp-ledger.md)
