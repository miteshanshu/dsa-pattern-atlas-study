# 2552, close waiting triples without sorting

The [official Hard problem](https://leetcode.com/problems/count-increasing-quadruplets/) asks for i<j<k<l and nums [i]<nums [k]<nums [j]<nums [l]. Input is a permutation 1.. n, with 4<=n<=4000. I do not sort. A sorted copy would remove exactly the crossing middle pair that the problem requires.

## Baseline and partial states

Four loops over increasing positions with the three value comparisons form a Theta(n to the fourth), O(1)-extra-space baseline. That is useful for small permutation checks, not n 4000. One intermediate approach fixes j, k and independently counts eligible i to the left and l to the right. Direct rescans are cubic. Full prefix/suffix count tables can reduce work to quadratic but use quadratic space.

I retain only triples that are already complete on their left side. Before processing new position x, triples [j] counts all i<j<k<x satisfying nums [i]<nums [k]<nums [j]. Each is waiting for a later value above nums [j]. This state compresses many different i, k choices into a count without losing what a future l needs.

![Diagram: 2552, close waiting triples without sorting](../diagrams/increasing-2552.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["New position x; scan earlier j"] --> B{"nums[j] < nums[x]?"}
 B -->|yes| C["x is l: add waiting triples[j]"]
 C --> D["Increment smallerBefore for future j"]
 B -->|no, larger| E["x is k: triples[j] += smallerBefore"]
 E --> F["Keep state for a later closing l"]
 D --> G["Next earlier j"]
 F --> G
```

</details>

[Editable source](../diagrams/increasing-2552.mmd).

## Complete native Java

```java
class Solution {
    public long countQuadruplets(int[] nums) {
        // triples[middle] counts completed i,middle,k states waiting for a later l.
        long[] triples = new long[nums.length];
        long answer = 0;
        for (int last = 0; last < nums.length; last++) {
            long smallerBefore = 0;
            for (int middle = 0; middle < last; middle++) {
                if (nums[middle] < nums[last]) {
                    answer += triples[middle];
                    smallerBefore++;
                } else if (nums[middle] > nums[last]) {
                    // last is now k, not l. Earlier indices with smaller values supply i.
                    triples[middle] += smallerBefore;
                }
            }
        }
        return answer;
    }
}
```

## What smallerBefore means

Within the scan of earlier j at fixed x, smallerBefore counts positions i<j with nums [i]<nums [x]. If nums [j]>nums [x], x can be k. Each such earlier i creates one new i, j, x triple, so add smallerBefore to triples [j]. If nums [j]<nums [x], x can be l. Every old triple stored at j now satisfies its final inequality, so add triples [j] to the answer. Then include j in smallerBefore for later j positions.

The two branches are exclusive. The official input has no equal values. A triple created using x as k is not closed by the same x, because creation and closure require opposite comparisons for that fixed j. All state is local to the method, so repeated calls start empty.

## Detailed trace

For [1,3,2,4,5], x 0 has no earlier j. At x 1(value 3), j 0(value 1) contributes no waiting triples and makes smallerBefore 1. At x 2(value 2), j 0 increments smallerBefore to 1, then j 1(value 3) is greater, so triples [1] becomes 1. That state represents i 0, j 1, k 2.

At x 3(value 4), j 1(value 3) is smaller and closes that state, adding 1. At x 4(value 5), the same retained triple closes with a different l and adds 1 again. Reusing the partial triple is correct because l 3 and l 4 identify different quadruplets. Total 2. On [1,2,3,4], no greater earlier j creates a waiting triple, so the answer is 0.

## Proof by the arrival position

Before x, the stored-state invariant holds. A comparison with nums [j]>nums [x] creates exactly all legal triples whose k is x, using every i<j with smaller value. These new states will be available only to future positions. A comparison with nums [j]<nums [x] closes exactly all earlier legal triples at this j with l=x. Every valid quadruplet has one arrival position l and one stored j, so it is counted once. Processing x preserves the invariant for x+1.

Two nested scans do O(n squared) comparisons. The waiting array has O(n) long cells. There is no sorting and no quadratic prefix table. The answer is at most choose(4000,4)=10650673999000, within long but not int. Each partial triple count also fits long. State updates and final accumulation therefore use long. Native invalid-input checks are outside the official permutation contract.

## Stress cases and limits of this transfer

The 4000-element permutation with ascending blocks [1..1000],[2001..3000],[1001..2000],[3001..4000] has one choice from each block and exactly 1000000000000 valid quadruplets. Other block choices cannot satisfy both middle inversion and surrounding inequalities. Strictly increasing or decreasing permutations give 0.

This algorithm is not a sorted Four Sum solution. It teaches that fixing an output role and retaining only future-relevant state can replace enumeration when reordering is forbidden. It does not complete later DP or permutation source lessons. The [output comparison](../comparisons/quadruple-output-and-order.md) keeps that boundary explicit.

Local checks cover all permutations of lengths 4..8,30000 further seeded permutations, both official examples, maximum-length block/increasing/decreasing inputs and repeated calls. Independent four-loop oracles validate the small cases. There is no online acceptance claim. For revision, define triples [j] before x, explain the exclusive x-as-k/x-as-l roles, and show why adding smallerBefore after rather than before the comparison preserves i<j.

[Chapter](../README.md) | [Repository](../../README.md)
