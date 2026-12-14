# Normalisation of signed remainders

## Central idea

Choose the unique representative in [0, m) for a positive modulus m. Compute Java's signed remainder first and add m only if that bounded remainder is negative. This keeps congruence without ever taking the input's absolute value.

## Why it works

Java's remainder r satisfies `value=q*m+r` and -m<r<m. If r is negative, r+m is positive and below m; it differs by exactly one modulus. Otherwise r already lies in the target interval. Uniqueness follows because two distinct values in [0, m) cannot differ by a nonzero multiple of m.

## Recognition clues

A remainder will be returned as a canonical answer, used as a nonnegative array index, compared across signed inputs or stored as a remainder-class key. First ask which representative interval the problem expects: a raw language remainder may intentionally be negative.

## Preconditions

The input is any signed long and the modulus is a positive int. Zero/negative moduli are rejected. Modulus one has the sole residue zero. The bounded negative remainder can safely add the int modulus in long, including when the original value is Long.MIN_VALUE.

## Typical problem types

Canonical modular answers, cyclic positions under a positive modulus, and signed remainder-class grouping. The value can be negative even when the modulus is positive. Normalisation fixes the representative, not a previously overflowing arithmetic operation.

## Template implementation

```java
  public static int normalize(long value, int modulus) {
    if (modulus <= 0) throw new IllegalArgumentException("positive modulus required");
    long remainder = value % modulus;
    return (int) (remainder < 0 ? remainder + modulus : remainder);
  }
```

Exact source: [ModularArithmetic.java](../03-basic-mathematics/src/main/java/atlas/math/ModularArithmetic.java). Keep the complete class. Run `mvn -pl 03-basic-mathematics -am test`.

## Worked example

For -12 modulo five, Java gives -2. Add five to obtain three. abs(-12)%5 gives two and changes the class. Adding five before taking the first remainder is also insufficient: -7%5 is still -2.

## Step-by-step dry run

For Long.MIN_VALUE and m=5, the raw remainder is -3, so the correction returns two. No whole-value negation occurs. For a nonnegative remainder, return it unchanged rather than adding m and risking an unnecessary narrow-type overflow in another implementation.

## Pattern-specific diagram

![Diagram: canonical residue normalisation](diagrams/canonical-residue-normalisation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Long.MIN_VALUE<br/>modulus 5"] --> B["raw remainder<br/>-3"]
 B --> C["negative: add 5"]
 C --> D["canonical residue 2<br/>no absolute value"]
```

</details>

[Editable source](diagrams/canonical-residue-normalisation.mmd).

## Complexity

One fixed-width remainder, a comparison and at most one addition use O(1) time and O(1) auxiliary space. That is a primitive-word cost model. BigInteger normalization has a separate operand-size cost and is retained as a tested exact baseline.

## Common variants

Math.floorMod can express the positive-modulus result with the appropriate overload. A double-mod expression can also work with a proved intermediate width. The conditional form makes the bounded correction visible and does not add m when the remainder is already nonnegative.

## Common mistakes

Using abs, adding m just once to the original arbitrary input, treating negative Java remainders as invalid arithmetic, or evaluating (r+m) in int when r is already positive near the int maximum. State the expected representative before changing it.

## Failure conditions

This positive-modulus API does not define negative-modulus representatives. Normalising after a full result has overflowed cannot recover the mathematical class. A canonical class also does not by itself contain the quotient or original integer.

## Alternative patterns

Use the raw remainder when the language-defined signed result is exactly what the caller asks for. Use floorMod for a matching positive-modulus contract. Use exact wider arithmetic when the operation before reduction cannot be bounded safely.

## Practice problems

[Find the Divisibility Array of a String, Medium](../problem-sets/find-the-divisibility-array-of-a-string.md) keeps nonnegative decimal prefix residues, so no negative correction is needed inside its loop. The distinction explains why its simpler remainder update is valid.

## Related patterns

[Modular addition](modular-addition.md) | [Modular multiplication](modular-multiplication.md) | [Raw versus canonical](../comparisons/raw-remainder-vs-canonical-residue.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
