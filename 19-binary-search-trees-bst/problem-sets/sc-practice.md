[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Practice route: the next letter, and the sum under an even grandparent

Both problems are free on the judge. The first is the successor question on a sorted array of letters, with a wrap the tree does not have, and the second is the ancestor half of this row: a value two levels above a node decides whether it counts.

## 744. Find Smallest Letter Greater Than Target

The letters are sorted, so the smallest letter greater than the target is its successor: the first letter after it. When no letter is greater, the answer wraps to the first.

- Difficulty: Easy.
- What it teaches: the successor of a value in a sorted array is one halving away, and the wrap is the case where the successor of the largest value is the smallest.
- What to watch: a letter equal to the target is not greater, so the search must go past every equal letter.

## 1315. Sum of Nodes with Even-Valued Grandparent

A value two levels above a node decides whether the node counts, so the walk carries the last two values down with it.

- Difficulty: Medium.
- What it teaches: an ancestor is only useful where it is met, so it is carried down the recursion rather than stored on the nodes.
- What to watch: a node needs two ancestors before the question applies, so the two top levels never count.

## The order to try them

1. Read [the note](../notes/10-inorder-successor.md) and write the two cases of the successor from memory.
2. Do 744 first, because it is the successor alone.
3. Do 1315 second, because it needs the ancestors rather than the order.
4. Compare both against the [ledger](../worked-examples/sc-ledger.md) numbers before moving to the next row.

![Diagram: the practice route](../diagrams/sc-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Halve to the first letter after the target] --> B[Wrap to the first when there is none]
  B --> C[Carry the parent and the grandparent down]
  C --> D[Add the node when the grandparent is even]
```

</details>

## Where to read next

[744](../solutions/find-smallest-letter-greater-than-target-744.md) and [1315](../solutions/sum-of-nodes-with-even-valued-grandparent-1315.md) each have three hints before their solution.
