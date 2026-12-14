# Precomputing the ten digit powers for an Armstrong check

## Central idea

The exponent is the number of decimal digits, not always three. Compute the kth power for each of the ten possible digit values once, then look up each digit contribution.

## Why it works

After k is counted, digitPowers[v] equals v^k for every digit v from 0 through 9. The scan adds exactly one table value per input position. Its final sum is therefore the sum of kth powers of all magnitude digits. Equality with the original nonnegative input is exactly the Armstrong definition.

## Recognition clues

Each input digit repeats the same operation under a shared exponent, and the digit alphabet is tiny. A lookup table removes duplicate power work without needing a general large-exponent algorithm.

## Preconditions

The library accepts nonnegative int and returns false for negatives. Zero has one digit and is included by the general definition. The current practice judge supplies 1 <= n < 10^6. Neither contract is restricted to three-digit cubes.

## Typical problem types

Armstrong/narcissistic testing and repeated digit transforms with a fixed small alphabet. The same table idea works for a digit score or digit factorial under separately checked ranges.

## Template implementation

```java
  public static boolean armstrong(int value) {
    if (value < 0) return false;
    int digitCount = countByDivision(value);
    long[] digitPowers = new long[10];
    for (int digit = 0; digit < digitPowers.length; digit++) {
      long power = 1;
      for (int i = 0; i < digitCount; i++) power *= digit;
      digitPowers[digit] = power;
    }
    // k <= 10; even 10 * 9^10 fits long, though it need not fit int.
    long sum = 0;
    int remaining = value;
    do {
      sum += digitPowers[remaining % 10];
      remaining /= 10;
    } while (remaining != 0);
    return sum == value;
  }
```

This is an exact method excerpt from [DigitPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/DigitPatterns.java). Keep the owning class and its helpers, including the threshold table where used. Run `mvn -pl 03-basic-mathematics -am test` from the root. The excerpt alone is not a standalone class.

## Worked example

1634 has four digits. The sum is 1^4 + 6^4 + 3^4 + 4^4 = 1 + 1296 + 81 + 256 = 1634. Cubing those digits would answer a different question.

## Step-by-step dry run

Build the ten fourth powers. Scanning 1634 from the right adds 256,81,1296,1, giving running totals 256,337,1633,1634. Compare only after all four positions are consumed.

## Pattern-specific diagram

![Diagram: digit power calculation](diagrams/digit-power-calculation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1634 has k = 4 digits"] --> B["precompute v^4<br/>for digit values 0 through 9"]
 B --> C["digit 4: sum 256"]
 C --> D["digit 3: sum 337"]
 D --> E["digit 6: sum 1633"]
 E --> F["digit 1: sum 1634<br/>equals original: true"]
```

</details>

[Editable source](diagrams/digit-power-calculation.mmd).

## Complexity

For d digits, building ten powers by d multiplications each and scanning d positions costs O(d) under bounded long arithmetic. The ten-entry table and counters use O(1) space. Computing d multiplications again for each of d positions instead costs O(d^2).

## Common variants

A large general exponent suggests binary exponentiation, not an always-ten-entry digit table. An arbitrary-precision Armstrong enumeration needs bit-complexity and output accounting beyond this fixed-int API.

## Common mistakes

Always cubing digits rejects valid four-digit examples. Floating Math.pow plus an unchecked int cast hides precision and overflow issues. For int input d can be ten, and 9^10 itself already exceeds int.

## Failure conditions

The long range proof depends on d <= 10. Even ten times 9^10 = 34867844010 fits long, but the same guarantee does not cover arbitrarily many input digits. Do not extend the accepted type without a new proof.

## Alternative patterns

Compute a power per digit for a simple baseline, use the ten-value table for repeated work, or use BigInteger for an explicitly broader domain. A digital-root formula does not preserve individual kth powers.

## Practice problems

[Armstrong Numbers, Easy](../problem-sets/armstrong-numbers.md), verified against the current general-digit-count statement and boolean Java method rather than an older three-digit walkthrough.

## Related patterns

[Digit extraction](digit-extraction.md) | [Mathematical formulas](mathematical-formulas.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
