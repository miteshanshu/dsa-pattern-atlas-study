# 454. 4Sum II: count tuples from four arrays

[Official problem](https://leetcode.com/problems/4sum-ii/). Checked 23 November 2026 against complete official question data. Medium, free, frontend/internal 454. All arrays have the same length n,1<=n<=200. Each value is in [-2^28,2^28]. Count tuples (i,j,k,l) choosing one position from each array whose values sum to 0. Equal numeric indices in different roles are legal. This differs from unique-value quadruplets chosen within one array.

## Recognition and increasing hints

Four independent roles let me split the sum into A+B and C+D. Every matching first pair combines with the current second pair. Counts need frequencies, not just membership.

1. Start with four loops to identify what makes two tuples different.
2. Store the sum for every first-two-array position pair.
3. Repeated sums need a frequency. A set discards valid choices.
4. For each second pair, add its complement frequency. Widen arithmetic and check final conversion.

![Diagram: four array pair counts](diagrams/four-array-pair-counts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A=1,2; B=-2,-1"] --> B["Pair frequencies: -1:1; 0:2; 1:1"]
 B --> C["C=-1,2; D=0,2"]
 C --> D["Second pair sum-1 needs 1: add 1"]
 D --> E["Second pair sum 1 needs-1: add 1"]
 E --> F["Sums 2 and 4 find nothing; total 2"]
```

</details>

[Editable diagram](diagrams/four-array-pair-counts.mmd).

## Original solution and correctness

The [compiled library](../04-arrays/src/main/java/atlas/arrays/FourSums.java), embedded in the [main note](../04-arrays/notes/17-four-sum.md), provides countAcrossFourArrays. Its map stores exactly the number of (A,B) position pairs with each sum. For a chosen (C,D) position pair, a valid tuple needs A+B=target-C-D. Adding that frequency counts all and only tuples with this second pair. Different second position pairs partition all possible tuples, proving no omission or double count.

No single-array overlap check applies because the indices belong to independent roles. Even when the caller passes the same array object in multiple roles, the method keeps that role-based contract. It does not count four distinct positions from one array.

## Both official examples

A=[1,2], B=[-2,-1] produce sum-1 once,0 twice and 1 once. C=[-1,2], D=[0,2] produce-1,1,2,4. Needed complements are 1,-1,-2,-4. The first two add 1 each and the others add 0. Answer 2. The official role tuples are (0,0,0,1) and (1,1,0,0).

For A=B=C=D=[0], sum 0 has frequency 1 and the only second pair adds 1. Answer 1. With two zeros in each array instead, there are 16 tuples. Deduplicating values would incorrectly give one.

## Baseline and selected complexity

Four role loops take Theta(A × B × C × D) time and O(1) auxiliary storage for a running count. Pair frequencies take expected O(A × B + C × D) time under normal hash dispersion and O(s) map entries, s<=A × B distinct first-pair sums. Equal lengths give expected O(n squared) time and O(n squared) space in the worst case. This is not an unconditional hash worst-case guarantee. Empty arrays return 0 in the broader library contract; official lengths start at 1.

## Java adapter and explicit dependency

Official Java returns int. The maximum count 200^4=1600000000 fits int. The library counts in checked long arithmetic, and the adapter narrows with Math.toIntExact. The exact official signature is preserved without silently wrapping broader out-of-domain inputs. This ordinary-instance adapter depends on atlas.arrays.FourSums and is not a standalone submission. No online acceptance is claimed.

```java
package atlas.arrays.adapters.foursumcount;

import atlas.arrays.FourSums;

/** Retained ordinary-instance adapter. Requires FourSums on the classpath. */
public class Solution {
  public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
    return Math.toIntExact(FourSums.countAcrossFourArrays(nums1, nums2, nums3, nums4, 0));
  }
}
```

## Arithmetic, ownership and edge cases

The library accepts arbitrary lengths, full-int values and long target. It widens before adding A+B. After all null checks, targets outside the sum of four ints return 0. That bound makes later complement subtraction safe. Checked addition detects a count beyond long. The adapter rejects counts beyond int rather than wrapping.

Inputs are read-only; no sorted copy is needed. [Tests](../04-arrays/src/test/java/atlas/arrays/FourSumsTest.java) run both official examples,200 zeros per role,1200 independent oracle cases, empty arrays, null, full-int sums and 216 zeros per role to prove checked adapter narrowing outside official constraints.

## Mistakes and revision

A set loses multiplicity. Returning unique value quadruplets answers another question. Requiring numerically different indices across roles removes legal tuples. Pair sums in int narrow the library extension. O(1) space ignores the frequency map. A method using one array needs its own distinct-position argument.

Explain why each second pair contributes one entire complement frequency and why those second-pair contributions partition the answer. Compare with [unique-value 4Sum](four-sum-unique-values.md), which removes duplicate value answers instead of counting duplicate position choices.

[Main note](../04-arrays/notes/17-four-sum.md) | [pattern](../patterns/two-anchors-pair-frontier.md) | [Arrays](../04-arrays/README.md) | [root](../README.md)
