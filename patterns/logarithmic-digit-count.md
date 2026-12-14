# Repairing a floating logarithmic digit estimate

## Central idea

The exact formula for positive integer n is floor(log10(n)) + 1. A Java double computation is only an estimate of that formula because the integer may already have rounded during conversion.

## Why it works

Exact integer thresholds determine the answer: a positive magnitude has k digits exactly when 10^(k-1) <= magnitude < 10^k. After clamping the estimate to [1,19], the two correction loops restore those inequalities using representable long powers through 10^18. Long.MIN_VALUE is returned as 19 before abs is used.

## Recognition clues

A digit-count problem suggests the logarithmic identity, but a fixed-width or floating-point implementation must be checked near every power of ten. A formula from real arithmetic is not automatically a safe program.

## Preconditions

This implementation is for signed long values only. Zero has one digit by convention. POWERS_OF_TEN is a private 19-entry exact-long table in the complete source. There is no floating-point claim about arbitrary-length input.

## Typical problem types

Numeric digit counts and formula-versus-iteration comparisons. It is mainly useful here as an example of repairing a numerical estimate with a discrete invariant.

## Template implementation

```java
  public static int countByCorrectedLog(long value) {
    if (value == 0) return 1;
    if (value == Long.MIN_VALUE) return 19;
    long magnitude = Math.abs(value);
    int estimate = (int) Math.floor(Math.log10(magnitude)) + 1;
    int digits = Math.max(1, Math.min(19, estimate));
    while (digits > 1 && magnitude < POWERS_OF_TEN[digits - 1]) digits--;
    while (digits < 19 && magnitude >= POWERS_OF_TEN[digits]) digits++;
    return digits;
  }
```

This is an exact method excerpt from [DigitPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/DigitPatterns.java). Keep the owning class and its helpers, including the threshold table where used. Run `mvn -pl 03-basic-mathematics -am test` from the root. The excerpt alone is not a standalone class.

## Worked example

999999999999999999L has 18 digits. Its conversion to double rounds to exactly 10^18, so the unchecked formula says 19. The exact comparison with the long threshold 10^18 corrects the answer to 18.

## Step-by-step dry run

The positive magnitude is below 10^18. The initial estimate is 19. The first correction sees magnitude < POWERS_OF_TEN[18] and decrements to 18. It is not below 10^17 and not at least 10^18, so both exact bounds now hold.

## Pattern-specific diagram

![Diagram: logarithmic digit count](diagrams/logarithmic-digit-count.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["exact n = 10^18 - 1<br/>18 decimal digits"] --> B["double conversion rounds<br/>to exactly 10^18"]
 B --> C["unchecked log estimate: 19"]
 C --> D["exact n is below<br/>the long threshold 10^18"]
 D --> E["decrement to 18<br/>both integer bounds hold"]
```

</details>

[Editable source](diagrams/logarithmic-digit-count.mmd).

## Complexity

Under the fixed-long contract, the table has 19 entries and either correction loop has at most 18 moves. Time and extra storage are bounded O(1) for that contract. This does not make parsing an arbitrary-precision number constant-time. The simpler division method uses d explicit digit steps, at most 19 here.

## Common variants

Use division for a simple exact answer, or a bit-length estimate with an exact decimal-threshold correction. The estimate may change; the final integer inequalities must not.

## Common mistakes

Adding a small floating epsilon can fix one boundary and break another. Ignoring conversion rounding is still wrong even if log10 is exact for an exact power of ten. Calling log10(0) does not produce a valid count.

## Failure conditions

The table and signed-minimum special case do not support BigInteger inputs. A missing exact correction is a correctness failure, not merely a small precision difference.

## Alternative patterns

Iterative division avoids floating arithmetic and lookup state. String length is simple when a string already exists, but conversion allocates storage and its sign must be excluded.

## Practice problems

[Find Numbers with Even Number of Digits, Easy](../problem-sets/find-numbers-with-even-number-of-digits.md). Compare an exact division solution against a corrected estimate; the judge does not require using logarithms.

## Related patterns

[Iterative counting](iterative-digit-counting.md) | [Numeric conversion](numeric-conversion.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
