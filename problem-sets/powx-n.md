# Pow(x, n)

Medium. LeetCode 50. [Verified official problem](https://leetcode.com/problems/powx-n/).

## Contract

Compute x raised to the integer exponent n and return a double. The official base lies strictly between -100 and 100, n spans the signed int range, and either x is nonzero or n is positive. The statement bounds the resulting mathematical power between -10000 and 10000. The course helper accepts a broader finite-base range but keeps the same zero restriction; it does not add a claimed exact-floating guarantee.

## Pattern recognition

The exponent can have magnitude over two billion, while its binary representation has at most 32 positions after widening. Repeating a multiply per unit is the wrong scale. Reuse a half-power or consume its exponent bits. A negative exponent changes the base to its reciprocal and leaves a nonnegative magnitude problem.

## Straightforward baseline

For a small magnitude, repeatedly multiply by x, or by 1.0/x for a negative n. [PowerBaselines.repeatedDouble](../03-basic-mathematics/src/main/java/atlas/math/PowerBaselines.java) is runnable and explicitly caps that linear loop at 100000 operations. Its O(abs(n)) time is useful for small comparisons, not the full judge domain. It uses O(1) auxiliary space. Its multiplication order can round differently from squaring.

## Hints in increasing detail

1. Separate the sign of the exponent from its magnitude. Zero cannot have a negative exponent here.
2. Widen n to long before negating it. The positive magnitude of Integer.MIN_VALUE is not representable in int.
3. For each low bit, multiply the current factor into the result only when that bit is one. Halve the exponent and square the factor.

## Original solution and correctness

For negative n, the real-number identity x^n=(1/x)^(-n) is valid because x is nonzero. The widened magnitude is nonnegative, including the minimum int. For a nonnegative exponent, start with result one. The low-bit rule moves one factor into result for an odd exponent. Squaring the factor and halving the remaining exponent preserve the mathematical contribution of the unprocessed bits. At zero, the remaining contribution is one, leaving the requested power.

That algebra proves the algorithmic structure over real numbers. A Java double operation rounds, so the implementation is an approximation and may not equal Math.pow bit for bit. This is distinct from the exact congruence proof used by the modular API. Tests explicitly separate representable exact examples, approximate comparisons and broader IEEE overflow/underflow cases.

## Runnable Java implementation

```java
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
```

Exact source: [PowerPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/PowerPatterns.java). Keep its requireDoubleDomain helper, which rejects nonfinite bases and zero with a nonpositive exponent. Run `mvn -pl 03-basic-mathematics -am test`. A judge submission uses the required Solution/myPow wrapper and includes the helper logic; it cannot import this private repository package. No personal solve or submission claim is made.

## Detailed dry run

For official x=2, n=-2, the widened exponent is -2, then the reciprocal base is 0.5 and the magnitude is two. Start with result one. The first bit is zero, so leave result unchanged. Halve to one and square the factor to 0.25. The final bit is one, so result becomes 0.25. Halve to zero and stop without another square.

For x=2, n=10, bits 1010 select powers two and eight, giving 1024. For x=2.1, n=3, the mathematical answer is 9.261; ordinary binary floating representation makes a tolerance-based comparison appropriate. For n=Integer.MIN_VALUE, widening before negation produces magnitude 2147483648 rather than another negative int.

## Decision diagram

![Diagram: powx n](diagrams/powx-n.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["x=2; n=-2"] --> B["reciprocal 0.5<br/>magnitude 2 in long"]
 B --> C["low bit 0<br/>result stays 1"]
 C --> D["halve to 1<br/>square factor to 0.25"]
 D --> E["low bit 1<br/>result 0.25"]
```

</details>

[Editable source](diagrams/powx-n.mmd).

## Complexity and alternatives

There are O(log(abs(n)+1)) fixed-width operations and O(1) auxiliary space. The mathematical absolute value in that expression is not an instruction to call abs on an int minimum. The code widens first. For this signed-int API, at most 32 iterations are needed.

[One-half recursion](../comparisons/iterative-vs-recursive-binary-power.md) has the same time order and a logarithmic active stack, at most 33 helper frames for the widened int magnitude. Computing the same half twice changes the total work to linear in the exponent even though the depth remains logarithmic. Iteration avoids those frames; it does not remove floating rounding.

## Boundary checks and mistakes

Tests cover all three official examples, exponent zero with nonzero bases, negative exponents, odd/even signs, signed zero, the minimum int, exact small integer powers, 3000 seeded approximate cases, a near-one base with the minimum exponent, broader IEEE overflow/underflow and invalid inputs. Linear and fast routes are compared within a stated tolerance, not falsely required to have identical rounding.

Do not negate n before widening, write 1/x in integer arithmetic, apply an integer remainder to this floating problem, or assume a proof over real numbers promises correct rounding in every IEEE case. The course API rejects zero to exponent zero rather than silently adding a convention the official input excludes.

## Related material

[Fast Exponentiation](../03-basic-mathematics/notes/12-fast-exponentiation.md) | [Binary exponentiation](../patterns/binary-exponentiation.md) | [Divide and conquer](../patterns/divide-and-conquer-analysis.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
