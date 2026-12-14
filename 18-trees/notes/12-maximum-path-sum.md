[Trees](../README.md) | [Repository root](../../README.md)

# 12. Maximum Path Sum

## The problem in one line

Some tree questions are not answered by one number travelling up but by a small table of states, and the parent combines the tables instead of asking the subtree anything again. That is tree dynamic programming.

## Why a table and not a number

The [diameter row](10-diameter-of-binary-tree.md) needed one number upward, because a path through a node may use both sides and a path that continues upward uses one. The [robber row](../solutions/house-robber-iii-337.md) is different: whether a node may be taken depends on whether its parent was taken, so each subtree has to say what it is worth in both cases.

A table of two numbers per subtree answers both questions at once. The node above reads the two entries it needs, combines them, and returns its own two. Nothing below is asked twice, so the whole tree is solved in one pass.

## On the lesson tree

The five-node tree three, with two below it and three on two's right, and three on the right with one below it, answers seven: the two threes on the second level cannot both be taken with the root, so the best is the root and the leaf on the right, or the two threes.

The coin tree of three, zero, zero needs two moves, because the root has three coins and each of its children has none, so one coin travels each way.

## The code

The table and the combination:

```java
    private int[] haul(DpNode node) {
        if (node == null) {
            return new int[] {0, 0};
        }
        visits++;
        states++;
        int[] left = haul(node.left);
        int[] right = haul(node.right);
        int take = node.value + left[1] + right[1];
        int skip = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        return new int[] {take, skip};
    }
```

The engine with both questions, the array-form oracle and the two practice problems are in [TreeDp](../src/main/java/atlas/atdp/TreeDp.java), [DpOracle](../src/main/java/atlas/atdp/DpOracle.java), [Q337](../src/main/java/atlas/atdp/Q337.java) and [Q979](../src/main/java/atlas/atdp/Q979.java).

## What it costs

One visit per node, so the cost is linear, and the extra space is the height of the tree times the size of the table, which is two here. Asking the subtree again for each state instead would repeat work at every level.

## Where it goes wrong

- Returning one number when the parent needs two, which loses the state the answer depends on.
- Combining the wrong entries: a taken node adds its children's skipped values, not their best.
- Letting the table leak between calls, so a second question reads the first one's numbers.
- Assuming the answer is the root's first entry, when the best may be the second.

The [robber page](../explanations/tdp-rob.md) and the [coin page](../explanations/tdp-coins.md) take the two tables apart, and the [comparison](../comparisons/tdp-forms.md) sets them side by side.

![Diagram: a table from every subtree](../diagrams/12-maximum-path-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Every node returns a small table for its subtree] --> B[The parent combines the tables]
  B --> C[It never asks the subtree anything again]
  C --> D[So each node is solved once]
  D --> E[The answer is read off the root's table]
```

</details>
