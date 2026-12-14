# 238. Product of Array Except Self

[Official problem](https://leetcode.com/problems/product-of-array-except-self/), verified 23 November 2026, free Medium, frontend 238 and internal 238. Input length is 2..100000, values -30..30. Return each all-other-index product. Every prefix/suffix product and each output fit 32-bit integer. O(n) time and no division are required. The follow-up excludes output from the O(1) extra-space allowance.

## Why the pattern fits and increasing hints

Each answer removes one position but keeps both sides in their original index roles. The [exclusive product pattern](../patterns/exclusive-product-sweeps.md) reuses those sides. Input need not be sorted, and zeros make total-product division unsuitable even before considering the explicit prohibition.

1. Fix one index and multiply the other positions to state the baseline.
2. Precompute the product strictly before each index.
3. Precompute the product strictly after it. Which two disjoint sets remain?
4. Store the left products in output, then carry only one right product backward. Combine before extending the suffix.

![Diagram: product except self](diagrams/product-except-self.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: -1, 1, 0, -3, 3"] --> B["At the zero position:<br/>left product = -1<br/>right product = -9"]
 B --> C["Excluded zero:<br/>answer = 9"]
 C --> D["Every other position<br/>still includes that zero:<br/>answer = 0"]
 D --> E["Result: 0, 0, 9, 0, 0<br/>No division"]
```

</details>

[Editable source](diagrams/product-except-self.mmd).

## Original solution and complete examples

The first pass writes each exclusive prefix to output. The second multiplies it by the exclusive suffix. Disjoint sides contain exactly every index except the current one, so each output is correct. Reverse updates cannot destroy a prefix still needed by another position. The [main note](../04-arrays/notes/18-product-except-self.md) embeds the complete compiled helper and traces every update for [1,2,3,4].

For [1,2,3,4], prefixes [1,1,2,6] combine with suffixes [24,12,4,1] to give [24,12,8,6]. For [-1,1,0,-3,3], the zero position excludes zero and combines -1 with -9 to give 9. Every other position retains zero, giving [0,0,9,0,0]. Both official examples pass JUnit and an independent retained-adapter Java harness.

## Retained ordinary-instance adapter

This exact Java signature compiles in its own package and depends on atlas.arrays.ExcludingProducts. It is not a standalone judge paste. A single-file submission removes the package and includes or inlines the helper. No online acceptance is claimed.

```java
package atlas.arrays.adapters.productexceptself;

import atlas.arrays.ExcludingProducts;

/** Ordinary-instance official entry. Requires the retained atlas.arrays helper. */
public class Solution {
  public int[] productExceptSelf(int[] nums) {
    return ExcludingProducts.checkedInt(nums);
  }
}
```

## Boundaries, cost and revision

checkedInt uses O(n) time and O(1) auxiliary words excluding its fresh O(n) output, under the official bounded-prefix/suffix/output promise. It detects intermediate and answer overflow rather than wrapping. Empty/singleton inputs are separately labeled library extensions, not official cases. For broader arbitrary int data, the exact BigInteger methods have different bit-cost and payload bounds.

Avoid division, value-based deletion of duplicates, suffix updates before combining, input mutation and including output in an unqualified constant-total-space claim. Explain one zero and two zeros, the first and last empty sides, and why repeated values remain repeated factors. [Tests](../04-arrays/src/test/java/atlas/arrays/ExcludingProductsTest.java) include every small five-value array through length six and 100000-element official-size inputs.

[Main note](../04-arrays/notes/18-product-except-self.md) | [Matrix comparison](construct-product-matrix.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
