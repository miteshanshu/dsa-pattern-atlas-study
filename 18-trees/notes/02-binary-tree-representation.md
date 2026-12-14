[Trees](../README.md) | [Repository root](../../README.md)

# 02. Binary Tree Representation

## The problem in one line

A binary tree can be written two ways, as nodes that hold two references each, or as slots in an array where the children of a slot sit at fixed positions, and the two ways describe the same tree.

## Why it works

A node with two references follows the shape of the tree. Each node stores its value and the two references below it, so an edge costs one link and a missing child costs nothing at all. The cost of that freedom is that a child is found by following a reference rather than by arithmetic, and a tree that is deep costs one reference per edge.

The array form replaces the references with arithmetic. Number the positions from zero, put the root in slot zero, and let the left child of slot `i` sit at `2i + 1` and the right child at `2i + 2`. Then the parent of a slot is `(i - 1) / 2`, and no reference is stored anywhere. The price is that a gap has to keep its place: a tree whose leaves sit far apart spends slots on positions that hold nothing.

## The two forms side by side

The pointer form is what a problem hands you and what most code returns, because a tree built by insertion can grow without a fixed size. The array form is what a complete tree looks like, and it is the form a heap uses, because a complete tree has no gaps and every position is used. A sparse tree in the array form pays for its gaps, which is why the two forms are chosen by shape rather than by taste.

## The round trip

Converting either way is one walk. From slots to references, read the array from the last slot backwards, so a child is always built before the parent that points at it. From references to slots, walk the tree breadth first and record each node at the index its position implies, then trim the array to the widest index used. On the lesson's seven-value tree the round trip keeps all seven slots and all seven values, and on a sparse tree of four slots and three values it keeps the gap where it was.

## The code

The slot arithmetic, which is the whole of the array form.

```java
    public int leftOf(int index) {
        check(index);
        return 2 * index + 1;
    }
```

The [pointer form](../explanations/rp-nodes.md) and the [array form](../explanations/rp-array.md) are each taken apart on their own page, the [comparison](../comparisons/rp-forms.md) weighs the two, and the [worked ledger](../worked-examples/rp-ledger.md) walks the round trip by hand.

## Where it goes wrong

- Writing the right child at `2i + 1` as well, which puts both children in one slot.
- Forgetting that a gap still occupies its position, so the indices after it shift and every later child is misplaced.
- Building the array form from a reference tree without trimming, which leaves a trail of empty slots after the last value.
- Assuming the array form is cheap for every tree, when a deep chain of `n` nodes needs `2^n` slots.
- Reading a slot that does not exist instead of treating it as a missing child.
- Converting a tree with a missing root, which is the empty tree and has no slots at all.

![Diagram: two ways to write one tree](../diagrams/02-binary-tree-representation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A tree can be written two ways] --> B[Each node holds two references]
  B --> C[A missing child is an empty reference]
  C --> D[Or each node sits in a numbered slot]
  D --> E[The left child sits at twice the slot plus one]
  E --> F[A gap marks a missing child]
```

</details>
