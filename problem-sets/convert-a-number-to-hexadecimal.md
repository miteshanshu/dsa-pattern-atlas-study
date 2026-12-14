# Convert a Number to Hexadecimal

Easy. LeetCode 405. [Verified official problem](https://leetcode.com/problems/convert-a-number-to-hexadecimal/).

## Contract

Convert a signed 32-bit int to lowercase hexadecimal. Negative inputs use their 32-bit two's-complement representation. The answer has no leading zeroes unless the entire answer is 0. The official input is the full range -2^31 through 2^31-1. The statement forbids a built-in library method that directly performs the conversion. Our implementations below use manual arithmetic or bit extraction; Integer.toHexString is used only as a separate test oracle.

The official examples are 26 returning `1a` and -1 returning eight f characters. Ordinary signed base-sixteen formatting of -1 would return -1, which is the wrong contract for this problem.

## Pattern recognition

Hexadecimal has sixteen digit values and each corresponds to exactly four bits. The output is a fixed 32-bit pattern interpreted without a sign, not a minus followed by magnitude. This makes a low-four-bit mask a direct digit extraction and an unsigned right shift a progress step. The width question must be settled before borrowing a generic signed formatter.

## Straightforward arithmetic approach

Mask the int into a nonnegative long so it represents the unsigned 32-bit value. Then use the original manual quotient/remainder formatter:

```java
  public static String hexByDivision(int value) {
    long unsigned = value & 0xffff_ffffL;
    return RadixConversion.toBase(unsigned, 16);
  }
```

The long constant keeps the mask 64-bit while retaining only the low 32 bits. Negative -1 becomes 2^32-1, which fits long. [RadixConversion.java](../03-basic-mathematics/src/main/java/atlas/math/RadixConversion.java) does not delegate to a built-in number formatter. This approach is valid under the stated library restriction and has the same output-size time order as nibble extraction. No asymptotic speed claim is made between them.

## Hints in increasing detail

1. Distinguish the mathematical signed value from the 32 bits stored in the int.
2. The low nibble, value &15, is a digit index 0..15. Retain that digit before shifting.
3. Use >>>4 so zeroes enter from the top. An arithmetic right shift of a negative value would retain sign bits and could prevent termination.

## Original solution and correctness

After k iterations, the builder contains the lowest k nibbles of the original 32-bit pattern in reverse order. Masking selects exactly the next nibble. The unsigned shift discards it and fills the top with zeroes, so the remaining value contains precisely the unprocessed bits. After at most eight iterations all original bits are consumed. Reversal restores the required most-significant-first order.

For a nonzero input, the loop stops once the remaining higher nibbles are zero. It therefore does not emit extra leading zeroes. For zero, the do-while form emits exactly one zero. Every negative int has a set top bit, so it requires all eight nibbles, without a minus sign. The alphabet supplies lowercase letters by construction.

## Runnable Java implementation

```java
  public static String hexByBits(int value) {
    int remaining = value;
    StringBuilder reversed = new StringBuilder();
    do {
      reversed.append(HEX_DIGITS.charAt(remaining & 15));
      remaining >>>= 4; // Fill with zeroes, not copies of a negative sign bit.
    } while (remaining != 0);
    return reversed.reverse().toString();
  }
```

Keep [RadixPractice.java](../03-basic-mathematics/src/main/java/atlas/math/RadixPractice.java), including HEX_DIGITS. Run `mvn -pl 03-basic-mathematics -am test`. A judge uses the required Solution/toHex wrapper and the same alphabet; this course method is not a personal submission claim. Neither this method nor its arithmetic alternative calls a direct built-in conversion.

## Detailed dry run

For -26, the 32-bit pattern is ffffffe6. The first low digit is 6 and the remaining bits after >>>4 are `0ffffffe`. The second digit is e and the remaining bits become `00ffffff`. Six more f digits consume the rest. The builder is `6effffff`; reversing gives ffffffe6.

The remaining column uses padded hexadecimal only to show the fixed-width trace. Those padding zeroes are not added to the returned answer.

| step | digit | remaining |
|---|---|---|
|0|not yet|ffffffe6|
|1|6|0ffffffe|
|2|e|00ffffff|
|3..8|six f|00000000|

For 26, digits a then 1 reverse to `1a`. For -1, all eight nibbles are f. For Integer.MIN_VALUE, the first seven consumed digits are zero and the final one is 8, producing 80000000. An arithmetic >> would not follow this zero-fill trace for a negative number.

## Diagram

![Diagram: convert a number to hexadecimal](diagrams/convert-a-number-to-hexadecimal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["int -26<br/>32-bit pattern ffffffe6"] --> B["take digit 6, unsigned shift<br/>remaining 0ffffffe"]
 B --> C["take digit e, unsigned shift<br/>remaining 00ffffff"]
 C --> D["take six more f digits<br/>remaining zero"]
 D --> E["reverse 6effffff<br/>output ffffffe6"]
```

</details>

[Editable source](diagrams/convert-a-number-to-hexadecimal.mmd).

## Complexity and tradeoffs

The actual 32-bit API uses at most eight iterations and eight output characters, so its bounds are constant. In a growing W-bit model, it takes O(W) bit-group steps and O(W) builder/output characters for fixed four-bit groups. The arithmetic alternative takes one division step per hexadecimal digit and also retains its output. A shorter loop is not proof of faster measured execution, and no benchmark result is invented.

Widening the negative int directly to long sign-extends it and changes the raw width. Either keep int with unsigned shifts or apply the explicit 32-bit mask. A 64-bit unsigned formatter without that mask would produce sixteen hex digits for -1, not eight.

## Boundary checks and mistakes

Tests cover both official examples, zero, signed extrema, every single set-bit position, nibble transitions, a dense signed range and 10000 seeded ints. Both manual methods match Integer.toHexString, and canonical-output checks independently verify the recovered unsigned value, lowercase alphabet, absence of leading zeroes and at most eight digits.

Do not use >> for unsigned progress, use a signed-long formatter on the negative value, reverse only some digits, emit an empty string for zero, or put the oracle's direct conversion inside the solution. The source's 32-bit limit is part of the required answer, not a detail to discard.

## Related material

[Number Systems](../03-basic-mathematics/notes/13-number-systems.md) | [Signed value versus fixed-width bits](../comparisons/signed-radix-vs-fixed-width-hex.md) | [Base conversion](../patterns/base-conversion.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
