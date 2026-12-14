# Palindrome Number

Easy. LeetCode 9. [Verified problem](https://leetcode.com/problems/palindrome-number/).

## Contract

Given a signed int, decide whether its canonical decimal representation is a palindrome. Negative inputs fail, zero succeeds, and a nonzero trailing-zero input cannot match its first digit. The main arithmetic solution avoids string conversion.

## Pattern recognition

The output is boolean symmetry, not a reversed numeric value. That permits comparing two halves. If the representation is already a string, outer-to-inner character comparison is equally natural.

## Straightforward baseline

Convert the nonnegative number to a string and compare mirrored characters. DigitPatterns.palindromeString implements and tests that baseline. It is O(d) time and O(d) extra conversion storage. Building a complete reversed int instead raises an unnecessary overflow problem.

## Hints in increasing detail

1. Reject negatives and nonzero multiples of ten first.
2. Move trailing digits into a reversed suffix until the unprocessed prefix is no larger.
3. Compare equal halves for even length. For odd length, divide the reversed suffix by ten once to ignore the middle digit.

## Original solution and correctness

The helper palindromeHalf transfers exactly one suffix digit at a time. For an even palindrome, the prefix and reversed suffix meet as equal integers. For an odd palindrome, the reversed suffix has the central digit appended; removing that final digit gives the matching half. Conversely, either equality certifies all paired digits. The sign and trailing-zero guards rule out representations where the midpoint logic alone could accept the wrong contract.

## Runnable Java implementation

```java
  public static boolean isPalindrome(int value) {
    return DigitPatterns.palindromeHalf(value);
  }
```

Use [DigitPractice.java](../03-basic-mathematics/src/main/java/atlas/math/DigitPractice.java) and the complete [DigitPatterns.java helper](../03-basic-mathematics/src/main/java/atlas/math/DigitPatterns.java). The course class is a compiled library, not a pasted judge class. For a judge submission, keep the required Solution class and method signature and include the helper logic. No submission or personal solve claim is made.

## Detailed dry run

1221 produces (prefix,suffix) = (122,1), then (12,12), so it passes. 12321 ends at (12,123); suffix / 10 is 12, so it passes after ignoring the middle 3. 10 is rejected before the loop. -121 is rejected because the sign is part of the official signed-number contract.

## Decision diagram

![Diagram: palindrome number](diagrams/palindrome-number.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["negative, or nonzero<br/>with trailing zero?<br/>return false"] -->|otherwise| B["reverse suffix<br/>until reaching the midpoint"]
 B --> C["return prefix equals suffix<br/>OR prefix equals suffix / 10"]
 C --> D["first equality covers even length<br/>second ignores an odd middle digit"]
```

</details>

[Editable source](diagrams/palindrome-number.mmd).

## Complexity and tradeoffs

The helper takes O(d) time and O(1) auxiliary state. Its reversed suffix grows at most one decimal position beyond the midpoint; for int inputs this stays safely within int. The wrapper delegates to that compiled helper. Its complete source is linked below, not hidden behind an untested snippet.

## Boundary checks and mistakes

Official 121/-121/10 examples, zero, odd/even lengths, integer boundaries and near-limit palindromes are covered. Exhaustive and seeded differential tests compare arithmetic and string approaches. Forgetting the trailing-zero guard makes 10 a useful failure witness.

## Related material

[Palindrome note](../03-basic-mathematics/notes/03-palindrome-numbers.md) | [Arithmetic half reversal](../patterns/reverse-number-palindrome.md) | [String two pointers](../patterns/digit-string-two-pointers.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
