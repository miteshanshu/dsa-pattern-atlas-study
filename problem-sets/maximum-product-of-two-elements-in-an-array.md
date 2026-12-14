# Maximum Product of Two Elements in an Array

[Official problem 1464](https://leetcode.com/problems/maximum-product-of-two-elements-in-an-array/), Easy. Choose two different indices i and j to maximize `(nums[i]-1)*(nums[j]-1)`. Equal values at those positions are allowed. Official length is two through 500, with values one through 1000.

The actual examples are `[3,4,5,2]` giving 12, `[1,5,4,5]` giving 16, and `[3,7]` giving 12. In the second example the two fives are both useful. A distinct-second-maximum method would throw one away and answer the wrong problem.

## Required concepts and recognition

Read [Second Largest / Smallest](../04-arrays/notes/04-second-largest-smallest.md), [Multiple Variable Tracking](../patterns/multiple-variable-tracking.md) and [nested enumeration](../patterns/nested-enumeration.md). Understand different positions versus different values, positional top-two ranks and numeric promotion before arithmetic.

Under the official positive bounds, subtracting one gives nonnegative values. Increasing either factor cannot reduce their product. The two largest occurrences therefore suffice. The full-signed course extension below is labelled separately because that monotonic argument no longer justifies looking only at the largest values.

## Hints in increasing detail

1. A direct solution can test every pair i<j. What is its repeated work?
2. Under the official bounds, both shifted factors are nonnegative. Which two occurrences maximize them?
3. Track two largest occurrences, not two distinct values. A repeated largest value can occupy second.
4. If also supporting signed course values, compare the two smallest shifted factors' product with the two largest factors' product. Widen before subtracting one or multiplying, and check before returning a potentially out-of-range int.

## Contract, official bounds and course extension

All methods reject null with NullPointerException and arrays shorter than two with IllegalArgumentException. They leave the input unchanged. The long helpers deliberately accept arbitrary signed int values and longer course arrays. That extension is not a claim that the official statement includes negative values or lengths beyond 500.

The two int methods compute the same exact long answer, then use Math.toIntExact. Every official answer fits: the maximum is `999*999 = 998001`. A signed course answer outside the int range throws ArithmeticException rather than silently wrapping. An in-range signed answer, including a negative answer, is accepted. There is no hidden validation restricting the methods to positive official values.

The input is not sorted or copied, and the scalar result retains no array reference. The caller must not mutate the array concurrently. Distinct positions are enforced by enumerating i<j in the baseline and by seeding and updating from separate occurrences in the tracker.

## Approach 1, enumerate all pairs

Seed best from positions zero and one. Then inspect every i<j pair and keep its maximum shifted product. The initial pair is harmlessly evaluated once more inside the loops. A zero best seed would be wrong for signed input `[0,2]`, whose only product is -1.

This direct approach follows the statement literally. It has no duplicate-value filter because different indices are enough. Widening before each subtraction keeps every transformed int value exact, and multiplication is performed as long.

## Approach 2, track endpoint pairs

Seed smallest, secondSmallest, largest and secondLargest from the first two positions. For each later value, update the low pair and high pair independently. Equality can demote the old first occurrence into second. The new and old occurrences have different positions even if their payloads match.

Under the official positive bounds, the high pair alone would suffice. The implementation additionally keeps the low pair to support the separately stated signed extension. At exit, evaluate the two shifted endpoint products and return the greater. This remains constant state and one traversal after initialization.

## Complete Java implementation

```java
package atlas.arrays;

import java.util.Objects;

/** Distinct positions may hold equal values. Long helpers also accept signed course values. */
public final class RankedProductPractice {
  private RankedProductPractice() {}

  public static long byAllPairsLong(int[] nums) {
    requirePair(nums);
    long best = shiftedProduct(nums[0], nums[1]);
    for (int i = 0; i < nums.length; i++) {
      for (int j = i + 1; j < nums.length; j++) {
        long candidate = shiftedProduct(nums[i], nums[j]);
        if (candidate > best) best = candidate;
      }
    }
    return best;
  }

  public static long maxProductLong(int[] nums) {
    requirePair(nums);
    int lowest = Math.min(nums[0], nums[1]);
    int secondLowest = Math.max(nums[0], nums[1]);
    int highest = Math.max(nums[0], nums[1]);
    int secondHighest = Math.min(nums[0], nums[1]);
    for (int i = 2; i < nums.length; i++) {
      int value = nums[i];
      if (value <= lowest) {
        secondLowest = lowest;
        lowest = value;
      } else if (value < secondLowest) {
        secondLowest = value;
      }
      if (value >= highest) {
        secondHighest = highest;
        highest = value;
      } else if (value > secondHighest) {
        secondHighest = value;
      }
    }
    // Negative course values can make the lowest pair beat the highest pair.
    return Math.max(shiftedProduct(lowest, secondLowest), shiftedProduct(highest, secondHighest));
  }

  public static int byAllPairs(int[] nums) {
    return Math.toIntExact(byAllPairsLong(nums));
  }

  public static int maxProduct(int[] nums) {
    return Math.toIntExact(maxProductLong(nums));
  }

  private static long shiftedProduct(int first, int second) {
    return (first - 1L) * (second - 1L);
  }

  private static void requirePair(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    if (nums.length < 2) throw new IllegalArgumentException("two positions are required");
  }
}
```

This is the exact [compiled class](../04-arrays/src/main/java/atlas/arrays/RankedProductPractice.java). byAllPairsLong and maxProductLong return exact long course answers. byAllPairs and maxProduct are checked int adapters. The default actual judge entry is maxProduct.

## Detailed official dry run

![Diagram: maximum product of two elements in an array](diagrams/maximum-product-of-two-elements-in-an-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: 1, 5, 4, 5<br/>First two positions seed<br/>highest 5; second highest 1"] --> B["Read 4 at index 2<br/>highest 5; second highest 4"]
 B --> C["Read 5 at index 3<br/>highest 5; second highest 5<br/>Equal values, different positions"]
 C --> D["Choose indices 1 and 3<br/>Shift both values by one<br/>4 times 4 = 16"]
 style D fill:#e5f2ed,stroke:#347568
```

</details>

[Editable duplicate-occurrence trace](diagrams/maximum-product-of-two-elements-in-an-array.mmd). Input `[1,5,4,5]` has fives at indices one and three. After the first two positions, the high pair is five and one. Four replaces only second. The final five pushes the old five into second. The answer is four times four, or 16.

For `[3,4,5,2]`, the final high pair is five and four, giving `(5-1)*(4-1) = 12`. For the two-position `[3,7]`, initialization already holds the only possible pair and gives two times six, also 12.

## Why signed input changes the summary

![Diagram: signed pair needs both endpoints](diagrams/signed-pair-needs-both-endpoints.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Signed course input<br/>-10, -9, 5, 6"] --> B["Two largest: 6 and 5<br/>Shifted: 5 and 4<br/>Product 20"]
 B --> C["Two smallest: -10 and -9<br/>Shifted: -11 and -10<br/>Product 110"]
 C --> D["Maximum is 110<br/>Largest values alone fail<br/>outside the positive contract"]
 D --> E["Track both endpoint pairs<br/>Widen before subtraction<br/>Then compare the two products"]
 style D fill:#e5f2ed,stroke:#347568
```

</details>

[Editable signed-domain counterexample](diagrams/signed-pair-needs-both-endpoints.mmd). On `[-10,-9,5,6]`, the high pair gives 20, while the low pair gives 110. This does not contradict the official positive-domain proof. It shows why changing the domain requires new reasoning and state.

For `[0,2]`, the only shifted factors are -1 and one, so the result is -1. For `[1,MIN_VALUE]`, one factor is zero and the result is zero. Neither example belongs to the official positive bound in full, but both are useful checks of the documented extension.

## Correctness, arithmetic width and termination

The baseline checks every legal distinct-index pair exactly once in its nested loops. best starts as a legal pair's score and only improves to another legal score. Thus it is never an invented zero when all valid scores are negative. At loop exit every candidate has been considered, so best is the maximum. Both indices progress over finite ranges.

For tracking, initialization contains two actual occurrences. Assume the low and high pairs are the two smallest and largest occurrences of the processed prefix. A new value at or beyond the first rank replaces first and demotes its old occurrence. A value between the two replaces second. A worse value cannot enter that endpoint pair. Equality is allowed because the new position is different. Independent low and high updates preserve both invariants. The index advances to the fixed array length.

Subtracting the same one preserves sorted order. For two nonnegative shifted factors, the best pair uses the two largest. For two nonpositive factors, the best pair uses the two smallest, whose magnitudes are greatest. Opposite signs cannot beat an available nonnegative product. If the optimum is zero, a zero endpoint pair covers it. If every legal product is negative, there can only be two values of opposite signs; with three values, two would share a weak sign and produce a nonnegative pair. For two values, both endpoint candidates are that same only pair. Thus a maximum always occurs in one of the two endpoint pairs, including zeros and the two-element case.

A full-int value shifted by one lies between -2147483649 and 2147483646. Its absolute value is at most 2147483649. The absolute pair product is therefore at most 4611686022722355201, below Long.MAX_VALUE, 9223372036854775807. `(first - 1L)` performs long subtraction before multiplication. Casting only after `(first-1)*(second-1)` would be too late because int operations may already have overflowed. Ordinary Java integer multiplication does not throw on overflow. Math.toIntExact supplies the explicit final range check in the int adapters.

## Complexity and choosing an approach

The baseline loops inspect n(n-1)/2 pairs, so time is Theta(n^2) for growing valid input and auxiliary space is O(1). Initial best evaluation adds constant work. The tracker initializes two occurrences and processes n-2 later values with constant work each, so time is Theta(n) and auxiliary space is O(1). Every return is a scalar. There is no sorting copy or recursion stack.

This is a real quadratic-to-linear improvement, unlike fusing a fixed number of already-linear rank scans. The direct method remains useful as a simple independent implementation for small inputs. The official maximum length is 500, and the tests run every approach at that size. Much larger signed course fixtures run only the linear methods where stated.

## Edge cases and common mistakes

Test exactly two values, equal maxima at different positions, all ones, repeated 1000s, ascending/descending input and the official maximum length. For the signed extension also test two negative extremes, mixed signs, zero scores, a negative only-pair result and a score beyond int.

Do not use a distinct-second rule, multiply the same position twice, initialize best to zero for general signed input, retain only the high pair outside the positive domain, or widen after arithmetic. Do not use Integer.MIN_VALUE as a missing second rank; these methods seed from two guaranteed positions instead.

## Verification and actual Java judge mapping

[Tests](../04-arrays/src/test/java/atlas/arrays/RankedProductPracticeTest.java) check every official example and compare both long algorithms with an independent all-pairs BigInteger oracle. The oracle performs arbitrary-precision subtraction and multiplication, then the tests verify exact long results and whether checked int conversion must succeed or throw. The width check does not merely compare two potentially overflowing production formulas.

All four entry points run on all 19525 arrays of lengths two through six over `{-3,-1,0,1,3}`, 2000 seeded full-int arrays, 1000 seeded official-positive arrays and official maximum-length/value fixtures. Tests check unchanged input after successful results and expected checked-conversion failures. Exact int endpoint answers are accepted. A length-100000 signed fixture exercises only maxProductLong and the checked linear adapter. These are local checks, not an online accepted submission.

The actual Java judge entry is `public int maxProduct(int[] nums)` in Solution. Remove the package declaration, rename RankedProductPractice to Solution, remove its old private constructor, and remove static from the maxProduct entry. Keep Objects, the pair validator, shiftedProduct and maxProductLong because the entry uses them. Other static alternatives can remain. The default constructor must allow `new Solution()`. To submit the baseline, use byAllPairs as the one instance maxProduct entry without leaving a duplicate method signature. The complete course class is not an unchanged judge submission.

Run `mvn -pl 04-arrays -am test` from the repository root. The actual [demo](../04-arrays/src/main/java/atlas/arrays/SecondExtremaDemo.java) prints these lines:

```text
equal values at separate positions = 16
signed course pair = 110
negative pair answer = -1
wide course product = 4611686022722355201
```

## Revision and interview checks

Why can two equal fives both be chosen? Which domain assumption justifies the high pair alone? What counterexample needs the low pair? Why is zero an unsafe initial best for signed input? Where must widening happen? How do I prove long is large enough? Why does a checked int adapter still match every official answer?

[Source note](../04-arrays/notes/04-second-largest-smallest.md) | [Mapped guide](../patterns/multiple-variable-tracking.md) | [Third-rank practice](third-maximum-number.md) | [Arrays](../04-arrays/README.md) | [Repository root](../README.md)
