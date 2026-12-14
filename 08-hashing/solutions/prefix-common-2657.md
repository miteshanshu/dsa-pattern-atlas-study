# Find the Prefix Common Array of Two Arrays 2657

[Hashing](../README.md) | [Repository](../../README.md)

## Contract and pattern transformation

[Official statement](https://leetcode.com/problems/find-the-prefix-common-array-of-two-arrays/) | [Ordinary native source](../judge/prefix-common-2657/Solution.java)

This Medium problem gives equal-length permutations of 1..n, with 1<=n<=50. Each value appears exactly once in each side. At index i, return the size of the intersection of prefixes A[0..i] and B[0..i]. The growing prefixes, not the full arrays, define the state.

![Diagram: prefix common 2657](../diagrams/prefix-common-2657.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["A:1,3,2,4<br/>B:3,1,2,4"] --> B["i 0:add 1 to A,3 to B<br/>common 0"]
 B --> C["i 1:add 3 then 1<br/>both cross old prefixes<br/>common 2"]
 C --> D["i 2:add 2 to A then B<br/>equal arrivals count once<br/>common 3"]
 D --> E["i 3:add 4 to A then B<br/>common 4"]
 E --> F["Output 0,2,3,4"]
```

</details>

[Editable source](../diagrams/prefix-common-2657.mmd).

## Baseline and invariant

Rebuild each prefix's sets and count their intersection at every index. That straightforward approach takes expected O(n squared) total work and O(n) set storage. Instead keep the two growing membership sets and a running common count.

At the start of index i, common is the previous prefix intersection size. Add A[i] first. If B's old prefix contains it, that value becomes common now. Then add B[i]. If A's updated prefix contains it, it becomes common now. The permutation condition means neither arrival was present earlier on its own side, so no already-common value is counted again.

If A[i]==B[i], the first probe does not see this new value in B's old prefix. The second probe sees it in A's updated prefix and counts it once. If they differ, they refer to different possible new members, so both may add one without duplication. These cases prove the update preserves the invariant.

## Exact native Java

```java
import java.util.HashSet;
import java.util.Set;
class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        Set<Integer> seenA = new HashSet<>(), seenB = new HashSet<>();
        int[] result = new int[A.length];
        int common = 0;
        for (int i = 0; i < A.length; i++) {
            seenA.add(A[i]);
            if (seenB.contains(A[i])) common++;
            seenB.add(B[i]);
            if (seenA.contains(B[i])) common++;
            result[i] = common;
        }
        return result;
    }
}
```

## Dry run and costs

For A=[1,3,2,4], B=[3,1,2,4], index 0 creates disjoint {1} and {3}, count 0. At index 1, A's 3 is in B's earlier set and B's 1 is in A's earlier set, count 2. Equal arrival 2 at index 2 counts once, giving 3. Equal arrival 4 gives 4. Output is [0,2,3,4].

Expected time is O(n) under proper dispersion, with O(n) sets and O(n) returned counts. A bounded Boolean or frequency array can exploit the 1..n domain instead, but this implementation keeps set membership visible. No full intersection set is materialized after each step.

## Failure conditions and validation

The simpler update assumes permutation inputs. For A=[1,1] and B=[1,1], it would count an already-common value again. A general duplicate-array version must guard each side's actual first insertion and handle simultaneous first arrivals carefully. Do not silently reuse this native code for that different contract.

Every pair of permutations for sizes 1 through 5, 15017 pairs total, is checked against independently rebuilt prefix intersections. This includes equal arrivals and two newly common values in one step. Ordinary source compiles separately. No online acceptance is claimed. Explain why checking both old sets before insertion would miss equal arrivals, and why inserting both before both probes would count equal arrivals twice. Return to [the practice route](../problem-sets/common-elements-practice.md) and [main lesson](../notes/15-find-common-elements.md).
