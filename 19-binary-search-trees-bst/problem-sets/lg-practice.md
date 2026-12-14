[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Practice route: the sum of larger values, and the kth largest of a stream

Both problems are free on the judge. The first uses the decreasing order as the order of its additions, and the second has no tree at all and maintains the order as the values arrive.

## 1038. Binary Search Tree to Greater Sum Tree

Every value becomes itself plus the sum of the values larger than it. Read from the largest down, keep a running total, and the total at each value is already what the value has to become.

- Difficulty: Medium.
- What it teaches: the mirror walk is not only a way to read a position, it is the order in which the additions happen.
- What to watch: the transformed tree is no longer a search tree, so its walk in order is decreasing.

## 703. Kth Largest Element in a Stream

There is no tree: values arrive one at a time and the kth largest is asked after each. A heap of at most k values holds the k largest seen, and its smallest member is the answer.

- Difficulty: Easy.
- What it teaches: when the order cannot be read from a structure, it has to be maintained, and k values are enough to maintain.
- What to watch: duplicates are values, so the heap holds them as separate entries.

## The order to try them

1. Read [the note](../notes/08-kth-largest-element.md) and write the decreasing order of the lesson tree from memory.
2. Do 1038 first, because it reads the order the walk produces.
3. Do 703 second, because it has to maintain that order without a tree.
4. Compare both against the [ledger](../worked-examples/lg-ledger.md) numbers before moving to the next row.

![Diagram: the practice route](../diagrams/lg-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read the values from the largest down] --> B[Keep a running total]
  B --> C[Each value becomes its own plus the larger ones]
  C --> D[A heap of the k largest]
  D --> E[Its smallest member is the answer]
```

</details>

## Where to read next

[1038](../solutions/binary-search-tree-to-greater-sum-tree-1038.md) and [703](../solutions/kth-largest-element-in-a-stream-703.md) each have three hints before their solution.
