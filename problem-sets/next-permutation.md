# 31. Next Permutation

[Official problem](https://leetcode.com/problems/next-permutation/), free Medium. The complete official contract was checked on 23 November 2026. Rearrange `nums` in place into the next lexicographic permutation. If none exists, rearrange to ascending order. Only constant extra memory is allowed. The official domain is 1<=length<=100 and 0<=value<=100. Empty arrays and arbitrary signed ints are helper extensions, not official inputs.

Official examples are `[1,2,3]` to `[1,3,2]`, `[3,2,1]` to `[1,2,3]`, and `[1,1,5]` to `[1,5,1]`. This is a multiset-order problem, not next greater element at each position. It practices [Pivot Finding](../patterns/rightmost-pivot-finding.md) and [Reverse Suffix](../patterns/reverse-nonincreasing-suffix.md).

## Hints, in increasing detail

1. Ask whether changing only the final non-increasing suffix can make the array larger.
2. Preserve the longest prefix possible, then increase its next value by the least amount.
3. Find the rightmost ascent, swap its left value with the rightmost strict greater suffix value, then reverse the suffix. With no ascent, reverse everything.

## Separate explanation

Generating all arrangements works only for tiny teaching inputs. Sorting the suffix after a correct pivot/successor swap is a useful intermediate step, but unnecessary. The suffix remains non-increasing after swapping with the rightmost strict greater value. Reversal makes it minimum. This gives the least larger pivot with the least remainder while preserving the longest possible prefix.

![Diagram: next permutation](diagrams/next-permutation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Official 31: 3 2 1"] --> B["No adjacent ascent"]
 B --> C["No strict successor exists"]
 C --> D["Contract still requires a mutation"]
 D --> E["Reverse whole array: 1 2 3"]
 E --> F["void adapter ignores helper false status"]
```

</details>

The maximum case is not a no-op. For `[3,2,1]`, p reaches -1 and the whole input reverses. The helper returns false after wrapping, but the official method returns void. The adapter ignores that extra status intentionally.

## Compiled ordinary-instance adapter

This is dependency-explicit repository code, not a standalone pasted judge submission. It requires the compiled helper [LexicographicPermutations](../04-arrays/src/main/java/atlas/arrays/LexicographicPermutations.java). In a standalone judge submission include the algorithm and its private helpers in the judge class; do not paste this adapter without its dependency.

```java
package atlas.arrays.adapters.nextpermutation;

import atlas.arrays.LexicographicPermutations;

/** Problem31 instance signature; compiled helper dependency is explicit. */
public final class Solution {
  public void nextPermutation(int[] nums) {
    LexicographicPermutations.nextInPlace(nums);
  }
}
```

Worst-case time is Theta(n), best case constant for a final ascending pair, and auxiliary space is Theta(1). The method changes the same array object. Duplicates, a maximum arrangement and a singleton need no special allocation. Compare directly rather than subtracting full-int values in the general helper. No online acceptance or personal solving history is claimed; all official examples run in local compiled tests.

For revision, explain why equality extends the suffix and why false status is not proof of no mutation. Trace `[1,3,2,2]` to check the rightmost equal-copy rule.

[Main note](../04-arrays/notes/19-next-permutation.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
