# LCM

## Central idea

The least common multiple is the smallest positive value divisible by both positive inputs. If the inputs share a factor, their product counts that shared part twice. Dividing out the GCD removes the duplicate contribution: lcm(a, b)=(a/gcd(a, b))*b for positive magnitudes.

## Why this concept exists

LCM answers when integer periods meet again and gives a shared denominator for fractions. Searching successive multiples works for tiny inputs, but the GCD-based formula avoids walking through a potentially large answer range. The formula still needs an explicit policy for signs, zero and result width.

## Prerequisites

Read [GCD](07-gcd.md) and [Factors & Divisors](06-factors-and-divisors.md). Understand that an int input does not force an int answer, and that evaluating a multiplication before a division can overflow even when the final mathematical value would fit.

## Core explanation

### GCD-Based Formula

Let g=gcd(a, b), a=g*x and b=g*y with positive a, b. The reduced x and y are coprime. Any common multiple must contain both reduced parts plus the shared g. Therefore the smallest one is g*x*y, which equals (a/g)*b. In prime-exponent language, the product adds both exponents, while removing the GCD subtracts their minimum and leaves their maximum, the exponent required by an LCM.

For 12 and 18, g=6. Dividing 12 by 6 gives 2; multiplying 2 by 18 gives 36. That value is divisible by 12 and 18. A smaller positive common multiple would be missing part of one input's required factorisation, so 36 is minimal. The formula is a proof-backed reduction, not a guess from the example.

Normalize both signs before computing the nonnegative result. The library returns 0 when either input is 0, including the pair (0,0). This is an explicit conventional extension; it should not be explained as a positive common multiple of zero. The early zero branch also prevents dividing by gcd(0,0)=0.

Widen signed int to long before abs. Their magnitudes are at most 2^31. Even the loose product bound 2^62 fits signed long, so the divided product also fits. Math.multiplyExact remains a clear checked operation and protects the implementation if a future contract changes. This proof is specific to int inputs; two arbitrary long values can have an LCM beyond long.

## Visual explanation

![Diagram: 08 lcm](../diagrams/08-lcm.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["periods 12 and 18"] --> B["gcd = 6<br/>shared factor counted once"]
 B --> C["divide first<br/>12 / 6 = 2"]
 C --> D["multiply<br/>2 * 18 = 36"]
 D --> E["36 is the first<br/>positive common multiple"]
```

</details>

[Editable source](../diagrams/08-lcm.mmd).

## Step-by-step working

For (-21,6), normalise to 21 and 6. Euclid returns 3. Divide 21 by 3 to get 7, then multiply 7 by 6 to get 42. Both original magnitudes divide 42, and the sign convention keeps the result nonnegative. For (0,6), return 0 before calling the divided-product formula.

## Brute-force approach

For positive inputs, start from the larger value and inspect its multiples until one is divisible by the smaller. This is correct because every common multiple belongs to that sequence. It can need O(min(a, b)) candidates, plus potentially overflowing repeated additions. The arithmetic width and finite-loop bound must be justified; a demonstration that works for small values is not a safe full-int implementation.

The complete tested straight-scan baseline is [NumberTheoryBaselines.java](../src/main/java/atlas/math/NumberTheoryBaselines.java). It is for small-input comparison, not large-range performance. Its methods keep the documented sign/zero domain of the corresponding operation; positive-only divisor and factorisation methods need the class's requirePositive helper.

```java
  public static long lcm(int first, int second) {
    if (first == 0 || second == 0) return 0;
    long a = Math.abs((long) first), b = Math.abs((long) second);
    long step = Math.max(a, b), other = Math.min(a, b);
    // The product is a common multiple and is at most 2^62 for signed-int inputs.
    long upper = a * b;
    for (long multiple = step; multiple <= upper; multiple += step)
      if (multiple % other == 0) return multiple;
    throw new AssertionError("positive input product must be a common multiple");
  }
```

## Improved approach

Compute the GCD once, divide one magnitude by it, then multiply by the other. That replaces answer-range enumeration with logarithmic remainder work. Dividing before multiplying is a generally useful numeric habit even though this library's widened int-domain product already has a long range proof. It should not be advertised as a universal cure for overflow: the final answer itself must fit.

## Java implementation

```java
  public static long lcm(int first, int second) {
    if (first == 0 || second == 0) return 0;
    long a = Math.abs((long) first), b = Math.abs((long) second);
    return Math.multiplyExact(a / gcdEuclid(first, second), b);
  }
```

Keep the complete [NumberTheoryPatterns.java](../src/main/java/atlas/math/NumberTheoryPatterns.java), including gcdEuclid. Run `mvn -pl 03-basic-mathematics -am test`. The method returns long. The [Smallest Even Multiple adapter](../../problem-sets/smallest-even-multiple.md) has an int result to match that judge and deliberately throws if a broader positive input's result cannot fit int.

## Detailed dry run

For 12 and 18, the GCD states are(12,18),(18,12),(12,6),(6,0). The result g=6 is used as a divisor, not as the LCM itself. The arithmetic states are a=12, b=18, a/g=2, result=36. A direct product would be 216, a common multiple but not the least one.

## Complexity analysis

For positive inputs with minimum magnitude m, the GCD takes O(log(m+1)) remainder operations. Sign normalisation, the division and multiplication take constant fixed-width work. The iterative implementation uses O(1) auxiliary space. Any zero input returns in constant time. A BigInteger generalisation needs a bit-cost and result-size analysis rather than borrowing these word-arithmetic bounds.

## Problem-solving patterns

### GCD-Based Formula

Recognise a least-common-multiple or meeting-period question, then check positive/zero semantics and width before applying the identity. [Detailed guide](../../patterns/gcd-based-lcm.md). A GCD alone answers shared divisibility, not the first shared multiple; selecting the wrong output can produce a plausible but unrelated number.

## Edge cases

Equal magnitudes return that magnitude, coprimes produce their product, and a divisor-multiple pair returns the larger magnitude. Negative signs are normalised. Zero gives 0. Signed minima are widened before abs. The pair (Integer.MIN_VALUE, Integer.MAX_VALUE) is tested against a BigInteger oracle; the result fits long even though it is far beyond int.

## Common mistakes

Do not compute an int product before casting, divide after an overflowing product, omit the zero branch, or assume positive inputs imply an int result. Do not use the GCD as the answer to a period-coincidence question. A divide-first expression can still overflow for a broader long-input contract.

## Practice problems

### Easy

- [Smallest Even Multiple](../../problem-sets/smallest-even-multiple.md), LeetCode 2413. The required result is lcm(n,2). The current official domain 1<=n<=150 guarantees an int result. The explanation also derives the simpler parity branch and compares it with the reusable GCD route.

## Revision notes

Set the zero/sign contract, compute GCD, divide before multiplying, and prove the result width. The smallest common multiple and the largest common divisor are different outputs linked by a carefully scoped identity.

## Interview questions

Why does removing the GCD leave the right prime exponents? Why is the zero branch before division? What does widening before abs prevent? Can divide-first still overflow? How would a long-input API report an unrepresentable answer?

## Related concepts

[GCD](07-gcd.md) | [Prime Factorisation](09-prime-factorisation.md) | [Checked arithmetic](../../patterns/checked-arithmetic.md)

Checked references | [Topic index](../README.md) | [Repository root](../../README.md)
