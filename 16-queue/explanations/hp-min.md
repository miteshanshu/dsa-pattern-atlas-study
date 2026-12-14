[Queue](../README.md) | [Repository root](../../README.md)

# The Smallest Value at the Root

## The shape

`MinHeap` keeps one block and one number. The block holds a complete binary tree in level order, and the number is the size. There is no head, no tail and no pointer: a cell's position in the block is its position in the tree, so the parent of index `i` is `(i - 1) / 2` and its children are `2i + 1` and `2i + 2`.

The rule is one comparison: a parent is never larger than its children. That is weaker than sorted, and much cheaper to keep.

## The two sifts

- An offer writes the value at index `size`, adds one to the size, and sifts up: while the value is smaller than its parent, swap and continue from the parent's index.
- A poll reads the root, moves the last value into the root, drops the size by one, and sifts down: while the value is larger than its smaller child, swap and continue from that child's index.

Each sift walks one path of the tree, so the cost is the height, which is the base two logarithm of the size.

## Why the block doubles rather than refusing

A heap has no natural ceiling, so the block grows when an offer finds it full. The growth allocates twice the cells and copies the values into the same indices, which is what keeps the tree's shape: the parent of index `i` is still `(i - 1) / 2` in the larger block.

Copying in place is the whole trick. A growth that re-ordered the values while copying would have to rebuild the heap, and a growth that copied them anywhere else would break every parent-child pair.

## The lesson, step by step

The block starts at four cells and takes `5`, `3`, `8`, `1`, `9`, `2`.

- `5` lands at index zero, which is the root, so nothing sifts.
- `3` lands at index one and swaps with `5`, so the root becomes `3`.
- `8` lands at index two and stays, because its parent is `3`.
- `1` lands at index three and walks up: it swaps with `3` at index one, then with `5` at the root, so the root becomes `1`.
- `9` finds the block full, so the block doubles to eight cells and `9` lands at index four, where its parent is `5`, so it stays.
- `2` lands at index five, swaps with `5` at index two, and stops, because its new parent is `1`.

The root is `1` and the size is six. Draining answers `1`, `2`, `3`, `5`, `8`, `9`, and the counts are four sifts up, four sift downs, fifteen comparisons, one growth and a peak of six.

## What it costs

- An offer is one write, one sift up and one comparison per level walked.
- A poll is one read, one move of the last value and one sift down.
- A peek is one read.
- The space is the block's length, and the growth copies the values once in a doubling.

## Where it goes wrong

- Sifting down with the larger child instead of the smaller one, which leaves a larger value above a smaller one.
- Stopping a sift up at the first parent that is smaller, but swapping on the way past it anyway, which breaks the order above.
- Copying a growth in a different order, which breaks every parent-child pair at once.
- Reading the size as the block's length after a growth, which reports cells that were never written.
- Treating the block as sorted, which it never is: only the root is in its final place.
- Answering a sentinel from an empty poll, which cannot be told apart from a value that was really in the heap.


![Diagram: the min heap and its two sifts](../diagrams/hp-min.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The root is the smallest value"]
 A --> B["An offer sifts up from the last cell"]
 B --> C["A poll sifts the last value down"]
```

</details>
