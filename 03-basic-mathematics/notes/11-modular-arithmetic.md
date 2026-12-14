# Modular Arithmetic

## Central idea

Keep the remainder class needed by the answer instead of carrying a full growing integer. Values that differ by a multiple of m represent the same class. For positive m, the canonical representative lies in [0,m). Java's signed remainder is not always that representative, so normalisation is a separate step rather than a cosmetic formatting choice.

## Why this concept exists

A decimal prefix can contain more digits than long can hold, while its remainder modulo a small positive m always fits below m. Addition and multiplication preserve congruence, so many computations can reduce intermediate state without changing the final remainder. This does not mean overflowing first and taking a remainder later is safe: machine wraparound is not reduction by an arbitrary m.

## Prerequisites

Use integer division and remainder from fundamentals, the [numeric-width checks](../../patterns/checked-arithmetic.md), and [GCD](07-gcd.md) when reasoning about inverses. The API below accepts signed long operands and a positive int modulus. Its numeric proof depends on that asymmetry. Merely changing the modulus parameter to long would invalidate the multiplication bound.

## Core explanation

### Normalisation

For positive m, Java's value%m has magnitude below m but may be negative when value is negative. Compute r=value%m. If r<0, add m; otherwise keep r. This produces the unique canonical value in [0, m) congruent to the input. For -12 modulo five, Java gives -2 and the canonical residue is three.

Do not take abs: abs(-12)%5 is two, a different class. Do not assume adding m once to the original input is enough: (-12+5)%5 is still negative. Even the common double-mod expression needs a width proof when evaluated in int. The conditional correction here adds m only to an already bounded negative remainder and never needs abs(Long.MIN_VALUE).

### Modular Addition

Write `a=q*m+r` and `b=t*m+s`. Then `a+b=(q+t)*m+(r+s)`, so reducing r+s gives the same remainder as reducing the exact full sum. Normalize first, widen before adding, then reduce. The original signed-long sum might overflow even though both residues are tiny.

Canonical residues are at most m-1. Their sum is at most `2*(m-1)`, which can exceed int but easily fits long for a positive int m. An int return is safe only after the reduction, when the answer is again below m.

### Multiplication

Expanding `(q*m+r)*(t*m+s)` leaves `r*s` plus terms divisible by m. Therefore the product class depends only on the residues. Both are at most Integer.MAX_VALUE-1, so their product is below 2^62 and fits long. The cast must occur before multiplication. A cast around an already evaluated int product is too late.

The original long operands can be arbitrarily close to their signed limits. Reducing them before multiplying avoids forming that huge full product. This proof is not a generic long-modulus multiplication method; two residues below a near-Long.MAX_VALUE modulus can still overflow long when multiplied.

## Visual explanation

![Diagram: 11 modular arithmetic](../diagrams/11-modular-arithmetic.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["inputs -12,17<br/>modulus 5"] --> B["raw remainders<br/>-2,2"]
 B --> C["canonical pair<br/>3,2"]
 C --> D["sum residue 0<br/>product residue 1"]
```

</details>

[Editable source](../diagrams/11-modular-arithmetic.mmd).

## Step-by-step working

Take a=-12, b=17, m=5. Raw remainders are -2 and two. Normalize to three and two. Addition forms five and reduces to zero. Multiplication forms six and reduces to one. The full mathematical sum is five and the full product is -204; both agree with those final canonical residues. Addition and multiplication are separate outputs, not consecutive updates to one answer.

## Brute-force approach

A correct straightforward baseline forms the exact full result in BigInteger, then reduces. Repeatedly adding/subtracting m is another idea for small magnitudes, but can need work proportional to the quotient and needs careful signed-minimum handling. The allocation-heavy exact baseline is runnable:

```java
  public static int multiply(long first, long second, int modulus) {
    requirePositive(modulus);
    return BigInteger.valueOf(first)
        .multiply(BigInteger.valueOf(second))
        .mod(BigInteger.valueOf(modulus))
        .intValueExact();
  }
```

Keep the complete [ModularBaselines.java](../src/main/java/atlas/math/ModularBaselines.java), including its positive-modulus guard and BigInteger import. It also implements exact-sum and normalisation baselines. Using unchecked primitive multiplication instead would not be a correct baseline for the accepted long inputs.

## Improved approach

Reduce inputs to canonical residues and perform only the bounded primitive operation. This avoids materialising a potentially 128-bit signed-long product in a heap object. Both implementations have fixed upper bounds under this fixed input domain; no benchmark or asymptotic speedup over BigInteger is claimed. The practical distinction is bounded primitive state versus exact larger-result allocation.

## Java implementation

```java
package atlas.math;

/** Signed-long operands with a positive int modulus. No unchecked long-modulus promise. */
public final class ModularArithmetic {
  private ModularArithmetic() {}

  public static int normalize(long value, int modulus) {
    if (modulus <= 0) throw new IllegalArgumentException("positive modulus required");
    long remainder = value % modulus;
    return (int) (remainder < 0 ? remainder + modulus : remainder);
  }

  public static int add(long first, long second, int modulus) {
    int a = normalize(first, modulus), b = normalize(second, modulus);
    return (int) (((long) a + b) % modulus);
  }

  public static int multiply(long first, long second, int modulus) {
    int a = normalize(first, modulus), b = normalize(second, modulus);
    return (int) (((long) a * b) % modulus);
  }
}
```

This complete [ModularArithmetic.java](../src/main/java/atlas/math/ModularArithmetic.java) needs only Java 17. Run `mvn -pl 03-basic-mathematics -am test`. Each public method rejects a nonpositive modulus through normalize. Modulus one is accepted and every result is zero.

## Detailed dry run

| operation | before reduction | result |
|---|---|---|
|normalize -12 mod 5|-2+5|3|
|add residues 3, 2 mod 5|5|0|
|multiply residues 3, 2 mod 5|6|1|

For m=2147483647 and both residues 2147483646, the sum 4294967292 is too large for int but fits long. Reducing gives 2147483645. For a=b=1000000006 and m=1000000007, the exact residue product 1000000012000000036 fits long and reduces to one. These boundaries explain the placement of the cast.

## Complexity analysis

Each primitive method performs a constant number of fixed-width remainders and arithmetic operations, so time and auxiliary space are O(1). This does not claim arbitrary-precision operations have constant bit cost. The baselines allocate BigInteger values for at most 64-bit inputs and an at-most 128-bit product in this fixed contract; a broader bit-length model must count operand/result sizes.

## Problem-solving patterns

### Modular Addition

Keep only the class needed by a sum recurrence and widen the residue sum. [Detailed guide](../../patterns/modular-addition.md).

### Multiplication

Reduce before multiplying, then prove the residue product fits the chosen intermediate type. The source's short label means modular multiplication in this row's context. [Detailed guide](../../patterns/modular-multiplication.md).

### Normalisation

Convert a signed remainder into the chosen canonical representative before it is used as a key, index or returned residue. [Detailed guide](../../patterns/canonical-residue-normalisation.md).

## Edge cases

Modulus one returns zero. Zero operands are ordinary inputs. Negative inputs and Long.MIN_VALUE need no abs. Integer.MAX_VALUE is a valid modulus, with a proven long intermediate bound. Zero or negative moduli are rejected. These policies differ from Java's more general signed-divisor remainder operator and are stated deliberately.

## Common mistakes

Do not overflow the full result and then reduce, cast after an int product, assume '%' always gives a nonnegative result, or use abs to normalize. Ordinary integer division cannot be distributed across residue classes. For m>1, division by b means multiplying by an inverse only when gcd(b, m)=1; such an inverse is not implemented by this class. Modulo six, two has no inverse and cancellation can fail.

## Practice problems

### Medium

- [Find the Divisibility Array of a String](../../problem-sets/find-the-divisibility-array-of-a-string.md), LeetCode 2575. Updating a decimal prefix uses multiplication by ten plus the new digit, then reduction. The full prefix is never constructed.

## Revision notes

State the positive modulus and result interval. Normalize first, perform only a width-proved operation, and reduce again. Addition and multiplication preserve congruence; unchecked overflow and ordinary division do not inherit that guarantee.

## Interview questions

Why does Java give a negative remainder? Why does abs change the class? Why is one correction enough after taking '%' but not before it? What exactly makes the residue product fit long here? Why would a long modulus change the proof? When can modular division be defined?

## Related concepts

[GCD](07-gcd.md) | [Checked arithmetic](../../patterns/checked-arithmetic.md) | [Raw remainder versus canonical residue](../../comparisons/raw-remainder-vs-canonical-residue.md)

Checked references | [Topic index](../README.md) | [Repository root](../../README.md)
