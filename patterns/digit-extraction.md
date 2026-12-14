# Extracting decimal digits without losing the signed minimum

## Central idea

Read the last decimal digit with remainder, remove it with division, and decide whether to store the digit or only update an aggregate. The sign policy belongs to the contract, not to an unchecked absolute-value call.

## Why it works

Java division truncates toward zero. At each step, remaining = 10 * quotient + remainder, with remainder between -9 and 9. Taking the absolute value of that small remainder is safe even when the original input is Long.MIN_VALUE. Each stored value is therefore the next magnitude digit, least significant first.

## Recognition clues

The statement asks for a digit sum, digit frequencies, a digit-power sum or a transformed decimal representation. Start by checking whether digit order and zeroes must survive.

## Preconditions

This template accepts every signed long. Zero has the one-digit representation [0]. A minus sign is not a magnitude digit. This is integer-value processing, not preservation of an input string with leading zeroes.

## Typical problem types

Digit histograms, Armstrong checks, magnitude digit arrays and arithmetic reversal. For an aggregate-only question, consume digits directly instead of allocating an array.

## Template implementation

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
```

This is an exact method excerpt from [DigitPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/DigitPatterns.java). Keep the owning class and its helpers, including the threshold table where used. Run `mvn -pl 03-basic-mathematics -am test` from the root. The excerpt alone is not a standalone class.

## Worked example

For -1200, the stored digits are [0,0,2,1]. Reconstructing with decimal places gives 0 + 0 + 200 + 1000 = 1200. The returned order is deliberately opposite to normal reading order.

## Step-by-step dry run

Remaining -1200 gives remainder 0 and quotient -120. The next remainder is 0, then -2, then -1. Absolute values produce 0,0,2,1. The last quotient is zero, so all four positions are consumed.

## Pattern-specific diagram

![Diagram: digit extraction](diagrams/digit-extraction.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["remaining = -1200"] --> B["remainder 0<br/>store 0; remaining -120"]
 B --> C["remainder 0<br/>store 0; remaining -12"]
 C --> D["remainder -2<br/>store 2; remaining -1"]
 D --> E["remainder -1<br/>store 1; remaining 0"]
 E --> F["output magnitude digits<br/>least first: 0, 0, 2, 1"]
```

</details>

[Editable source](diagrams/digit-extraction.mmd).

## Complexity

Two passes count and extract d digits, so time is O(d). The returned array uses O(d) output space. Indices, quotient and remainder use O(1) extra workspace. For this long API, d is at most 19; no arbitrary-precision cost claim is implied.

## Common variants

Accumulate a sum, populate ten frequency bins, or change the radix with a matching remainder/division pair. A most-significant-first output needs reversal or a different traversal.

## Common mistakes

Do not call Math.abs on the complete minimum signed long. Do not drop zeroes from an array merely because leading zeroes in a numeric result would disappear. Do not count the minus sign as a digit.

## Failure conditions

An integer value cannot preserve a supplied representation such as 00120. If those leading zeroes matter, accept and validate a string. A loop that never changes the quotient does not terminate.

## Alternative patterns

Use character traversal for an existing digit string. Use a running aggregate rather than this output array when only a sum or count is required.

## Practice problems

[Armstrong Numbers, Easy](../problem-sets/armstrong-numbers.md), where every extracted digit contributes a kth power. [Add Digits, Easy](../problem-sets/add-digits.md) instead keeps only a running sum.

## Related patterns

[Repeated division](repeated-division.md) | [Digit powers](digit-power-calculation.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
