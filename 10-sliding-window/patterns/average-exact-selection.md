# Exact selection, approximate display and integer output are different contracts

[Chapter](../README.md) | [Repository](../../README.md)

## Keep the mathematical fraction

The exact mean of an integer window is its integer sum divided by its positive length. The core stores both quantities in MeanRange instead of replacing them with a double. This fraction is not normalized; 12/3 and 4/1 represent the same number, but only the first retains the actual window length. Selection within one fixed width compares only the exact long numerators.

A double can be a useful output without being exact. Java widening from long to double may lose low bits. Even if the integer converts exactly, a fraction such as 13/3 has no finite binary representation. The asDouble method therefore promises approximate display, not an exact rational object or a rounded decimal string. Printing a decimal does not change what selected the winner.

## Why long is enough here

An int array has at most Integer.MAX_VALUE entries. Each int has magnitude at most 2^31. The absolute sum is at most (2^31 - 1) * 2^31, which is below 2^62 and safely inside long. This bound also covers every prefix and every partial contiguous sum encountered while removing before adding. The difference of the two actual prefixes denotes a bounded contiguous sum, not an arbitrary subtraction of unrelated long values.

The bound is for int arrays, not long arrays or an unbounded stream. Changing the value type changes the proof. It also does not make int subtraction safe. With an incoming Integer.MAX_VALUE and outgoing Integer.MIN_VALUE, their int difference overflows. Use separate operations on the long sum, or widen an operand before forming a difference.

## One conversion for 643

The official Easy 643 domain has at most 100,000 items with absolute value at most 10,000. Its absolute sum is at most 1,000,000,000. The integer sum converts exactly to double, followed by rounded division by k. The native return type is double and the official acceptance text permits calculation error less than 10^-5. The existing [native solution](../native/average-643/Solution.java) already follows this contract and is reused unchanged.

In Java, (double) (sum / k) first performs integer division and loses the fraction. The later cast cannot restore it. By contrast, (double) sum / k performs floating division. Repeating independent divisions of exact window sums is unnecessary, but it does not by itself accumulate running error. Updating a floating running average by repeated fractional additions and subtractions is a different algorithm and can accumulate rounding error. Keep those claims separate.

## Thresholds do not need division

For positive k, exact mean >= integer threshold is equivalent to sum >= k * threshold, including negative means in the signed core extension. Form the product as (long) k * threshold, not an int product cast afterward. This counts every qualifying window without rounding a fraction. It is the model in the unchanged [1343 solution](../solutions/average-threshold-1343.md).

Integer truncation before a signed threshold test is not generally equivalent. A mean of -3/2 is below -1, but Java truncates -3/2 to -1. Use the exact inequality even when a particular judge's positive-only domain would conceal that mistake.

## Centered outputs intentionally discard fractions

Medium 2090 requires integer division of each complete odd-width window, not a double optimum. Java truncates toward zero. In the official nonnegative domain this agrees with floor. In the broader signed helper, -5/3 becomes -1 rather than -2. Its -1 missing marker can also be a valid signed result, so infer validity from the center and radius, not from the number alone.

Build width as 2L * radius + 1 before checking whether it fits. A radius near Integer.MAX_VALUE must return missing windows, not wrap into a small or negative width. Once it fits an int-length input, narrowing the positive width is safe. Any average lies between its minimum and maximum items; after integer division the signed mean remains representable as int. See the [new 2090 explanation](../solutions/radius-average-2090.md) for center indexing and the independent direct-sum checks.

## Visual explanation

![Diagram: Exact selection, approximate display and integer output are different contracts](../diagrams/average-exact-selection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Compare exact long sums
for one positive fixed width] --> B[Keep original range
sum and length]
 B --> C[Double display may round
selection stays exact]
 C --> D[For a threshold count
compare sum to long product]
 D --> E[For centered integer output
truncate toward zero]
 E --> F[Signed negative one can be valid
check geometry for missing]
```

</details>
