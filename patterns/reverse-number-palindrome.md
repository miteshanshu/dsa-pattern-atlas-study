# Comparing a number with its reversed half

## Central idea

For a numeric palindrome decision, reverse only the consumed suffix until it meets the unprocessed prefix. Compare the two halves instead of requiring a full reversed int.

## Why it works

Each append transfers one trailing digit into reversedHalf. Before meeting, the unprocessed prefix is longer than or numerically ahead of the reversed suffix. At the stop, an even-length palindrome has equal halves. For odd length, reversedHalf has the central digit at its end, so discard it with division by ten. Negative signs are excluded, and a nonzero trailing zero cannot match a nonzero first digit.

## Recognition clues

The input is an integer, the output is a boolean palindrome test, and conversion to a string may be disallowed or unnecessary. A full reversed result is more information than the decision needs.

## Preconditions

This method takes signed int, not arbitrary long. Negative inputs return false, zero returns true, and positive multiples of ten return false before the loop. These checks are part of the proof.

## Typical problem types

Palindrome Number and related numeric symmetry checks. This is a decision pattern, not a replacement for a function that must return all reversed digits.

## Template implementation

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
```

This is an exact method excerpt from [DigitPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/DigitPatterns.java). Keep the owning class and its helpers, including the threshold table where used. Run `mvn -pl 03-basic-mathematics -am test` from the root. The excerpt alone is not a standalone class.

## Worked example

For 1221, the first step leaves prefix 122 and suffix 1; the second leaves prefix 12 and suffix 12. Equality proves the palindrome. For 12321 the terminal pair is prefix 12 and suffix 123, and 123/10 equals 12.

## Step-by-step dry run

On 12321: (1232,1), then (123,12), then (12,123). The loop stops because 12 is no longer greater than 123. Dropping the middle digit 3 gives suffix 12, which matches the prefix.

## Pattern-specific diagram

![Diagram: reverse number palindrome](diagrams/reverse-number-palindrome.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["12321<br/>prefix whole; reversed suffix 0"] --> B["prefix 1232<br/>suffix 1"]
 B --> C["prefix 123<br/>suffix 12"]
 C --> D["prefix 12<br/>suffix 123; stop"]
 D --> E["odd middle digit is 3<br/>123 / 10 = 12"]
 E --> F["halves match: true"]
```

</details>

[Editable source](diagrams/reverse-number-palindrome.mmd).

## Complexity

O(d) time with about half the decimal positions processed and O(1) auxiliary state. For nonnegative int, the reversed part grows at most one position beyond the midpoint, at most six digits, so the int accumulator is safe. Do not generalise that range proof without rechecking the input type.

## Common variants

Full reversal is a simpler conceptual baseline if a suitable overflow policy is available. For odd lengths, compare after removing the central digit; for even lengths, do not remove it.

## Common mistakes

Without the trailing-zero guard, 10 can incorrectly pass the odd-length comparison. Comparing only equality misses odd-length palindromes. Applying the sign of a negative integer to an absolute-value palindrome changes the required problem.

## Failure conditions

This method does not preserve input text, leading zeroes or an explicit plus sign. It also cannot return the complete reversal because it deliberately stops halfway.

## Alternative patterns

Use two pointers on an existing string or when clarity matters more than the small allocation. Use checked full reversal only for an actual reversal output contract.

## Practice problems

[Palindrome Number, Easy](../problem-sets/palindrome-number.md). The original solution compares both approaches and explains why the half reversal needs no wider primitive.

## Related patterns

[Digit-string two pointers](digit-string-two-pointers.md) | [Full digit reversal](digit-reversal.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
