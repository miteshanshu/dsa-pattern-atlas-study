# Solution: Path Sum III (437)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 437: given the `root` of a binary tree and an integer `targetSum`, return the number of paths where the sum of the values along the path equals `targetSum`. The path does not need to start or end at the root or a leaf, but it must go downwards, traveling only from parent nodes to child nodes. Official limits: the number of nodes is in the range `[0, 1000]`, `-10^9 <= Node.val <= 10^9` and `-1000 <= targetSum <= 1000`. Examples: the tree `[10,5,-3,3,2,null,11,3,-2,null,1]` with target 8 answers 3, and `[5,4,8,11,null,13,4,7,2,null,null,5,1]` with target 22 answers 3.

![Diagram: Solution: Path Sum III (437)](../diagrams/zero-sum-solution-437.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Add the node value to the prefix"] --> B
 B["Look up prefix minus target"] --> C
 C["Record the prefix and recurse"] --> D
 D["Remove the record on the way back"]
```

</details>

[Editable diagram](../diagrams/zero-sum-solution-437.mmd).

## Approach

On one root-to-node walk, the prefix sum of the walk plays the role the array prefix plays in the lesson: a downward path that ends at the current node starts at an ancestor boundary, and it sums to the target exactly when that boundary has prefix `current - target`. Keep a frequency map of the prefixes on the current walk, seeded with 0 once for the boundary above the root. On entering a node, add its value to the prefix, look up `prefix - target`, record the prefix, and recurse. On the way back, remove the record, so a finished subtree never offers a start to its siblings: such a start would not be an ancestor, and the path would not go downwards. This is the row's exact walk with the array replaced by a tree.

## Native code

```java
import java.util.HashMap;
import java.util.Map;

/** Standalone solution: prefix sums on root-to-node walks, with a frequency map that is cleaned up on the way back. */
public final class PathSumCounter {
    /** A binary tree node. */
    public static final class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;
        public TreeNode(int val) { this.val = val; }
    }

    public int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> seen = new HashMap<>();
        seen.put(0L, 1);
        return (int) walk(root, 0L, targetSum, seen);
    }

    private long walk(TreeNode node, long prefix, int target, Map<Long, Integer> seen) {
        if (node == null) return 0;
        prefix += node.val;
        long count = seen.getOrDefault(prefix - target, 0);
        seen.merge(prefix, 1, Integer::sum);
        count += walk(node.left, prefix, target, seen);
        count += walk(node.right, prefix, target, seen);
        seen.merge(prefix, -1, Integer::sum);
        return count;
    }
}
```

## Complexity

Time O(n) expected, one visit per node. Space O(h) for the recursion and the map entries on the current walk. The prefix is a `long`, since 1000 values of 10^9 reach 10^12, while the count fits an `int` under the official limits.

## What was tested

The native class returns 3 on both official examples. In `ZeroSumPracticeTest` it matches the main class and a check that starts a downward walk at every node, on 3000 random trees of 0 to 10 nodes with values from -3 to 3 and targets from -4 to 4, and a 1000-node alternating chain matches the main class. The main class is also checked against the direct walks on a tree of two values of 10^9, where the prefix passes the `int` range. A separate harness compares the native class with its own per-node walks on 30000 random cases (seed 1028) and printed `ok 30000 seed 1028`. The saved official data has no Java method template, so the method names are my own choice and the classes were not run against an online judge.

## Mistakes to avoid

Forgetting to remove the record on the way back, which lets a path start in a finished sibling subtree, and that path does not go downwards. Recording the prefix before the lookup, which lets a node match itself and counts an empty path. Seeding the 0 boundary more than once. Using `int` for the prefix, which overflows on the official value range.

## A dry run on the first official tree with target 8

Official example 1 answers 3. The map starts with prefix 0 seen once.

- At the left `3`: the walk `10 5 3` has prefix 18, the lookup is 10, and the root holds it, so the path `5 3` sums to 8.
- At `1`: the walk `10 5 2 1` has prefix 18, the lookup is 10, and the root holds it, so the path `5 2 1` sums to 8.
- At `11`: the walk `10 -3 11` has prefix 18, the lookup is 10, and the root holds it, so the path `-3 11` sums to 8.

Every other lookup misses, and the count is 3. The second official example, target 22, answers 3 with the paths `5 4 11 2`, `5 8 4 5` and `4 11 7`, each found by the same lookup at its end node.

## Why the cleanup keeps the count honest

The map must hold exactly the boundaries of the current walk: the root boundary, plus one boundary per ancestor of the current node. Adding the prefix on entry extends the walk, and removing it on exit restores it, so when a sibling subtree is visited, the boundaries of the finished sibling are gone. A start in a finished sibling is not an ancestor of the current node, and the path between them would go up before it goes down, which the problem forbids. With the cleanup, each lookup counts exactly the valid starts, and each path is counted once at its end node.

[Practice](../problem-sets/zero-sum-practice.md) | [Lesson](../notes/08-count-zero-sum-subarrays.md) | [Ledger](../worked-examples/zero-sum-ledger.md)
