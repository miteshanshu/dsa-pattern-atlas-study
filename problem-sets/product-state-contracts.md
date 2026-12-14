# Product-state practice and contracts

These problems share sign reasoning, but ask for different things. I check the requested object before choosing the state: any three positions, a contiguous product value, or the length of a positive-product range.

The official statements, difficulties and Java signatures were read directly. The implementations and explanations here are original. Their official examples were executed locally through independently compiled ordinary-instance adapters. That is not an online acceptance claim.

- **Easy, [628. Maximum Product of Three Numbers](https://leetcode.com/problems/maximum-product-of-three-numbers/).** Practise largest and smallest element extrema, multiplicity and the absence of an adjacency requirement.
- **Medium, [152. Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/).** Practise largest and smallest ending products, zero and nonempty initialization.
- **Medium, [1567. Maximum Length of Subarray With Positive Product](https://leetcode.com/problems/maximum-length-of-subarray-with-positive-product/).** Practise positive/negative ending lengths without multiplying magnitudes.

There is no Hard reference added just to fill a difficulty heading. These exercises cover the mapped running-extrema idea and two useful contract contrasts.

The arrows below give a reading order through separate choices, not execution steps of one algorithm.

![Diagram: product state contracts](diagrams/product-state-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["628: any three positions"] --> B["Keep largest and smallest elements"]
 B --> C["152: contiguous product value"]
 C --> D["Keep ending product extrema"]
 D --> E["1567: positive-product length"]
 E --> F["Keep positive and negative ending lengths"]
```

</details>

## Easy 628: three arbitrary positions

The input has at least three values, each between -1000 and 1000. Pick exactly three positions. The selected positions need not be adjacent. Equal values at different positions are separate available elements.

### Hints

1. The largest element can be useful even when two chosen values are negative.
2. Compare the three largest values with the largest value multiplied by the two smallest values.
3. Retain the three largest and two smallest values in one pass. Equality must shift a previous value down so multiplicity is preserved.

### Why the candidates are enough

For a positive winning product, either all three chosen values are positive or there are two negatives and one positive. The three largest maximize the first case. The two most negative values together with the largest positive maximize the second. Zeros and all-negative inputs are still covered by comparing the same two candidates. In an all-negative input, the three closest-to-zero values give the least negative triple.

The helper uses exact `BigInteger` multiplication for arbitrary general-library `int` values. Long sentinels lie outside the int domain, so they do not collide with real input values; after three inputs, every required top slot is filled. The official bounds keep the absolute product at most one billion, so the adapter's checked int conversion is safe on valid problem inputs.

For the current examples, `[1,2,-3]` gives -6, `[1,2,3,4]` gives 24 and `[-1,-2,-3]` gives -6. For `[-10,4,-10,5]`, the winner is 500 from the two -10 positions and 5. This last example also shows why adjacency must not be added accidentally.

The scan is Theta(n) time. A constant number of bounded input extrema and fixed-size triple products are retained, so the arbitrary-int helper still has constant auxiliary storage with respect to n. It does not sort or mutate the input. Fewer than three inputs are rejected.

## Medium 152: nonempty contiguous product

Find the maximum product of one nonempty contiguous subarray. A single element is already a candidate. The current statement guarantees the product of any subarray fits a signed 32-bit integer, not only the final maximum.

### Hints

1. Compare `[-2,3,-4]` with what a single maximum-ending state remembers.
2. Keep the smallest ending product too. A negative multiplier reverses their roles.
3. Save `oldHigh*x` and `oldLow*x` before updating either state. Compare both with the singleton x, then update the global best.

### Solution and dry run

The [source note](../04-arrays/notes/25-maximum-product-subarray.md) proves the recurrence and includes the full Java implementation. The [pattern guide](../patterns/running-product-extrema.md) explains recognition, preconditions and failure cases.

On `[2,3,-2,4]`, the pairs `(high,low)` are `(2,2)`, `(6,3)`, `(-2,-12)` and `(4,-48)`. The best seen is 6, even though the final ending high is 4. On `[-2,0,-1]`, zero beats every negative singleton; `[-2,-1]` is not contiguous and cannot be chosen.

The ordinary-instance adapter uses `maximumCheckedLong` and `Math.toIntExact`. Every computed extension is an actual subarray product, so the official any-subarray guarantee covers it. For general inputs outside that guarantee, the checked helper may throw. Use the exact method rather than hiding overflow or assuming long is unlimited.

The bounded helper is Theta(n) time and O(1) auxiliary words. The general exact method performs O(n) arithmetic operations but has growing integer bit lengths. Its witness tie rule does not change the official value-only answer.

## Medium 1567: positive product, maximum length

Here the magnitude is irrelevant. A positive product means an even count of negative values and no zero. Multiplying many large values would introduce overflow without helping the objective.

### Hints

1. Track the longest positive-ending and negative-ending intervals, not their products.
2. Positive values extend either existing sign. A negative value exchanges the roles.
3. If there is no negative-ending interval, a new negative cannot create a positive one. Zero clears both lengths.

### Recurrence and worked example

For a positive value, increment the positive length and increment the negative length only if it already exists. For a negative value, the new positive length is `oldNegative+1` when oldNegative is nonzero, otherwise zero. The new negative length is `oldPositive+1`, including the singleton negative when oldPositive is zero. Save oldPositive before assigning the new positive length. At zero, set both lengths to zero.

For `[0,1,-2,-3,-4]`, the `(positive,negative)` lengths are `(0,0)`, `(1,0)`, `(0,2)`, `(3,1)` and `(2,4)`. The largest positive length seen is 3. It comes from `[1,-2,-3]`, not the final negative-ending interval of length 4.

The other current examples are `[1,-2,-3,4]` giving 4 and `[-1,-2,-3,0,1]` giving 2. A zero cannot be inside a positive-product interval. The helper accepts an empty array and returns zero as a general-library extension; the official input is nonempty. Null is rejected. The input is unchanged.

One scan and constant scalar state give Theta(n) time and O(1) auxiliary words. Counts are at most the array length. No product overflow is possible because no product is formed.

## Runnable transfer helpers

`ProductPractice` keeps the two transfer objectives separate. It is a normal Java class compiled with the project.

```java
package atlas.arrays;

import java.math.BigInteger;
import java.util.Objects;

/** Transfer exercises: length by sign and three unrestricted indices are different objectives. */
public final class ProductPractice {
  private ProductPractice() {}

  /** Largest length with positive product. No product is formed. Empty input returns zero. */
  public static int longestPositive(int[] values) {
    Objects.requireNonNull(values, "values");
    int positive = 0;
    int negative = 0;
    int best = 0;
    for (int value : values) {
      if (value == 0) {
        positive = 0;
        negative = 0;
      } else if (value > 0) {
        positive++;
        if (negative > 0) negative++;
      } else {
        int oldPositive = positive;
        positive = negative == 0 ? 0 : negative + 1;
        negative = oldPositive + 1;
      }
      best = Math.max(best, positive);
    }
    return best;
  }

  /** Exact maximum from any three distinct positions, without sorting or changing input. */
  public static BigInteger maximumThree(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length < 3) throw new IllegalArgumentException("three positions required");
    long largest = Long.MIN_VALUE;
    long second = Long.MIN_VALUE;
    long third = Long.MIN_VALUE;
    long smallest = Long.MAX_VALUE;
    long nextSmallest = Long.MAX_VALUE;
    for (int value : values) {
      if (value >= largest) {
        third = second;
        second = largest;
        largest = value;
      } else if (value >= second) {
        third = second;
        second = value;
      } else if (value > third) {
        third = value;
      }
      if (value <= smallest) {
        nextSmallest = smallest;
        smallest = value;
      } else if (value < nextSmallest) {
        nextSmallest = value;
      }
    }
    BigInteger top = BigInteger.valueOf(largest);
    BigInteger allLargest =
        top.multiply(BigInteger.valueOf(second)).multiply(BigInteger.valueOf(third));
    BigInteger twoSmallest =
        top.multiply(BigInteger.valueOf(smallest)).multiply(BigInteger.valueOf(nextSmallest));
    return allLargest.max(twoSmallest);
  }
}
```

## Exact ordinary-instance adapters

These wrappers match the verified Java method names. They delegate to the local tested implementations. To use one in a judge, the helper code must be included or inlined too; a package-qualified call is not a claim that the judge ships this repository.

### 628

```java
package atlas.arrays.adapters.maximumthreeproduct;

/** Ordinary-instance adapter for the verified official signature. */
public class Solution {
  public int maximumProduct(int[] nums) {
    return atlas.arrays.ProductPractice.maximumThree(nums).intValueExact();
  }
}
```

### 152

```java
package atlas.arrays.adapters.maxproduct;

/** Ordinary-instance adapter for the verified official signature. */
public class Solution {
  public int maxProduct(int[] nums) {
    return Math.toIntExact(atlas.arrays.ProductSegments.maximumCheckedLong(nums));
  }
}
```

### 1567

```java
package atlas.arrays.adapters.positiveproductlength;

/** Ordinary-instance adapter for the verified official signature. */
public class Solution {
  public int getMaxLen(int[] nums) {
    return atlas.arrays.ProductPractice.longestPositive(nums);
  }
}
```

## What the local checks cover

All eight current official examples passed in an independent javac build, with ordinary Solution instances. Separate tests compare exact subarray values and witnesses with a cubic recomputation oracle, sign lengths with interval sign enumeration, and arbitrary triples with cubic index enumeration. Exhaustive five-value arrays through length 7 include singleton negatives, zeros, equal optima and sign flips. Full-int random cases and explicit oversized products check exact arithmetic and checked overflow behavior.

These tests support the local contracts. They do not prove every future input bound or later source row, and they do not mark unrelated patterns complete.

[Source note](../04-arrays/notes/25-maximum-product-subarray.md) · [Pattern](../patterns/running-product-extrema.md) · [Comparison](../comparisons/product-extrema-vs-sum-and-prefix.md) · [Worked trace](../worked-examples/product-sign-and-zero-trace.md) · [Arrays](../04-arrays/README.md) · [Repository](../README.md)
