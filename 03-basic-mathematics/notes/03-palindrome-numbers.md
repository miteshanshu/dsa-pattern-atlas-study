# Palindrome Numbers

## Central idea

A numeric palindrome has the same decimal digits from both ends. The important pattern choice is whether I need a reversed value or only a yes/no symmetry decision. A decision can compare less state than a full reversal would construct.

## Why this concept exists

This separates two common approaches to the same contract. Two pointers expose the symmetry directly on text. Arithmetic half reversal avoids allocating the text and avoids overflowing a full reversed int. Both still need the same policy for negative values and zero.

## Prerequisites

Read [digit manipulation](01-digit-manipulation.md) for remainder, division and the distinction between a numeric result and a digit sequence. Basic array-style indices support the string comparison.

## Core explanation

### Reverse Number

The full-reversal baseline consumes every digit, then compares the result with the original. A full int reversal can overflow, so its arithmetic must be guarded or widened when the contract permits it. A palindrome decision does not need that whole result.

The selected arithmetic method first rejects negatives and nonzero multiples of ten. Then it transfers one last digit at a time into reversedHalf until the unprocessed prefix is no greater than that reversed suffix. Equal halves identify an even-length palindrome. For odd length, dividing reversedHalf by ten removes the central digit before comparison. The guard is essential: without it, 10 could incorrectly pass the odd-middle comparison.

### Two Pointers on Digit Strings

Convert a nonnegative int to its canonical decimal string. Compare left and right characters, then move inward. The invariant says every pair outside the remaining interval already matches. A mismatch proves failure immediately. This uses O(d) newly allocated string storage even though the two indices themselves use constant space.

## Visual explanation

![Diagram: 03 palindrome numbers](../diagrams/03-palindrome-numbers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["even-length example: 1221<br/>prefix 1221; suffix 0"] --> B["move one digit<br/>prefix 122; suffix 1"]
 B --> C["move another digit<br/>prefix 12; suffix 12"]
 C --> D["equal halves<br/>return true"]
 D -. "contrast a boundary" .-> E["input 10 is rejected first<br/>nonzero trailing zero"]
```

</details>

[Editable source](../diagrams/03-palindrome-numbers.mmd).

## Step-by-step working

For 12321, arithmetic states (prefix,reversedHalf) are (1232,1), (123,12), (12,123). The middle digit is the final 3 in reversedHalf. Removing it gives 12, matching the prefix. For 1231, string pointers accept the outer pair 1/1 but reject the inner pair 2/3.

## Brute-force approach

Full reversal is a useful first model but builds more information than the boolean answer requires. String conversion plus two-pointer comparison is a clear independently structured baseline. It does not require numeric overflow arithmetic, but it does allocate the decimal representation.

## Improved approach

Half reversal stops near the midpoint and uses constant auxiliary state. For a nonnegative int, the reversed part grows at most one digit beyond the midpoint, at most six decimal digits, so its multiplication by ten remains safe. This range proof belongs to the int API, not to every possible numeric type.

## Java implementation

```java
  public static boolean palindromeHalf(int value) {
    if (value < 0 || (value != 0 && value % 10 == 0)) return false;
    int reversedHalf = 0;
    while (value > reversedHalf) {
      reversedHalf = reversedHalf * 10 + value % 10;
      value /= 10;
    }
    return value == reversedHalf || value == reversedHalf / 10;
  }

  public static boolean palindromeString(int value) {
    if (value < 0) return false;
    String digits = Integer.toString(value);
    int left = 0;
    int right = digits.length() - 1;
    while (left < right) {
      if (digits.charAt(left) != digits.charAt(right)) return false;
      left++;
      right--;
    }
    return true;
  }
```

Keep the class and helpers from [DigitPatterns.java](../src/main/java/atlas/math/DigitPatterns.java). [DigitPractice.java](../src/main/java/atlas/math/DigitPractice.java) has problem-shaped entry points. Run `mvn -pl 03-basic-mathematics -am test` from the root. The method excerpts are not separate standalone classes.

## Detailed dry run

| input | terminal arithmetic state | result |
|---|---|---|
| 1221 | prefix 12, reversedHalf 12 | even match |
| 12321 | prefix 12, reversedHalf 123 | discard central 3 |
| 10 | rejected before loop | false |
| 0 | prefix 0, reversedHalf 0 | true |

The text approach compares mirrored indices without changing the input number. The arithmetic approach changes only its local primitive copy.

## Complexity analysis

Both approaches take O(d) time for d decimal digits. Half reversal uses O(1) auxiliary space. The numeric-to-string method uses O(d) extra space for the generated representation; its pointer loop alone is O(1) workspace. A pre-existing string would have a different allocation accounting.

## Problem-solving patterns

### Reverse Number

Reverse a suffix only as far as the decision requires. Keep even- and odd-length comparisons distinct. [Detailed guide](../../patterns/reverse-number-palindrome.md).

### Two Pointers on Digit Strings

Reject a mismatched mirrored pair and shrink the unchecked interval only after equality. [Detailed guide](../../patterns/digit-string-two-pointers.md).

## Edge cases

Negatives fail, including Integer.MIN_VALUE. Zero and every nonnegative single digit pass. Nonzero trailing-zero values fail. Test odd/even lengths, near-limit palindromes such as 2147447412 and mismatches near the middle. Tests compare the methods exhaustively from -1000 through 100000 and on 10000 seeded random ints.

## Common mistakes

Do not remove the negative sign and answer a different question. Do not always drop a middle digit from an even-length number. Do not label the string method constant-space after allocating the string. Do not claim the arithmetic method returns the complete reversal.

## Practice problems

### Easy

- [Palindrome Number](../../problem-sets/palindrome-number.md). Compare two correct implementations under the signed-int contract, then justify the arithmetic space improvement.

### Medium

- [Reverse Integer](../../problem-sets/reverse-integer.md). Contrast a required reversed output with a palindrome decision and its different overflow needs.

## Revision notes

Check signs and trailing zeroes first. Equal halves cover even length; discarding one suffix digit covers odd length. Choose string pointers when the representation is already text, numeric halves when conversion is not wanted.

## Interview questions

Why does 10 need an early rejection? Which digit is removed for odd length? Why can the half-reversal accumulator stay int? What changes if the input is the string 00100 rather than the number 100?

## Related concepts

[Digit manipulation](01-digit-manipulation.md) | [Numeric and string comparison guide](../../comparisons/digit-iteration-vs-formulas-and-strings.md)

Checked mathematical and Java references.

[Topic index](../README.md) | [Repository root](../../README.md)
