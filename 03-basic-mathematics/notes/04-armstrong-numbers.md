# Armstrong Numbers

## Central idea

An Armstrong, or narcissistic, number equals the sum of each decimal digit raised to the number of digits. The exponent comes from the whole input. Three-digit examples use cubes, but that is one case, not the general definition.

## Why this concept exists

This combines digit extraction with a repeated transformation over a tiny alphabet. It also forces a useful pattern question: should I recompute the same power for every occurrence of a digit, or prepare the ten possible digit powers once?

## Prerequisites

Read [digit manipulation](01-digit-manipulation.md) and [digit count](02-count-digits.md). Repeated multiplication and a fixed ten-slot array are enough for the power table.

## Core explanation

### Digit Extraction

Count the magnitude digits first, then visit each position with remainder/division. Keep the original value unchanged for the final comparison. The library accepts zero as a one-digit nonnegative Armstrong number and returns false for negatives. The current linked judge has the narrower positive domain 1 <= n < 10^6.

### Power Calculation

For k digits, prepare digitPowers[v] = v^k for v in [0,9], using exact repeated long multiplication. The scan then performs one lookup and addition per input position. A fixed cube test would reject 1634 even though its fourth powers sum to itself. A fifth-power equality for 4150 does not make it narcissistic: it has four digits.

The range proof matters. A nonnegative int has at most ten digits. Even the loose sum bound 10 * 9^10 = 34867844010 fits long, while 9^10 does not fit int. The long table and sum therefore prevent wraparound without floating Math.pow or approximate equality. This is an int-input proof, not a promise for arbitrary-length values.

## Visual explanation

![Diagram: 04 armstrong numbers](../diagrams/04-armstrong-numbers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["9474 has 4 digits<br/>use fourth powers"] --> B["4^4 + 7^4 + 4^4 + 9^4"]
 B --> C["256 + 2401 + 256 + 6561"]
 C --> D["sum 9474 equals input<br/>return true"]
```

</details>

[Editable source](../diagrams/04-armstrong-numbers.mmd).

## Step-by-step working

For 1634, the consumed digit order is 4,3,6,1. Fourth powers contribute 256,81,1296,1. Running sums are 256,337,1633,1634, so the result is true. For 100, the three-digit cube sum is 1, so equality fails.

## Brute-force approach

For every one of d digits, multiply its value d times to obtain the power. That direct baseline is correct with suitable numeric types, but repeats work and uses O(d^2) bounded-arithmetic operations. Computing only one shared exponent without tying it to the digit count solves a different problem.

## Improved approach

There are only ten possible decimal digits. Building each of their powers once costs 10*d multiplications, then scanning costs d lookups/additions, O(d) overall. For this small int domain it is also a simple exact alternative to floating powers. Binary exponentiation is useful later for large general exponents, not required to make this bounded digit table correct.

## Java implementation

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

Keep the class and helpers from [DigitPatterns.java](../src/main/java/atlas/math/DigitPatterns.java). [DigitPractice.java](../src/main/java/atlas/math/DigitPractice.java) has problem-shaped entry points. Run `mvn -pl 03-basic-mathematics -am test` from the root. The method excerpts are not separate standalone classes.

## Detailed dry run

| consumed digit of 1634 | fourth power | running sum |
|---|---|---|
| 4 | 256 | 256 |
| 3 | 81 | 337 |
| 6 | 1296 | 1633 |
| 1 | 1 | 1634 |

The final comparison uses the saved original 1634, not the quotient that is now zero. Repeated digit values reuse a table entry rather than recomputing a power.

## Complexity analysis

For d decimal digits under the bounded-int/long arithmetic contract, counting, ten power builds and digit scanning use O(d) time. The table always has ten slots, so auxiliary space is O(1). BigInteger powers would require a separate bit-complexity analysis; these bounds do not silently cover that broader domain.

## Problem-solving patterns

### Digit Extraction

Visit every position, including zeroes, and add its contribution without allocating a digit array. [Detailed guide](../../patterns/digit-extraction.md).

### Power Calculation

Use the shared digit-count exponent and precompute the ten possible exact powers. [Detailed guide](../../patterns/digit-power-calculation.md).

## Edge cases

The library includes zero and all single digits, rejects negatives, and handles the full int range with long intermediates. Tests cover 153,370,9474,548834 and larger known examples, distinguish 4150 from true Armstrong values, and compare 2000 seeded inputs with an independent BigInteger power-sum oracle.

## Common mistakes

Do not always cube. Do not compare the sum with the fully consumed quotient. Do not use an int sum just because the input is int. Do not inherit an old three-digit Yes/No walkthrough when the current judge asks for a general digit-count boolean result.

## Practice problems

### Easy

- [Armstrong Numbers](../../problem-sets/armstrong-numbers.md). The current free GFG statement, range and Java boolean signature were checked directly. The solution uses the digit count as its exponent.

## Revision notes

Count first, preserve the original, compute exact digit powers, then scan and compare. State both the judge domain and the broader tested library contract. The small alphabet makes precomputation useful.

## Interview questions

Why is 1634 a counterexample to always cubing? Why does 4150 not qualify under a fifth-power coincidence? What changes for an arbitrary-length input string? Why does a ten-slot power table remove a factor of d from the repeated-multiplication baseline?

## Related concepts

[Digit count](02-count-digits.md) | [Digit manipulation](01-digit-manipulation.md)

Checked mathematical and Java references.

[Topic index](../README.md) | [Repository root](../../README.md)
