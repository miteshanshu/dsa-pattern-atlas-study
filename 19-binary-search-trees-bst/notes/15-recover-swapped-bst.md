[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 15. Recover Swapped BST

## The problem in one line

Two values of a search tree have been exchanged, and the shape has to be repaired without moving any link, which the order in order answers by naming the two values.

## The order is the evidence

A search tree read in order gives its values in increasing order. Two values out of place therefore show up as places where the order stops increasing, and each such place is a descent: a value smaller than the one before it.

The pair that matters depends on how far apart the two values sit in the order.

- Neighbours in the order break it once, so that one descent names both values.
- Values far apart break it twice, and the first descent names the larger value while the last descent names the smaller one.

So one remembered previous value, one comparison per adjacent pair, and two references that are overwritten as descents appear are enough for the whole question.

## The lesson tree

The clean tree holds 50, 30, 70, 20, 40, 60 and 80. Exchanging 20 and 60 breaks the order twice.

| Reading | Value |
| --- | --- |
| The order | 60, 30, 40, 50, 20, 70, 80 |
| Descents | two |
| Adjacent pairs compared | six |
| Larger misplaced value | 60 |
| Smaller misplaced value | 20 |
| Neighbours in the order | no |

Exchanging the two named values gives back 20, 30, 40, 50, 60, 70, 80, and reading that tree again finds nothing out of place.

## One descent instead of two

A chain of 10, 20 and 30 with 20 and 30 exchanged reads 10, 30, 20. There is one descent, at the pair 30 and 20, and two comparisons are enough. The descent names both values because they are neighbours in the order, which is why a single pair is enough there and not in the lesson tree.

## The code

```java
public BstSwaps detect() {
    order.clear();
    previous = null;
    first = null;
    second = null;
    inversions = 0;
    comparisons = 0;
    walk(root);
    return this;
}

private void walk(BstNode node) {
    if (node == null) {
        return;
    }
    walk(node.left);
    order.add(node);
    if (previous != null) {
        comparisons++;
        if (previous.value > node.value) {
            inversions++;
            if (first == null) {
                first = previous;
            }
            second = node;
        }
    }
    previous = node;
    walk(node.right);
}
```

The two references are the whole state: the first descent writes both, and every later descent overwrites only the second, which is what keeps the larger value from the first descent and the smaller value from the last.

## What it costs

| Question | Time | Space |
| --- | --- | --- |
| One pass over the tree | one comparison per adjacent pair | the height, for the recursion |
| The collected order | the same comparisons | the whole tree |

![Diagram: the two descents](../diagrams/15-recover-swapped-bst.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Two values exchanged] --> B[Read the tree in order]
  B --> C[The order stops increasing]
  C --> D[The first descent names the larger]
  D --> E[The last descent names the smaller]
  E --> F[Exchange those two values]
```

</details>

## Where to read next

- [The pass that remembers one value](../explanations/sw-pass.md)
- [Why both ends are kept](../explanations/sw-ends.md)
- [The walk, the array and the bounds](../comparisons/sw-readings.md)
- [The ledger of this row](../worked-examples/sw-ledger.md)
- [Practice route](../problem-sets/sw-practice.md)
- [The guide this row writes](../../patterns/inorder-inversion-detection.md)
