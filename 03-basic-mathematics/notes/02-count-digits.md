# Count Digits

## Central idea

Digit count is the number of decimal positions, not the number of nonzero digits. The simplest exact implementation counts how many divisions remove the entire magnitude. A logarithmic formula is mathematically short, but floating conversion makes its implementation less obvious.

## Why this concept exists

Digit count is used in formatting decisions, parity filters, Armstrong exponents and magnitude comparisons. It is also a useful pattern-selection example: replacing a tiny exact loop with a formula does not help if the formula needs more checks than the loop.

## Prerequisites

Use integer loops from [fundamentals](../../01-programming-fundamentals/README.md). The earlier [logarithmic complexity note](../../02-time-and-space-complexity/notes/06-logarithmic-complexity-o-log-n.md) introduces repeated reduction; the decimal threshold proof is given here.

## Core explanation

### Logarithmic Formula

For a positive integer n, log10(n) is the exponent that gives n when ten is raised to that power. A k-digit magnitude lies between 10^(k-1), inclusive, and 10^k, exclusive. Taking increasing logarithms puts log10(n) between k-1 and k, so floor(log10(n)) + 1 equals k. Java must first convert a long to double. The value 999999999999999999L rounds to 10^18, so the unchecked result is 19 even though the integer has 18 digits. An accurate log function cannot restore information already lost in conversion.

The implemented method treats the floating result as an estimate. It compares the original positive long magnitude against exact powers of ten and repairs both lower and upper threshold conditions. Zero returns one before taking a logarithm. Long.MIN_VALUE returns nineteen before abs is called. The complete source owns the private exact threshold table.

### Iterative Counting

A do-while removes one position and increments the counter until the quotient is zero. Division toward zero works for positive and negative values without a whole-value absolute operation. After k iterations, exactly k decimal positions have been consumed. For zero, the deliberate first iteration gives the usual one-digit representation.

## Visual explanation

![Diagram: 02 count digits](../diagrams/02-count-digits.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["exact decimal thresholds"] --> B["100 <= 507 < 1000"]
 B --> C["10^2 <= 507 < 10^3"]
 C --> D["2 <= log10 of 507 < 3"]
 D --> E["floor of log10, plus 1<br/>gives 3 digits"]
 E --> F["floating estimates still need<br/>exact threshold checks"]
```

</details>

[Editable source](../diagrams/02-count-digits.mmd).

## Step-by-step working

For 1000, the quotients are 100,10,1,0, so the count is four. For 0, the loop executes once and returns one. For 10^18 - 1, the corrected log starts at nineteen but the original integer is below the exact 10^18 threshold, so it decrements to eighteen.

## Brute-force approach

Convert the value to text and subtract one character when it is negative. That gives an independent test oracle, but creates O(d) character storage. Iterative division retains only the quotient and counter. It is a suitable production choice as well as a teaching baseline.

## Improved approach

The repaired logarithmic version demonstrates a discrete correctness check around a numerical estimate. It is not assumed faster without measurements. The fixed-long table and correction limits are bounded, while the division version takes at most nineteen simple steps. Prefer the clearer contract over a superficial O(1) versus O(log n) slogan.

## Java implementation

```java
  public static int countByDivision(long value) {
    int count = 0;
    do {
      count++;
      value /= 10; // Truncation toward zero also handles Long.MIN_VALUE.
    } while (value != 0);
    return count;
  }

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

Keep the class and helpers from [DigitPatterns.java](../src/main/java/atlas/math/DigitPatterns.java). [DigitPractice.java](../src/main/java/atlas/math/DigitPractice.java) has problem-shaped entry points. Run `mvn -pl 03-basic-mathematics -am test` from the root. The method excerpts are not separate standalone classes.

## Detailed dry run

| input | exact count |
|---|---|
| 0 | 1 |
| -1000 | 4 |
| 10^18 - 1 | 18 |
| 10^18 | 19 |
| Long.MIN_VALUE | 19 |

For 1000, the iterative counter progresses 0,1,2,3,4 while the remaining value progresses 1000,100,10,1,0.

## Complexity analysis

The division method uses O(d) arithmetic steps and O(1) space. Under this long API, d <= 19. The corrected-log method has a fixed 19-entry table and at most eighteen moves in a correction direction, so its fixed-width time and space are bounded O(1). Neither statement gives constant-time reading or processing for an arbitrary-length integer representation.

## Problem-solving patterns

### Logarithmic Formula

Use the real identity only with a justified implementation; repair a floating estimate using exact thresholds. [Detailed guide](../../patterns/logarithmic-digit-count.md).

### Iterative Counting

Count one event per removed position, including a zero digit. Array processing needs its outer-loop cost too. [Detailed guide](../../patterns/iterative-digit-counting.md).

## Edge cases

Include zero, negative values, both signed limits and every power of ten with its immediate neighbours. The tests compare both methods against string lengths over 5000 seeded random longs and all representable decimal threshold cases. No arbitrary epsilon is used.

## Common mistakes

A positive-only loop skips negatives. A plain preconditionless while loop reports zero digits for zero. Adding an epsilon to log10 can overcount a value below a threshold. Counting the minus sign confuses representation length with magnitude digit count.

## Practice problems

### Easy

- [Find Numbers with Even Number of Digits](../../problem-sets/find-numbers-with-even-number-of-digits.md). Apply the exact count to each array element and count the even results.

## Revision notes

Zero has one digit; signs do not count. Exact division is enough for this small bounded input. A numerical estimate needs a final integer invariant, not a convenient-looking test example.

## Interview questions

Why can a correct log10 implementation still produce the wrong digit count? Why is Long.MIN_VALUE handled before abs? What is the total cost for m values with digit counts d_i? When is string length the clearest option?

## Related concepts

[Digit manipulation](01-digit-manipulation.md) | [Armstrong exponent selection](04-armstrong-numbers.md)

Checked mathematical and Java references.

[Topic index](../README.md) | [Repository root](../../README.md)
