[Trees](../README.md) | [Repository root](../../README.md)

# 22. Identical Trees

## The problem in one line

Two trees are the same when they have the same shape and the same values, so one walk steps through both at once, taking one node from each tree at every step.

## Why two pointers

A walk over one tree answers questions about that tree alone. A question about two trees needs both positions at the same time: which node of the first tree is being compared with which node of the second. Stepping the two walks together keeps that pairing fixed, so a difference is caught at the exact place where it happens rather than after both trees have been read.

## The pairing

This row's pairing is the aligned one. The two roots are compared first, then the left child of the first tree with the left child of the second, and the right child with the right. Every level keeps that alignment, so the walk always knows which two nodes are being compared.

The rules are four lines:

- Both empty is a match.
- One empty and the other not is a mismatch.
- Two values that differ are a mismatch.
- Otherwise the left pair and the right pair must both match.

## On the lesson tree

The lesson tree holds one at the root, two and three below it, four and five under the two, and six as the right child of the three. That is six nodes.

A copy of it answers true after thirteen pairs: one pair for each of the six positions and one for each of the seven empty places the walk visits.

The same tree with the last leaf changed from six to seven answers false, but only after eleven pairs, because the walk has to reach that leaf before it can see the difference. A shallower difference is cheaper: one with a two on the left against one with a two on the right answers false at the second pair.

## The code

The walk, one pair at a time:

```java
    private boolean step(SimNode one, SimNode other) {
        pairs++;
        if (one == null || other == null) {
            return one == other;
        }
        if (one.value != other.value) {
            return false;
        }
        return step(one.left, other.left) && step(one.right, other.right);
    }
```

The engine with the walk and the subtree search, the array-form oracle and the two practice problems are in [SimSame](../src/main/java/atlas/atsim/SimSame.java) and the files beside it.

## What it costs

The walk answers after one comparison per pair of positions it reaches, so a true pair of trees costs one per position pair, which is linear in the smaller tree. A mismatch costs only the pairs above it, so a difference near the root is nearly free. The recursion holds one path, so the extra space is the height.

## Where it goes wrong

- Comparing left with right, which is the mirror check of the previous row and a different question.
- Treating one empty side as a match, which makes every tree equal to a prefix of itself.
- Comparing values only, which accepts two trees with the same values in different places.
- Recursing before comparing the values, which does work the answer does not need.

The [pairing page](../explanations/sim-pairing.md) and the [cost page](../explanations/sim-cost.md) take the two halves apart, the [comparison](../comparisons/sim-forms.md) sets the forms side by side, the [write ledger](../worked-examples/sim-ledger.md) counts every pair of the lesson, and the [guide](../../patterns/simultaneous-dfs.md) carries the technique.

![Diagram: one walk over two trees](../diagrams/22-identical-trees.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One walk, two trees] --> B[Step both at once]
  B --> C[Left with left]
  C --> D[Right with right]
  D --> E[Stop at the first difference]
```

</details>
