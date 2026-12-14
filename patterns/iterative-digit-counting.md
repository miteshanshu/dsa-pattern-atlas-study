# Counting the digit-removal steps

## Central idea

Count one event per consumed digit. The counter summarises progress; it does not store the digits or depend on their values.

## Why it works

After k loop iterations, k trailing decimal positions have been removed from the original magnitude. The quotient is the still-unprocessed prefix. The loop stops exactly when no prefix remains. A do-while executes once for zero, matching its written representation.

## Recognition clues

The required answer is a digit count, its parity, or an aggregate over counts. There is no need to reconstruct the digits or retain a string when each step contributes the same one unit.

## Preconditions

The template accepts every signed long and ignores the minus sign. The count is between 1 and 19. It does not count the characters of a formatted string, decimal point or exponent notation.

## Typical problem types

Count digits in one number, count array entries with an even digit count, or classify magnitudes by decimal width. The outer array loop is separate from the inner digit-removal loop.

## Template implementation

```java
  public static int countByDivision(long value) {
    int count = 0;
    do {
      count++;
      value /= 10; // Truncation toward zero also handles Long.MIN_VALUE.
    } while (value != 0);
    return count;
  }
```

This is an exact method excerpt from [DigitPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/DigitPatterns.java). Keep the owning class and its helpers, including the threshold table where used. Run `mvn -pl 03-basic-mathematics -am test` from the root. The excerpt alone is not a standalone class.

## Worked example

1000 needs four steps even though three of its digits are zero. Counting only nonzero remainders would incorrectly return one. Zero itself needs the deliberate one-step convention.

## Step-by-step dry run

For 1000 the pairs (remaining after division, count) are (100,1), (10,2), (1,3), (0,4). A second example 0 produces (0,1) and stops immediately.

## Pattern-specific diagram

![Diagram: iterative digit counting](diagrams/iterative-digit-counting.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
stateDiagram-v2
 [*] --> S0
 S0: remaining 1000, count 0
 S1: remaining 100, count 1
 S2: remaining 10, count 2
 S3: remaining 1, count 3
 S4: remaining 0, count 4
 S0 --> S1: consume a position
 S1 --> S2: count a zero too
 S2 --> S3: count a zero too
 S3 --> S4: consume the final position
 S4 --> [*]
```

</details>

[Editable source](diagrams/iterative-digit-counting.mmd).

## Complexity

Counting one number uses O(d) divisions and O(1) state. An array of m inputs with digit counts d_i uses O(m + sum d_i) time and O(1) extra workspace. Under the positive-int judge bounds the inner work is bounded, so this is also O(m).

## Common variants

Return count parity after counting, or use another radix. For a range of integers, a block-counting formula can be better than individually visiting every value, but it needs a different proof.

## Common mistakes

Do not count a zero remainder as no digit. Do not use a positive-only loop for a signed contract. Do not report the inner O(d) cost as the total cost of processing an entire array.

## Failure conditions

Digit count alone discards all information about digit values and order. It cannot answer palindrome or Armstrong questions without additional state and operations.

## Alternative patterns

A repaired logarithmic estimate uses exact thresholds but is more complicated. Character counting is appropriate when the input is already a validated decimal string.

## Practice problems

[Find Numbers with Even Number of Digits, Easy](../problem-sets/find-numbers-with-even-number-of-digits.md) includes the outer-loop count and the zero/empty-array extensions of the library.

## Related patterns

[Repeated division](repeated-division.md) | [Log estimate repair](logarithmic-digit-count.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
