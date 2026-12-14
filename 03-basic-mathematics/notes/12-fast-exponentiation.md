# Fast Exponentiation

## Central idea

A large exponent does not require one multiplication per unit. Halve the remaining exponent and square the current factor. Its low bit tells me whether that factor belongs in the answer. The same algebra supports one-half recursion, provided the recursive answer is computed once and reused.

## Why this concept exists

Multiplying by the base a trillion times is not a practical way to answer a remainder query. Repeated squaring changes the number of steps from the exponent's value to its number of binary positions. It does not remove numeric limits. An exact integer power, an approximate double power and a power modulo m are different output contracts.

## Prerequisites

Understand [modular multiplication and normalisation](11-modular-arithmetic.md), integer quotient/remainder, the identity element, and [recursive work versus depth](../../patterns/recursion-tree-analysis.md). Negative double exponents use a reciprocal, so their base cannot be zero. Widen an int exponent before negating its signed minimum.

## Core explanation

### Binary Exponentiation

For a nonnegative exponent e, an even value 2k gives b^(2k)=(b^k)^2. An odd value 2k+1 needs one more multiplication by b. Iteration reads the same identity from the low bit: include the current factor when e is odd, divide e by two, and square the factor for the next bit. Start with the multiplicative identity.

For exact modular state, the loop invariant is that result times factor^remaining is congruent to the original power. Taking an odd factor preserves the invariant while removing its low bit. Squaring and halving preserve the remaining contribution. At remaining zero, result is the requested class. Each multiplication uses the already proved positive-int-modulus helper, not an unchecked product of arbitrary original longs.

### Divide and Conquer

Compute one half-power recursively, store it, square it, then multiply by the base for an odd exponent. This is the source's Divide and Conquer label in a powering context. Unlike merge sort, there are not two independent half-problems to solve. Calling the identical half recursively twice duplicates work and loses the logarithmic improvement. [The shared guide](../../patterns/divide-and-conquer-analysis.md) keeps both contexts and their different recurrences.

### Numeric contracts

The double methods accept finite bases and signed int exponents. Zero requires a positive exponent, following the practice problem's zero restriction. They widen the exponent to long, take the reciprocal for a negative exponent, and negate only that widened value. They may produce IEEE overflow, underflow or signed zero. Multiplication order affects rounding; this is not a promise to reproduce Math.pow bit for bit or to be correctly rounded for every input.

The modular methods instead accept any signed-long base, a nonnegative long exponent and a positive int modulus. The exponent-zero value is the empty product, 1 modulo m, even for base zero. For modulus one it is zero. Negative modular exponents are rejected; an ordinary floating reciprocal would not be a modular inverse. These deliberately different zero/exponent policies are not interchangeable.

## Visual explanation

![Diagram: 12 fast exponentiation](../diagrams/12-fast-exponentiation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["base 2<br/>exponent -3"] --> B["widen exponent<br/>magnitude 3"]
 B --> C["reciprocal base 0.5<br/>bits 11"]
 C --> D["take low bit<br/>result 0.5"]
 D --> E["square factor 0.25<br/>take next bit"]
 E --> F["result 0.125"]
```

</details>

[Editable source](../diagrams/12-fast-exponentiation.mmd).

## Step-by-step working

For 2^-3, first widen -3, replace the base with 0.5, and retain magnitude three. Its low bit is one, so result becomes 0.5. Halving leaves one and squaring gives factor 0.25. Taking the final bit makes result 0.125. The final unused square is skipped.

For Integer.MIN_VALUE, widening gives -2147483648L before negation. The positive magnitude 2147483648 fits long. Negating in int first would leave a negative value and break a loop that assumes a nonnegative exponent. The magnitude needs only 32 bit updates, not two billion multiplications.

## Brute-force approach

Multiply by the same normalized base e times. The actual modular baseline is:

```java
  public static int repeatedMod(long base, int exponent, int modulus) {
    if (exponent < 0 || exponent > MAX_LINEAR_EXPONENT)
      throw new IllegalArgumentException("linear baseline exponent outside cap");
    int factor = ModularArithmetic.normalize(base, modulus), result = 1 % modulus;
    for (int i = 0; i < exponent; i++) result = ModularArithmetic.multiply(result, factor, modulus);
    return result;
  }
```

[PowerBaselines.java](../src/main/java/atlas/math/PowerBaselines.java) also retains the double loop and the position-by-position digit-count baseline. These comparison methods explicitly cap linear work at 100000; that is a teaching runtime policy, not a limit of the fast APIs. Their time is O(e) fixed-width operations and auxiliary space is O(1). Floating results can differ slightly because the multiplication order differs.

## Improved approach

Consume exponent bits rather than exponent units. A positive e loses one binary position per division by two. The iterative version retains only a result, factor and remaining exponent. One-half recursion retains a logarithmic stack. Both perform logarithmically many fixed-width operations; the recursive version is not asymptotically faster than iteration.

The proof for double powers uses real-number algebra to explain the structure. Actual double operations round, so the exact modular invariant must not be advertised as an exact floating equality. Tests use exact integer cases where representable and explicit tolerances for approximate cases.

## Java implementation

```java
package atlas.math;

/** Binary powers with separate floating and exact modular contracts. */
public final class PowerPatterns {
  private PowerPatterns() {}

  public static double powIterative(double base, int exponent) {
    requireDoubleDomain(base, exponent);
    long remaining = exponent; // Widen before negating Integer.MIN_VALUE.
    if (remaining < 0) {
      base = 1.0 / base;
      remaining = -remaining;
    }
    double result = 1.0, factor = base;
    while (remaining != 0) {
      if ((remaining & 1) != 0) result *= factor;
      remaining /= 2;
      if (remaining != 0) factor *= factor;
    }
    return result;
  }

  public static double powRecursive(double base, int exponent) {
    requireDoubleDomain(base, exponent);
    long remaining = exponent;
    if (remaining < 0) {
      base = 1.0 / base;
      remaining = -remaining;
    }
    return doubleNonnegative(base, remaining);
  }

  private static double doubleNonnegative(double base, long exponent) {
    if (exponent == 0) return 1.0;
    double half = doubleNonnegative(base, exponent / 2);
    double square = half * half;
    return (exponent & 1) == 0 ? square : square * base;
  }

  public static int modIterative(long base, long exponent, int modulus) {
    if (exponent < 0) throw new IllegalArgumentException("nonnegative exponent required");
    int factor = ModularArithmetic.normalize(base, modulus);
    int result = 1 % modulus;
    long remaining = exponent;
    while (remaining != 0) {
      if ((remaining & 1) != 0) result = ModularArithmetic.multiply(result, factor, modulus);
      remaining /= 2;
      if (remaining != 0) factor = ModularArithmetic.multiply(factor, factor, modulus);
    }
    return result;
  }

  public static int modRecursive(long base, long exponent, int modulus) {
    if (exponent < 0) throw new IllegalArgumentException("nonnegative exponent required");
    int factor = ModularArithmetic.normalize(base, modulus);
    return modNonnegative(factor, exponent, modulus);
  }

  private static int modNonnegative(int base, long exponent, int modulus) {
    if (exponent == 0) return 1 % modulus;
    int half = modNonnegative(base, exponent / 2, modulus);
    int square = ModularArithmetic.multiply(half, half, modulus);
    return (exponent & 1) == 0 ? square : ModularArithmetic.multiply(square, base, modulus);
  }

  private static void requireDoubleDomain(double base, int exponent) {
    if (!Double.isFinite(base) || (base == 0.0 && exponent <= 0))
      throw new IllegalArgumentException("finite base; zero requires a positive exponent");
  }
}
```

This is the complete [PowerPatterns.java](../src/main/java/atlas/math/PowerPatterns.java). Keep [ModularArithmetic.java](../src/main/java/atlas/math/ModularArithmetic.java) for bounded residue operations. Run `mvn -pl 03-basic-mathematics -am test`. The separate [demo](../src/main/java/atlas/math/PowerPatternsDemo.java) prints the worked examples.

## Detailed dry run

For 3^13 modulo 17, let e be the remaining exponent, f the factor at loop entry, and r the accumulated result. The table records r before and after taking that bit.

| e | f | r before | r after |
|---|---|---|---|
|13|3|1|3|
|6|9|3|3|
|3|13|3|5|
|1|16|5|12|

The next factor is the preceding factor squared modulo 17. For example, 9 squared gives residue 13, and 13 squared gives 16. The loop finishes at exponent zero with result 12. Recursive half-powers follow different retained states: residues at exponents 0, 1, 3, 6 and 13 are 1, 3, 10, 15 and 12. Both routes compute the same answer without requiring their intermediate variables to match.

## Complexity analysis

For a growing exponent e, both fast variants use O(log(e+1)) fixed-width operations, including a constant base case at zero. Iteration uses O(1) auxiliary space; recursion retains O(log(e+1)) helper frames. A nonnegative long exponent has at most 63 binary positions and at most 64 helper calls on its active chain. A widened int magnitude has at most 32 positions and 33 helper calls. Public wrappers add only a fixed number of frames.

These counts rely on bounded primitive operations. An arbitrary-precision exact power has growing operands and output, so its bit cost is not justified by counting multiplications alone. A small final residue does not make an unsafe intermediate product valid.

## Problem-solving patterns

### Binary Exponentiation

Look for a huge repeated power or repeated associative operation with an identity. Keep only the state required by the output, such as a residue. The generic algebra does not authorize arbitrary overflow-prone primitive operations. [Detailed guide](../../patterns/binary-exponentiation.md).

### Divide and Conquer

Find a smaller answer that can be reused in the combine step. Count distinct recursive calls, not just recursion depth. Storing one half-power is the key difference from duplicated recursive calls. [Detailed contextual guide](../../patterns/divide-and-conquer-analysis.md).

## Edge cases

Check exponent zero, modulus one, base zero, negative bases, odd/even sign changes, Integer.MIN_VALUE, Long.MAX_VALUE exponents and invalid moduli. Double zero with a nonpositive exponent is rejected. Modular zero to exponent zero uses the stated empty-product convention. Finite double inputs can still overflow or underflow. The linear baseline rejects huge exponents rather than pretending it is suitable for them.

## Common mistakes

Do not negate a minimum int before widening, use integer division for a floating reciprocal, square an unrestricted long before reducing, compute the same recursive half twice, or claim constant recursive stack space. Do not infer exact real-number equality from rounded double operations. Do not replace a modular inverse with 1/base. A pattern that counts outputs also cannot produce all required strings for free.

## Practice problems

### Medium

- [Pow(x, n)](../../problem-sets/powx-n.md), LeetCode 50. Negative exponents, a widened magnitude, iterative squaring and one-half recursion under a floating contract.
- [Count Good Numbers](../../problem-sets/count-good-numbers.md), LeetCode 1922. Independent digit choices produce two large modular powers; leading zeroes are allowed.

## Revision notes

State the numeric contract first. Use the identity at zero, consume one exponent bit per step and reuse one recursive half. Widen before negating a signed minimum. Prove the multiplication width separately from the exponent reduction. Iteration and recursion share the algebra but retain different state.

## Interview questions

Why does the low bit select the current factor? What invariant survives squaring and halving? Why do duplicated recursive halves restore linear work? How many helper frames can a long exponent need? Why are negative floating and modular exponents different? Why can two correct floating implementations round differently?

## Related concepts

[Modular Arithmetic](11-modular-arithmetic.md) | [Iterative versus recursive powers](../../comparisons/iterative-vs-recursive-binary-power.md) | [Recursion cost](../../patterns/recursion-tree-analysis.md)

Checked references | [Topic index](../README.md) | [Repository root](../../README.md)
