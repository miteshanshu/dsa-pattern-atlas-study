# Reverse Integer

Medium. LeetCode 7. [Verified problem](https://leetcode.com/problems/reverse-integer/).

## Contract

Reverse a signed 32-bit integer. Return zero when the mathematical reversal lies outside int. The official statement explicitly forbids 64-bit production state. Our int-only method follows that condition; wider arithmetic appears only in independent tests.

## Pattern recognition

Digits are consumed from the right and appended to a running result. The main pattern is guarded arithmetic: prove that the next multiply-and-add is safe before executing it. The general throwing long reversal in DigitPatterns has a different contract.

## Straightforward baseline

A string reversal still needs sign handling and range checking. A long accumulator would simplify detection, but is not permitted for this problem. Neither is a valid excuse to omit the official restriction.

## Hints in increasing detail

1. Keep the signed remainder instead of negating a possibly minimum input.
2. The next result is answer * 10 + digit. Compare answer with the int limit divided by ten first.
3. At the exact boundary, the final allowed positive digit is 7 and negative digit is -8. Return zero before doing an unsafe update.

## Original solution and correctness

Each step removes one signed remainder and appends it. The positive quotient boundary is 214748364, and its last permitted digit is 7. The negative boundary is -214748364, whose last permitted digit is -8. Crossing either condition means the new value cannot fit, so the method returns zero before multiplication. Otherwise the update stays representable and the consumed-prefix reversal invariant is preserved. On termination the quotient is zero and every digit has been consumed.

## Runnable Java implementation

```java
  public static int reverse(int value) {
    int answer = 0;
    while (value != 0) {
      int digit = value % 10;
      value /= 10;
      if (answer > Integer.MAX_VALUE / 10 || (answer == Integer.MAX_VALUE / 10 && digit > 7))
        return 0;
      if (answer < Integer.MIN_VALUE / 10 || (answer == Integer.MIN_VALUE / 10 && digit < -8))
        return 0;
      answer = answer * 10 + digit;
    }
    return answer;
  }
```

Use [DigitPractice.java](../03-basic-mathematics/src/main/java/atlas/math/DigitPractice.java) and the complete [DigitPatterns.java helper](../03-basic-mathematics/src/main/java/atlas/math/DigitPatterns.java). The course class is a compiled library, not a pasted judge class. For a judge submission, keep the required Solution class and method signature and include the helper logic. No submission or personal solve claim is made.

## Detailed dry run

For -123, the successive (remaining,answer) pairs are (-12,-3), (-1,-32), (0,-321). For 120, the first appended zero leaves the accumulator at zero and the final answer is 21. For 1534236469, a guard rejects an append rather than returning a wrapped value.

## Decision diagram

![Diagram: reverse integer](diagrams/reverse-integer.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["input 1534236469"] --> B["after nine consumed digits<br/>answer 964632435"]
 B --> C["next digit 1<br/>answer exceeds 214748364"]
 C --> D["guard rejects before multiply<br/>return required sentinel 0"]
```

</details>

[Editable source](diagrams/reverse-integer.mmd).

## Complexity and tradeoffs

O(d) time for d decimal positions, O(1) auxiliary space. The submitted algorithm uses only int state. Tests use a long/string oracle over 10000 seeded random ints; a test oracle does not change the submitted numeric-width contract.

## Boundary checks and mistakes

Tests include both integer limits, both signs, zero, trailing zeroes, near-boundary valid results and positive/negative overflows. Checking after an overflowing multiplication, taking abs(Integer.MIN_VALUE), or returning a truncated long cast would violate the contract.

## Related material

[Digit reversal](../patterns/digit-reversal.md) | [Digit manipulation note](../03-basic-mathematics/notes/01-digit-manipulation.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
