# 556. Next Greater Element III

[Official problem](https://leetcode.com/problems/next-greater-element-iii/), free Medium. The complete official contract was checked on 23 November 2026. Given a positive int n, return the smallest greater positive int with exactly the same decimal digits. Return -1 if none exists or the answer would exceed the signed 32-bit maximum. Official domain: 1<=n<=2^31-1. Official examples are 12 to 21 and 21 to -1.

Despite its title, this is not the next-greater-item monotonic-stack problem. Positive decimal integers of the same digit length have the same numeric and lexicographic order. The patterns are [Pivot Finding](../patterns/rightmost-pivot-finding.md) and [Reverse Suffix](../patterns/reverse-nonincreasing-suffix.md), followed by a range check. The [array version](next-permutation.md) wraps; this task does not.

## Hints, in increasing detail

1. Preserve the longest digit prefix possible rather than increasing an early digit.
2. Apply next permutation to the digits, but distinguish a genuine successor from wraparound.
3. Build the candidate in long, then check it fits int before casting. At most ten decimal digits fit long safely.

## Separate explanation and trace

Convert n to digits in fresh storage. If the array helper returns false, no strict successor exists, even though the scratch digits wrapped. Return -1 immediately. Otherwise the helper produced the immediate next digit arrangement. Accumulate it in long and reject values above 2147483647 before casting.

For 120, suffix `[2,0]` is maximal and pivot 1 is at index 0. The least strict greater digit is 2. Swap to `[2,1,0]`, reverse the suffix to `[2,0,1]`, and return 201. For 21 there is no pivot, so return -1 rather than the wrapped 12. For 2147483476 the result 2147483647 fits exactly. For 1999999999 the next arrangement 9199999999 fits long but not int, so return -1. No later arrangement can restore the fit: every later arrangement is numerically larger still.

![Diagram: next greater element iii](diagrams/next-greater-element-iii.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Decimal digits in fresh storage"] --> B["Run next permutation"]
 B --> C["False status means no successor: return -1"]
 C --> D["For true status, continue with changed digits"]
 D --> E["Accumulate at most 10 digits in long"]
 E --> F["Above 2147483647: return -1"]
 F --> G["Otherwise cast to int and return"]
```

</details>

A strict lexicographic increase of a positive decimal input cannot introduce a leading zero. Either the first digit increases or it stays unchanged while a later position increases. The multiset is preserved, including zeros and repeated digits. The helper rejects nonpositive integers as stated library behavior; they are outside the official domain.

## Compiled ordinary-instance adapter

The helper dependency is explicit. This is tested repository code, not a dependency-free judge paste. The complete digit extraction, permutation and safe accumulation are in [LexicographicPermutations](../04-arrays/src/main/java/atlas/arrays/LexicographicPermutations.java), embedded in the [main note](../04-arrays/notes/19-next-permutation.md#complete-compiled-java).

```java
package atlas.arrays.adapters.nextgreaterdecimal;

import atlas.arrays.LexicographicPermutations;

/** Problem556 instance signature; compiled helper dependency is explicit. */
public final class Solution {
  public int nextGreaterElement(int n) {
    return LexicographicPermutations.nextGreaterDecimal(n);
  }
}
```

For d digits, time is O(d) and auxiliary storage is O(d) for the decimal and digit arrays. This API has d<=10, but stating only O(1) hides conversion work. The array helper itself uses constant auxiliary words. Casting before the range check can wrap the candidate. Parsing a potentially ten-digit candidate directly as int can throw instead of returning the required -1.

Local tests run both official examples, int-boundary successes/failures, repeated and zero digits, and seeded independent digit-permutation oracles. No online acceptance or personal solving history is claimed. For revision, contrast absent, overflowing and wrapped results. They have different internal evidence even though the first two return -1 here.

[Main note](../04-arrays/notes/19-next-permutation.md) | [31](next-permutation.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
