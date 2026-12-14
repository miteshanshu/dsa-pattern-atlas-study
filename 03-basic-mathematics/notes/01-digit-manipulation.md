# Digit Manipulation

## Central idea

A decimal number is a sequence of positions, even when the input arrives as an integer rather than text. I separate three jobs: read the next digit, remove it from the remaining number, and decide what state to keep. Extraction, reversal and division share operations but answer different questions.

## Why this concept exists

This gives a direct way to inspect digits without allocating a string. The important choice is the output contract. A digit array can retain zero positions. A reversed numeric value cannot keep leading zeroes. An aggregate such as a sum does not need either representation.

## Prerequisites

Use signed ranges, remainder, integer division and loops from [programming fundamentals](../../01-programming-fundamentals/README.md). The different zero and overflow contracts are introduced below.

## Core explanation

### Digit Extraction

For a signed Java value, `% 10` gives the last signed remainder. With -1200, the remainders are 0,0,-2,-1. Each remainder is in [-9,9], so its own absolute value is safe. Taking abs of the whole long first would fail at Long.MIN_VALUE. The extraction API returns magnitude digits least significant first; it is not a signed digit-string formatter.

### Digit Reversal

Appending a digit uses `reversed * 10 + digit`. Keeping signed remainders avoids negating the minimum value. The long library throws if the reversed result does not fit. The separate LeetCode 7 method uses only int state and returns zero on overflow. Those failure policies are not interchangeable.

### Repeated Division

Integer division by 10 truncates toward zero and removes one decimal position. That is the progress argument, not a complete output algorithm. Extraction stores each consumed digit; reversal appends it; a count adds one. The zero representation needs deliberate treatment: extraction returns [0], while numeric reversal returns 0.

## Visual explanation

![Diagram: 01 digit manipulation](../diagrams/01-digit-manipulation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["same input: -1200"] --> B["signed remainders<br/>0, 0, -2, -1"]
 B --> C["extraction stores magnitudes<br/>0, 0, 2, 1"]
 C --> D["reversal instead appends<br/>0, 0, -2, -21"]
 D --> E["array keeps digit positions<br/>numeric answer is -21"]
```

</details>

[Editable source](../diagrams/01-digit-manipulation.mmd).

## Step-by-step working

On -1200, extraction first counts four positions, allocates exactly four slots, and fills them with 0,0,2,1. Reversal consumes the same remainders but updates a single signed accumulator. After the final quotient becomes zero, its result is -21. Both methods consume all positions; their different outputs are intentional.

## Brute-force approach

A string baseline converts the magnitude to characters, then traverses or reverses them. It is easy to inspect but allocates O(d) storage and needs separate sign/range handling. Direct remainder/division avoids that conversion. Extraction still allocates its required output array, so it is not a total O(1)-space algorithm.

## Improved approach

For an aggregate-only task, consume the digit immediately and keep one running state rather than returning an array. For a palindrome decision, reversing only half avoids a needless full numeric result. There is no universal improvement: retaining formatted leading zeroes requires a string input, not a faster numeric loop.

## Java implementation

```java
  public static int[] extractLeastFirst(long value) {
    int[] digits = new int[countByDivision(value)];
    long remaining = value;
    for (int i = 0; i < digits.length; i++) {
      int digit = (int) (remaining % 10);
      digits[i] = Math.abs(digit); // Only a remainder in [-9,9], never the whole input.
      remaining /= 10;
    }
    return digits;
  }

  public static long reverseChecked(long value) {
    long reversed = 0;
    long remaining = value;
    while (remaining != 0) {
      reversed = Math.addExact(Math.multiplyExact(reversed, 10), remaining % 10);
      remaining /= 10;
    }
    return reversed;
  }
```

Keep the class and helpers from [DigitPatterns.java](../src/main/java/atlas/math/DigitPatterns.java). [DigitPractice.java](../src/main/java/atlas/math/DigitPractice.java) has problem-shaped entry points. Run `mvn -pl 03-basic-mathematics -am test` from the root. The method excerpts are not separate standalone classes.

## Detailed dry run

Each row shows the remaining input before extraction, its signed digit and the reversed result after appending.

| remaining | digit | result |
|---|---|---|
| -1200 | 0 | 0 |
| -120 | 0 | 0 |
| -12 | -2 | -2 |
| -1 | -1 | -21 |

For the extraction variant, store abs of the remainder in each row instead. The returned digits are [0,0,2,1], and reconstructing them by place value gives magnitude 1200.

## Complexity analysis

Both methods use O(d) time for d decimal positions. Extraction makes a counting pass plus a filling pass, still O(d). It returns O(d) output storage with O(1) extra workspace. Reversal has O(1) auxiliary state. For signed long, d <= 19. These are operation-count descriptions, not arbitrary-precision complexity claims.

## Problem-solving patterns

### Digit Extraction

Use a small safe remainder to inspect magnitude digits; store them only when the output needs them. [Detailed guide](../../patterns/digit-extraction.md).

### Digit Reversal

Append each consumed digit under a checked range contract; numeric zeroes in the new leading position disappear. [Detailed guide](../../patterns/digit-reversal.md).

### Repeated Division

Prove progress from the strictly shrinking quotient; the accumulator determines which problem is being solved. [Detailed guide](../../patterns/repeated-division.md).

## Edge cases

Zero gives [0] for extraction and 0 for reversal. Negative values retain sign only in numeric reversal. -1200 keeps both zero positions in the returned array but reverses to -21. Long.MIN_VALUE is a valid input and its reversal fits; other long inputs can have an unrepresentable reversal. Null does not apply to primitive parameters.

## Common mistakes

Do not remove signs by overflowing abs. Do not use while(value > 0) for an all-signed contract. Do not call extraction in normal reading order unless you actually reverse the output array. Do not copy the throwing long method into a judge that requires int-only state and a zero sentinel.

## Practice problems

### Easy

- [Add Digits](../../problem-sets/add-digits.md). Extraction updates a sum rather than building a reversal.

### Medium

- [Reverse Integer](../../problem-sets/reverse-integer.md). Signed remainder, integer-only range prechecks and the required zero-on-overflow rule.

## Revision notes

Name the representation, sign policy, output order and overflow behaviour first. Division proves progress. The state you retain determines whether the loop extracts, counts, aggregates or reverses.

## Interview questions

Why is abs(remainder) safe when abs(input) is not? Which zeroes disappear in numeric reversal? Why does checking after a multiply overflow fail? How would an input such as 00120 change the required API?

## Related concepts

[Count digits](02-count-digits.md) | [Palindrome decisions](03-palindrome-numbers.md)

Checked mathematical and Java references.

[Topic index](../README.md) | [Repository root](../../README.md)
