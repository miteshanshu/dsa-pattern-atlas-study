# Signed radix output or fixed-width hexadecimal bits?

## Shared characteristics

Both produce positional text, use an alphabet of digit values and must handle zero. At base sixteen, a quotient/remainder step and a four-bit extraction can identify related digits. The shared mechanics do not decide how negative input should be interpreted.

## Fundamental difference

Signed mathematical formatting preserves the integer's value and writes a minus before its magnitude. A fixed-width bit formatter instead displays the unsigned value of exactly W stored bits. A negative two's-complement pattern then represents a large nonnegative unsigned value. It has no leading minus in that output contract.

For the same int -1, signed base-sixteen text is -1. Its 32-bit hexadecimal pattern is ffffffff. A 64-bit raw pattern would instead have sixteen f digits. All three can be valid answers to different questions; they are not interchangeable spellings under one contract.

## Preconditions and explicit policies

The course signed converter accepts all longs with a base 2..36, rejects unsupported radices, emits lowercase canonical text and parses an optional ASCII sign. Its integer range is not arbitrary precision, and its ASCII parser is deliberately narrower than Character.digit-based Java parsing. Canonical output does not retain leading zeroes or an original plus sign.

The official hexadecimal adapter accepts the full int range, retains exactly 32 bits, emits lowercase with no extra leading zeroes and forbids a direct library conversion in its solution. Its negative answers require eight hex digits. The course Base 7 adapter instead checks the official magnitude bound and returns a signed mathematical numeral.

## Concrete implementation choice

If the contract asks for 32-bit unsigned bits but the helper formats signed long values, first widen through an explicit low 32-bit mask:

```java
  public static String hexByDivision(int value) {
    long unsigned = value & 0xffff_ffffL;
    return RadixConversion.toBase(unsigned, 16);
  }
```

The complete [RadixPractice.java](../03-basic-mathematics/src/main/java/atlas/math/RadixPractice.java) also contains the unsigned nibble loop. Keep [RadixConversion.java](../03-basic-mathematics/src/main/java/atlas/math/RadixConversion.java), whose quotient/remainder formatter is original manual code. Run `mvn -pl 03-basic-mathematics -am test`. Simply widening a negative int without the mask would sign-extend it, not select this unsigned value.

## Worked examples

For 26, both contracts produce `1a` because the sign bit is clear. Testing only positive values can therefore hide a contract error. For -1, masking gives 4294967295 and formatting that nonnegative value gives ffffffff. For Integer.MIN_VALUE, the 32-bit output is 80000000, while signed magnitude formatting gives -80000000. Zero is 0 under both policies, not an empty string.

For ordinary base-seven -7, the intended answer is -10. Taking an unsigned 32-bit interpretation first would change the numeric value and solve a different problem. I identify the intended meaning before treating bit tricks as an optimisation.

## Contract diagram

![Diagram: signed radix vs fixed width hex](diagrams/signed-radix-vs-fixed-width-hex.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph S["Signed mathematical value"]
 A["value -1, base 16"] --> B["sign then magnitude<br/>-1"]
 end
 subgraph U["Unsigned 32-bit pattern"]
 C["same int bits<br/>32 ones"] --> D["value 2^32 minus 1<br/>ffffffff"]
 end
 B ~~~ C
```

</details>

[Editable source](diagrams/signed-radix-vs-fixed-width-hex.mmd).

## Complexity and storage

Signed formatting takes O(d) fixed-width operations for d output digits, O(d) builder storage and O(d) returned characters. The int hexadecimal loop is bounded by eight nibbles. In a W-bit model its bit-group steps and output grow as O(W) for groups of four. Negative signed text can be short even when the raw pattern needs every group, so a comparison must not pretend both methods are producing the same output.

The parsing bridge additionally scans n input characters. Leading zeroes can make n much greater than the canonical result's length. A String result does not make temporary builder storage disappear.

## Strengths, weaknesses and alternatives

Signed formatting matches ordinary integer notation and supports multiple positive bases. It cannot preserve arbitrary raw widths or encode values beyond long. Unsigned bit extraction follows a fixed-width pattern exactly, but widening or choosing the wrong shift changes that pattern. Neither is a general fractional converter.

Use BigInteger or a string-based conversion when the exact integer exceeds the primitive range. Use a character scan or retained remainder when only a property is required and materialising the full value is unnecessary. A direct library formatter is a useful independent test oracle, subject to the original problem's solution restrictions.

## How I choose

I ask what must stay unchanged: the mathematical signed value or a particular number of bits. Then I set the base, sign rule, width, range and alphabet. Only after that do I choose arithmetic division or bit groups. [Base 7, Easy](../problem-sets/base-7.md) and [Convert a Number to Hexadecimal, Easy](../problem-sets/convert-a-number-to-hexadecimal.md) deliberately exercise the difference.

[Base conversion](../patterns/base-conversion.md) | [Repeated division](../patterns/repeated-division.md) | [Number Systems](../03-basic-mathematics/notes/13-number-systems.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
