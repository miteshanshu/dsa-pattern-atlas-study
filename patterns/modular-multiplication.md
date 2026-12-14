# Multiplication under a positive int modulus

## Central idea

Reduce signed operands to canonical residues, multiply only those bounded residues in long, and reduce again. The original full product is unnecessary when the required output is only its remainder class.

## Why it works

Expanding `a=q*m+r` and `b=t*m+s` makes every product term except `r*s` a multiple of m. Therefore `a*b` and `r*s` are congruent. Canonical int-modulus residues are at most 2147483646, so their product is below 2^62 and representable in long.

## Recognition clues

The task combines quantities multiplicatively but asks only for a residue. Examples include decimal-prefix updates and later modular powers. Check the modulus type before borrowing an implementation: modular multiplication is not automatically overflow-safe for arbitrary long moduli.

## Preconditions

The operands may be any signed long, but the modulus must be a positive int. normalize handles signs and Long.MIN_VALUE without abs. Promote a residue before the multiplication. The bounded final remainder fits int, including modulus one returning zero.

## Typical problem types

Decimal remainder recurrences and products computed modulo a fixed positive int. Fast exponentiation later composes this operation under its own exponent invariant. This guide explains the mapped Multiplication label in the modular-arithmetic source row, not ordinary unrestricted multiplication.

## Template implementation

```java
  public static int multiply(long first, long second, int modulus) {
    int a = normalize(first, modulus), b = normalize(second, modulus);
    return (int) (((long) a * b) % modulus);
  }
```

Keep [ModularArithmetic.java](../03-basic-mathematics/src/main/java/atlas/math/ModularArithmetic.java), including normalize. Run `mvn -pl 03-basic-mathematics -am test`.

## Worked example

For a=b=1000000006 and m=1000000007, the operands are both m-1. Their product is congruent to `(-1)*(-1)=1`. The exact intermediate 1000000012000000036 fits long but not int, so widening must happen first.

## Step-by-step dry run

Normalize both operands, cast the first residue to long, multiply, take the positive-modulus remainder and cast the reduced value to int. Negative original operands follow the same residue route; no full signed-long product is formed.

## Pattern-specific diagram

![Diagram: modular multiplication](diagrams/modular-multiplication.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["a=b=m-1<br/>m=1000000007"] --> B["widen before<br/>residue product"]
 B --> C["product below 2^62<br/>fits long"]
 C --> D["reduce modulo m<br/>result 1"]
```

</details>

[Editable source](diagrams/modular-multiplication.mmd).

## Complexity

A constant number of primitive operations uses O(1) fixed-width time and auxiliary space. This does not imply arbitrary-precision multiplication has constant bit cost. The BigInteger baseline instead forms the exact full product of the long inputs before reducing.

## Common variants

For a decimal digit update, the tighter bound `10*(m-1)+9` can justify a combined multiply-add in long. A general long-modulus algorithm may need exact wider arithmetic or a carefully overflow-safe repeated-doubling design; neither follows merely by changing this parameter type.

## Common mistakes

Writing `(long)(a*b)` after int multiplication, multiplying the original long operands before reducing, assuming '%' repairs wraparound, or copying this proof to a modulus near Long.MAX_VALUE. The product bound applies to normalized int-modulus residues only.

## Failure conditions

When the modulus itself has a wider range, two residues can have a product near 2^126. An unchecked long product then fails. A caller needing the exact product rather than its class must also keep more information. Ordinary division of residues is not a substitute for a valid modular inverse.

## Alternative patterns

Use checked arithmetic for an exact-result API. Use BigInteger when intentionally supporting a broader modulus/product domain. Use pre-reduction primitive arithmetic only after proving the actual operand bounds; do not invent an overflow cure from the small output size.

## Practice problems

[Find the Divisibility Array of a String, Medium](../problem-sets/find-the-divisibility-array-of-a-string.md) multiplies a bounded remainder by ten and adds the next digit. Its full prefix may exceed long even though each update fits.

## Related patterns

[Modular addition](modular-addition.md) | [Normalisation](canonical-residue-normalisation.md) | [Checked arithmetic](checked-arithmetic.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
