[Queue](../README.md) | [Repository root](../../README.md)

# 515. Find Largest Value in Each Tree Row

## What the problem asks

A binary tree is given, and one number is wanted for every row: the largest value in it. The answer runs from the root's row down to the deepest row, and the values may be negative.

The official contract is at https://leetcode.com/problems/find-largest-value-in-each-tree-row/ and its examples answer `1 3 9` and `1 3`.

## Three hints, in order

- One number per row means the rows have to be exact, so the walk reads the queue's width before each pass.
- Take the largest value of the row while the row is being taken, and write it down when the pass ends.
- Start the comparison from the smallest number an `int` can hold rather than from zero, because a row of negative values would otherwise answer zero.

## The solution

```java
    public static int[] largestValues(TreeNode root) {
        List<List<Integer>> levels = LevelWalk.levels(root);
        int[] largest = new int[levels.size()];
        for (int row = 0; row < levels.size(); row++) {
            int best = Integer.MIN_VALUE;
            for (int value : levels.get(row)) {
                best = Math.max(best, value);
            }
            largest[row] = best;
        }
        return largest;
    }
```

Each row is reduced as it comes out, so the walk holds one row and one answer per row. The comparison starts at the smallest `int`, which is the one place this problem can go wrong on a tree whose values are all negative.

## What it costs

- One visit per node, so the walk is linear in the tree.
- One answer per row and a queue no wider than the widest row.
- No sorting and no second pass over the values.

## What the tests check

- Both official examples.
- A single node and a leaning chain, where every row holds one value and the answer is the chain itself.
- A tree whose values are all negative, which a comparison started at zero would answer as zero.
- An empty tree, which answers no numbers rather than one zero.

![Diagram: walk one row, keep its largest](../diagrams/lo-solution-515.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk one row"]
 A --> B["Keep its largest"]
 B --> C["One answer per row"]
```

</details>
