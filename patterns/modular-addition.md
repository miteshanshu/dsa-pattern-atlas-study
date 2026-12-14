# Modular addition with a bounded intermediate

## Central idea

Normalize both operands, add their small representatives in a wide enough type, then reduce. There is no need to form a possibly overflowing full signed-long sum when only its residue matters.

## Why it works

If `a=q*m+r` and `b=t*m+s`, their sum equals `(q+t)*m+(r+s)`. The multiple of m contributes nothing to the class. Reducing r+s is therefore equivalent to reducing the exact full sum. This identity is about integers, so machine overflow must still be excluded from the implementation.

## Recognition clues

A recurrence or aggregate only needs an answer modulo a positive bound. The true total may exceed the input type, but all future uses preserve congruence. If a later decision needs the exact total or an ordering comparison, discarding it may lose required information.

## Preconditions

Operands are signed long, modulus is positive int, and normalize returns residues in [0, m). Their sum is at most `2*(m-1)`, below 2^32 and safely within long. The cast occurs before addition. The final reduced answer fits int.

## Typical problem types

Modular counters, repeated sums and the addition stage of digit-prefix remainders. Counting paths modulo m can use the same arithmetic once its separate DP recurrence is correct; modular addition itself does not prove that recurrence.

## Template implementation

```java
  public static int add(long first, long second, int modulus) {
    int a = normalize(first, modulus), b = normalize(second, modulus);
    return (int) (((long) a + b) % modulus);
  }
```

Use the complete [ModularArithmetic.java](../03-basic-mathematics/src/main/java/atlas/math/ModularArithmetic.java), including normalize. Run `mvn -pl 03-basic-mathematics -am test`.

## Worked example

For m=2147483647 and both operands 2147483646, adding in int overflows. The widened sum 4294967292 is valid in long; reducing it yields 2147483645. The result type is small only after reduction.

## Step-by-step dry run

First normalize each input to 2147483646. Promote the first residue to long before the plus operator, then add the second. Take the remainder by 2147483647 and cast the bounded result. Normalising after an overflowing int sum would be too late.

## Pattern-specific diagram

![Diagram: modular addition](diagrams/modular-addition.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["a=b<br/>2147483646"] --> B["widen before plus<br/>4294967292"]
 B --> C["reduce modulo<br/>2147483647"]
 C --> D["result<br/>2147483645"]
```

</details>

[Editable source](diagrams/modular-addition.mmd).

## Complexity

The fixed-width method uses O(1) time and auxiliary space. A sequence of N additions costs O(N) and can retain one residue if no exact prefix totals are required. The BigInteger exact-sum baseline allocates its larger intermediate instead of relying on this residue bound.

## Common variants

A conditional subtract after adding canonical residues can replace the final remainder when the same width proof holds. Subtraction needs its own negative correction. A modulus that can approach Long.MAX_VALUE needs a different addition-overflow argument.

## Common mistakes

Adding full long inputs first, promoting only after an int sum, losing the canonical range, or assuming reducing a value preserves its ordinary magnitude ordering. A small returned answer does not prove the preceding arithmetic was safe.

## Failure conditions

If the algorithm later needs the exact sum or a comparison of unreduced totals, a residue alone is insufficient. Broadening the modulus to long can make even a sum of two canonical residues overflow long. The input contract is part of the correctness proof.

## Alternative patterns

Keep exact values when later work needs them. Use BigInteger for an intentionally broader exact-domain contract. Use checked arithmetic to detect an unrepresentable exact sum rather than silently pretending an exception is a modular result.

## Practice problems

[Find the Divisibility Array of a String, Medium](../problem-sets/find-the-divisibility-array-of-a-string.md) adds a digit after multiplying the preceding residue by ten. Its independent bound covers that combined intermediate.

## Related patterns

[Normalisation](canonical-residue-normalisation.md) | [Multiplication](modular-multiplication.md) | [Checked arithmetic](checked-arithmetic.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
