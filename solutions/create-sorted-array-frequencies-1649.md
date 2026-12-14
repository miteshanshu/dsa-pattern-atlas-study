# Create Sorted Array through Instructions, Frequency Counts

[LeetCode 1649, Hard](https://leetcode.com/problems/create-sorted-array-through-instructions/) describes inserting into an ordered container, but asks only for the total insertion cost. I do not need to build that container. I need counts of earlier keys strictly below and strictly above the current key.

[Practice hints](../problem-sets/insertion-sort-practice.md) · [Insertion comparison](../comparisons/insertion-search-versus-movement.md) · [Repository](../README.md)

## Verify the target and bound

There are 1 through 100000 `instructions`, each a positive integer at most 100000. Each new key costs the smaller of its prior strictly-less and strictly-greater counts. Equal occurrences contribute to neither. Sum the costs modulo 10^9+7. Instructions remain in their original order; sorting them first would change the process.

A direct simulation can keep a sorted list, find each insertion position and shift a range. Even binary search leaves O(n^2) worst-case movement. That is useful as a small test oracle, not the scalable complete solution for the stated bound. An even simpler independent oracle scans all earlier values and counts both strict comparisons for every instruction.

## Store frequencies, not a sorted array

Use a one-based Fenwick tree over values 1..U, with U the maximum input value. A point update adds one occurrence. A prefix query returns the number of prior values at most its argument. Before adding current value, compute less=prefix(value-1) and `lessOrEqual` =prefix(value). If seen values have been processed, greater=seen- `lessOrEqual`. Add min(less, greater) to the running total, then update the current value frequency.

![Diagram: insertion reasoning](../diagrams/create-sorted-array-frequencies-1649.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Prior values: 1, 3, 3, 3<br/>Next value 2, seen 4"] --> B["prefix 1 = 1<br/>Strictly less 1"]
 A --> C["prefix 2 = 1<br/>Less or equal 1"]
 C --> D["Strictly greater<br/>4 minus 1 = 3"]
 B --> E["Cost min 1,3 = 1"]
 D --> E
 E --> F["Add cost modulo 1000000007"]
 F --> G["Only now add frequency at 2<br/>Process next instruction"]
```

</details>

The exact original native standalone is [Solution.java](../07-sorting-algorithms/judge/create-sorted-array-frequencies-1649/Solution.java). It does not import a library or mutate instructions.

```java
class Solution {
    public int createSortedArray(int[] instructions) {
        int max = 0;
        for (int value : instructions) max = Math.max(max, value);
        int[] tree = new int[max + 1];
        long cost = 0;
        for (int seen = 0; seen < instructions.length; seen++) {
            int value = instructions[seen];
            int less = prefix(tree, value - 1);
            int lessOrEqual = prefix(tree, value);
            cost = (cost + Math.min(less, seen - lessOrEqual)) % 1_000_000_007L;
            for (int at = value; at < tree.length; at += at & -at) tree[at]++;
        }
        return (int) cost;
    }
    private int prefix(int[] tree, int at) {
        int total = 0;
        while (at > 0) {
            total += tree[at];
            at -= at & -at;
        }
        return total;
    }
}
```

## Why the tree operations work

For a positive index at, `lowbit` =at&-at is its least significant set bit. tree[at] stores the total frequency in the inclusive interval [at- `lowbit` +1, at]. To query the prefix ending at at, add that interval and set at-= `lowbit`. The next interval ends immediately before the one just counted. These disjoint intervals cover the required prefix exactly and remove one set bit each step, so there are O(log(U+1)) steps.

To add an occurrence at value, update its containing interval, then set at+= `lowbit` to move to a larger containing interval. Continue until the index exceeds U. Every stored interval containing that value is updated once. Values are positive, so index 0 never enters the update loop. If zero were a legal key, direct one-based update at zero would not progress; the official domain avoids it. A general signed-key API would need coordinate compression or another offset strategy, not this direct mapping.

Before processing instruction i, the tree represents exactly the prior i occurrences. The two prefix queries therefore give exact strict-less and less-or-equal counts. Subtracting the latter from i separates strict-greater values while excluding duplicates. The next point update establishes the invariant for i+1. Modulo reduction preserves the required total residue. Use long for the accumulator rather than assuming repeated costs fit signed int.

## Duplicate-sensitive dry run

For [1, 3, 3, 3, 2, 4, 2, 1, 2], the first 1 costs 0. The three 3 values each have one smaller value and no larger value, so each costs 0; equal 3 values do not count as larger. The first 2 has less=1 and greater=3, so costs 1. The 4 has five smaller keys and no larger key, so costs 0. The next 2 has less=1 and greater=4, so costs 1. The next 1 has less=0 and greater=6, so costs 0. The final 2 has less=2 and greater=4, so costs 2. Total 4.

At any step, prefix(value)-prefix(value-1) is the prior equal count. That check catches a common wrong formula: greater=seen-less would include equals on the greater side. Querying before the update keeps the current occurrence outside both prior counts. Although updating first can leave some strict counts unchanged with carefully adjusted seen, it complicates the invariant for no benefit here.

## Costs and numeric limits

The maximum scan is O(n). Allocating the tree costs O(U) initialization, and n instructions each use two prefix queries plus one update, giving O(U+n log(U+1)) time with the direct-domain tree. This is often shortened to O(n log(U+1)) when treating the bounded domain initialization separately; the full bound includes U. Auxiliary storage is O(U), not O(n^2), and there is no sorted output array. Input remains unchanged.

Every frequency total is at most 100000 and fits int. The maximum possible aggregate cost can exceed signed int over a long schedule, so the running cost is long and reduced modulo 1_000_000_007L. The one-based update indices cannot approach signed overflow under U<=100000. These are source-domain facts, not an unrestricted-integer guarantee.

The exact standalone passed 19848 independent local cases. They include all three official examples, 9840 exhaustive ternary instruction arrays, 10000 seeded official-domain arrays checked against a quadratic prior-count oracle, 100000 equal/ascending/descending schedules, a 100000-instruction schedule with unreduced total 1_250_000_000 and expected residue 249_999_993, and alternating low/high keys with unreduced total 2_499_950_000 and expected residue 499_949_986. Tests also verify unchanged input. No online acceptance is claimed.

## Recognition and revision

The word insert suggests ordered maintenance, but the target only asks for ranks. A bounded positive universe makes direct frequency indexing possible. If the problem asked to output the sorted container after every step, that output would have a different cost and could not be ignored. If keys were arbitrary signed values, compress them first while preserving order or choose another order-statistic structure.

Do not include equals in either strict count, update zero in a one-based tree, sort away arrival order, use quadratic shifts as the full large-bound solution, or omit initialization time from an exact full complexity account. Explain what every tree[at] interval stores and why query intervals do not overlap. Then derive greater from seen and `lessOrEqual` without memorizing code. This is a practice extension. The later Fenwick-tree source chapter remains unfinished.
