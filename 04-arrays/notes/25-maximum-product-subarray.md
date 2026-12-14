# Maximum Product Subarray

I cannot turn maximum-sum Kadane into a product algorithm by changing `+` to `*`. A negative value reverses the order of the products I have kept. The smallest product ending at the previous position can become the largest product at this position.

For `[-2, 3, -4]`, the best product ending at `3` is `3`, but the smallest is `-6`. The next `-4` turns that `-6` into `24`. Keeping only `3` loses the answer.

This source row maps to **Running Maximum and Minimum**. That means products of contiguous, nonempty subarrays ending at one position. It does not mean the largest and smallest individual array elements.

## What the method needs

The input is an `int[]`. The general implementation reads it without sorting or changing it, rejects null, and rejects an empty array because there is no nonempty answer. A singleton answers with its own value, including a negative value or zero.

`maximum` returns an exact `BigInteger` product and a half-open witness `[from, toExclusive)`. Equal products choose the earliest starting position, then the earliest ending position. The quadratic baseline has the same contract. `prefixSuffix` returns only the exact value. `maximumCheckedLong` uses fixed-width arithmetic and throws if either ending-state extension exceeds `long`, even if the final maximum could fit.

Before this note, read [maximum subarray sum](12-maximum-subarray-sum.md) for the difference between an ending state and the best result seen, and [product except self](18-product-except-self.md) for multiplication around zeros. Neither earlier algorithm directly solves this problem.

## Start with every interval

For each starting index, start a product at one. Extend the ending index one position at a time, multiply the new element, and compare that interval with the best answer. Every nonempty interval has exactly one start and one end, so every candidate appears.

The one here is an internal multiplication identity. It is never itself submitted as an empty-subarray answer. The answer starts from the first input value.

There are `n(n+1)/2` intervals, so this baseline performs Theta(n²) product updates. It uses a constant number of live integer objects and interval records, but exact products can require many bits. Calling it constant-byte storage would be wrong.

A slower independent test oracle multiplies each interval from scratch. That is deliberately cubic in arithmetic operations. It avoids checking the fast method with a copy of the same recurrence.

## The two ending states

After index `i`, let `high` be the largest product of any nonempty subarray ending exactly at `i`. Let `low` be the smallest such product. `best` is the best product anywhere in the prefix through `i`.

A subarray ending at the next index either starts there or extends a subarray that ended one position earlier. For current value `x`, the candidates for both extrema are:

1. `x`, starting a new subarray;
2. `oldHigh * x`;
3. `oldLow * x`.

The new high is their maximum. The new low is their minimum. Compute both extensions from the old states before assigning either new state.

If `x` is positive, multiplication preserves order. If it is negative, multiplication reverses order. If it is zero, every extension becomes zero. These cases explain why the two extremes are sufficient for the value.

The smallest product is not a mistake waiting to be removed. It is a candidate for a future maximum. The two states also do not represent two windows I can slide independently. Each state represents the result of considering every possible start for the current endpoint.

## State diagram

![Diagram: 25 maximum product subarray](../diagrams/25-maximum-product-subarray.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Old ending high and low"] --> B["Read x, save both extensions"]
 B --> C["Candidates: x, oldHigh times x, oldLow times x"]
 C --> D["New high is maximum; new low is minimum"]
 D --> E["At zero: both witnesses start at 0"]
 E --> F["Compare new high with global best"]
```

</details>

The diagram source is kept separately. Its candidates must use the previous endpoint's states, not a maximum that has already included the current value.

## A complete dry run

Use `[-2, 3, -4, 0, -1]`.

The candidates are listed separately so each state is easy to read on a narrow screen.

| i | x | Candidate products |
|---:|---:|---|
|0|-2|first singleton|
|1|3|3, -6, -6|
|2|-4|-4, -12, 24|
|3|0|0, 0, 0|
|4|-1|-1, 0, 0|

| i | High | Low | Best |
|---:|---:|---:|---:|
|0|-2|-2|-2|
|1|3|-6|3|
|2|24|-12|24|
|3|0|0|24|
|4|0|-1|24|

At index 2, `low=-6` from `[0,2)` becomes the winning product 24 from `[0,3)`. At index 3, zero ends every nonzero running product. It does not erase the best answer 24 found earlier. At index 4, starting at `-1` gives the smallest ending product, while extending a zero-containing interval gives the largest ending product 0.

The demo prints:

```text
maximum=24 range=[0,3)
prefix-suffix=24
checked-long=24
positive-length=3
any-three=500
```

## Why witness ties need special care at zero

For values alone, both new ending states at zero are simply zero. For the chosen witness rule, the earliest interval ending there starts at index 0, even when a prefix beginning there was neither the previous maximum nor the previous minimum.

That is why the implementation explicitly assigns the zero-ending witness `[0,i+1)`. Every interval ending at this zero has product 0, so that range is valid and has the earliest start. The global comparison still keeps an earlier end if an equal best answer was found before.

For nonzero `x`, multiplication is strictly order-preserving or strictly order-reversing. An ending interval can reach an extreme only from an old extreme or by starting at the current element. Equal old extremes retain their earliest starts, so extending them preserves the tie rule. This proves the extra witness information stays sufficient.

For `[-2,0,-1]`, a value-only problem answers 0. This library returns the witness `[0,2)`, not `[1,2)`, because both products are zero and index 0 is earlier. That tie preference is a library choice, not an extra requirement from the official value-only problem.

## Correctness

At index 0, the only nonempty interval is the singleton, so high, low and best are correct.

Assume high and low describe all ending intervals at index `i -1`. Every interval ending at `i` is a singleton or an extension of one of those intervals. For fixed nonzero `x`, multiplication is monotone or reverse-monotone, so no interior old product can beat both old extremes. Taking the maximum and minimum of the three candidates gives the exact new ending values. For zero, all ending products are zero. The witness rule is handled as described above.

Every interval in the prefix either ends at `i` or was entirely inside the previous prefix. Comparing the new high with the previous best therefore gives the best interval in the new prefix. The loop processes all endpoints, so the final best is the answer.

## Runnable Java

The implementation lives in its own Java source file, not only in this note. It includes the baseline, exact running states, integer prefix/suffix contrast, checked fixed-width variant and the shared witness contract.

```java
package atlas.arrays;

import java.math.BigInteger;
import java.util.Objects;

/** Nonempty contiguous products. Input arrays are read only. */
public final class ProductSegments {
  private ProductSegments() {}

  public record Segment(BigInteger product, int from, int toExclusive) {
    public Segment {
      Objects.requireNonNull(product, "product");
      if (from < 0 || toExclusive <= from) throw new IllegalArgumentException("empty range");
    }
  }

  /** Exact arithmetic. Ties use the earliest start, then the earliest end. */
  public static Segment maximum(int[] values) {
    requireNonempty(values);
    Segment high = new Segment(BigInteger.valueOf(values[0]), 0, 1);
    Segment low = high;
    Segment best = high;
    for (int i = 1; i < values.length; i++) {
      BigInteger value = BigInteger.valueOf(values[i]);
      if (values[i] == 0) {
        // Every ending product is zero. Its earliest witness starts at index zero.
        high = new Segment(BigInteger.ZERO, 0, i + 1);
        low = high;
        best = larger(best, high);
        continue;
      }
      Segment alone = new Segment(value, i, i + 1);
      // Both extensions use the previous endpoint's states.
      Segment fromHigh = new Segment(high.product().multiply(value), high.from(), i + 1);
      Segment fromLow = new Segment(low.product().multiply(value), low.from(), i + 1);
      high = larger(alone, larger(fromHigh, fromLow));
      low = smaller(alone, smaller(fromHigh, fromLow));
      best = larger(best, high);
    }
    return best;
  }

  /** Independent quadratic baseline, retaining every start position. */
  public static Segment bruteForce(int[] values) {
    requireNonempty(values);
    Segment best = new Segment(BigInteger.valueOf(values[0]), 0, 1);
    for (int start = 0; start < values.length; start++) {
      BigInteger product = BigInteger.ONE;
      for (int end = start; end < values.length; end++) {
        product = product.multiply(BigInteger.valueOf(values[end]));
        best = larger(best, new Segment(product, start, end + 1));
      }
    }
    return best;
  }

  /** Integer-domain contrast: scan prefixes and suffixes of each zero-free block. */
  public static BigInteger prefixSuffix(int[] values) {
    requireNonempty(values);
    BigInteger prefix = BigInteger.ONE;
    BigInteger suffix = BigInteger.ONE;
    BigInteger best = BigInteger.valueOf(values[0]);
    for (int i = 0; i < values.length; i++) {
      if (prefix.signum() == 0) prefix = BigInteger.ONE;
      if (suffix.signum() == 0) suffix = BigInteger.ONE;
      prefix = prefix.multiply(BigInteger.valueOf(values[i]));
      suffix = suffix.multiply(BigInteger.valueOf(values[values.length - 1 - i]));
      best = best.max(prefix).max(suffix);
    }
    return best;
  }

  /**
   * Fixed-width alternative. Throws if either ending-state extension overflows long, even when the
   * final maximum would fit. This is not an arbitrary-int-array solver.
   */
  public static long maximumCheckedLong(int[] values) {
    requireNonempty(values);
    long high = values[0];
    long low = high;
    long best = high;
    for (int i = 1; i < values.length; i++) {
      long value = values[i];
      long extendHigh = Math.multiplyExact(high, value);
      long extendLow = Math.multiplyExact(low, value);
      high = Math.max(value, Math.max(extendHigh, extendLow));
      low = Math.min(value, Math.min(extendHigh, extendLow));
      best = Math.max(best, high);
    }
    return best;
  }

  private static Segment larger(Segment a, Segment b) {
    int comparison = a.product().compareTo(b.product());
    return comparison > 0 || (comparison == 0 && earlier(a, b)) ? a : b;
  }

  private static Segment smaller(Segment a, Segment b) {
    int comparison = a.product().compareTo(b.product());
    return comparison < 0 || (comparison == 0 && earlier(a, b)) ? a : b;
  }

  private static boolean earlier(Segment a, Segment b) {
    return a.from() < b.from() || (a.from() == b.from() && a.toExclusive() <= b.toExclusive());
  }

  private static void requireNonempty(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length == 0) throw new IllegalArgumentException("nonempty array required");
  }
}
```

The comparison helpers order by product first and by the documented witness rule only on equality. `BigInteger` is immutable. Saving an old product reference therefore does not risk later mutation.

## What the costs mean

The running-state loop processes every element once and performs a constant number of multiplications, comparisons and record constructions per element. It uses O(n) arithmetic operations in best and worst cases. It retains only a constant number of states at a time. It does not retain an array of all DP results.

Those statements do not make arbitrary-precision arithmetic constant-time or constant-byte. If each input has at most `b` bits and there are `n` elements, an intermediate product can need O(nb) bits. Comparisons and multiplying by the next input have costs that depend on those bit lengths. A simple upper bound for live numeric storage is O(nb) bits, plus the constant number of indices and records. The output itself may require that many bits. The total allocation over the whole run is also not constant.

Under a fixed-width contract where all required products fit a word, the running method is Theta(n) time and O(1) auxiliary words. The checked-long method has that model and stops with an exception instead of silently wrapping when its contract fails.

The quadratic baseline uses Theta(n²) arithmetic operations. The integer prefix/suffix comparison uses O(n) arithmetic operations and a constant number of live values, with the same bit-cost caveat for exact arithmetic.

## Current official bounds versus the general library

The current [Maximum Product Subarray statement](https://leetcode.com/problems/maximum-product-subarray/) guarantees that the product of **any subarray** fits in a signed 32-bit integer. This is stronger than saying only the final answer fits. The local ordinary-instance adapter uses the checked-long method and checked conversion to `int`. Both ending states and their extensions are actual subarray products, so the current guarantee covers them.

Older discussions quote weaker prefix/suffix wording or report enormous negative intermediate products. Those discussions are useful warnings for general code, but they do not override the current statement. The exact library handles arbitrary `int` values without relying on the judge promise. The checked-long comparison deliberately rejects inputs whose required state products exceed its range.

A wider primitive type is not a proof of safety for arbitrary-length arrays. Replacing products with modulo values destroys their ordering. Using `double` can lose integer precision. Neither change is an exact substitute for the chosen contract.

## Alternatives and their limits

### Integer prefix and suffix scans

Split conceptually at zeros. In a zero-free integer block, each magnitude is at least 1. If the block has an even count of negatives, its full product is positive and cannot be improved by deleting factors with magnitude at least 1. If the negative count is odd, a positive candidate removes the prefix through the first negative or the suffix beginning at the last negative. A singleton negative block needs its singleton answer, not an empty product 1.

Scanning every prefix and suffix of each block covers these candidates. Include zero itself before restarting the running product at one. The implementation returns the value only; it does not promise the running-state witness tie rule.

This argument does not extend unchanged to fractions. For `[0.5,4,0.5]`, the best interior value is 4, while every full prefix or suffix product is at most 2. The general sign-aware recurrence still works mathematically with exact real arithmetic, but this Java API accepts integers and does not promise a floating-point implementation.

### Maximum-sum Kadane

Adding a negative number never reverses the ordering between two candidate sums. Multiplying by a negative does. That is the reason one ending maximum works for sums while products need both extrema. Resetting every negative product loses `[-2,3,-4]`.

### Positive-product length

When the objective is length rather than magnitude, computing huge products is unnecessary. Keep the longest positive-ending and negative-ending lengths. A negative swaps their roles, with zero-length meaning no such interval. Zero clears both. This is a related two-state DP with different state values and a different return contract.

### Any three numbers

Choosing any three indices is not a contiguous-subarray problem. The candidates are the three largest values or the largest value with the two smallest values. Keep five extrema, including multiplicity. Do not sort the original array or reuse the subarray recurrence for this question.

## Mistakes to catch

- Seeding the best answer with 0 or 1 permits an answer that may not exist. A singleton `[-3]` must return -3.
- Computing new low from new high uses the current element twice. Save both old extensions first.
- Discarding the negative state loses products that become positive later.
- Returning the final high misses a better interval ending earlier.
- Saying zero means the whole answer is zero misses earlier and later positive intervals.
- Sorting destroys adjacency. Three-number selection and contiguous products have different contracts.
- Claiming O(1) bytes for `BigInteger` states confuses object count with numeric storage.
- Carrying a historical problem constraint into the current adapter can create a false overflow claim.
- Treating a locally executed official example as an online accepted submission overstates the check.

## Practice and revision

Use the separate practice guide for Easy 628 and Medium 152/1567, increasing hints, original explanations and exact ordinary-instance adapters. No Hard reference is added merely to fill a heading.

For revision, explain what each ending state means before writing the recurrence. Trace one negative flip, one zero and a singleton negative. Then state the input arithmetic guarantee. Only after that should the complexity label be chosen.

## Interview questions

**Why keep the minimum?** A negative multiplier can turn it into the next maximum. It is the minimum ending product, not the smallest element.

**Why include the current value alone?** The best interval may start here rather than extend a previous interval.

**Can I update high first?** Only if low still uses saved old states. The explicit candidate form makes this dependency visible.

**Can the answer fit but a state overflow?** Under a general final-answer-only promise, yes. Under the current 152 any-subarray guarantee, every ending-state product is covered. Separate those contracts.

**Why special-case zero in the witness version?** Value extrema alone need no special reset, but the earliest-start tie rule must consider every zero-ending interval, including earlier starts not retained as old extrema.

**Does the integer prefix/suffix method solve real-valued inputs?** No. Magnitudes below 1 can make an interior interval better than all block prefixes and suffixes.

**Is the input changed?** No. The API returns a value and indices, not a sorted or compacted array.

[Pattern](../../patterns/running-product-extrema.md) · [Comparison](../../comparisons/product-extrema-vs-sum-and-prefix.md) · [Worked trace](../../worked-examples/product-sign-and-zero-trace.md) · [Practice](../../problem-sets/product-state-contracts.md) · [Arrays](../README.md) · [Repository](../../README.md)
