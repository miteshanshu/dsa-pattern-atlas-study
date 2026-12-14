# Base conversion preserves value, not spelling

## Central idea

A positional representation is a sequence of digits weighted by powers of its base. Formatting extracts those positions from right to left. Parsing combines them from left to right. The invariant, not the appearance of the symbols, decides which loop is correct.

## Why it works

For formatting, `n=b*q+r` separates the least-significant digit from its remaining prefix. For parsing, appending digit d to a prefix value v gives `v*b+d`. Applying that rule repeatedly evaluates the full place-value polynomial. A sign is handled separately; it is not another digit.

## Recognition clues

A problem names a target base, asks what a digit string means, or compares representations of the same integer. Ask whether leading zeroes or exact spelling must be preserved, whether negative values have a minus or a fixed bit width, and whether the value fits the chosen primitive type. Those clues establish the contract before implementation.

## Preconditions

The course signed API uses bases 2..36 and values in the signed-long range. Formatting emits lowercase canonical text with a minus only for a negative value. Parsing accepts optional ASCII plus/minus, mixed ASCII letter case and leading zeroes. It rejects other characters and range overflow. No whitespace, decimal-point, special-prefix or arbitrary-size-integer interpretation is promised.

## Typical problem types

Signed base-seven output, binary/octal/hexadecimal value conversion, bounded numeral validation and cross-base normalisation. A fixed-width bit display is related but different: a negative int's raw 32-bit hexadecimal output does not have a leading minus.

## Template implementation

```java
  public static long fromBase(String text, int radix) {
    requireRadix(radix);
    if (text == null || text.isEmpty()) throw new IllegalArgumentException("digits required");
    char first = text.charAt(0);
    boolean negative = first == '-';
    int index = negative || first == '+' ? 1 : 0;
    if (index == text.length()) throw new IllegalArgumentException("sign needs digits");
    long limit = negative ? Long.MIN_VALUE : -Long.MAX_VALUE;
    long beforeMultiply = limit / radix;
    long result = 0;
    for (; index < text.length(); index++) {
      int digit = asciiDigit(text.charAt(index));
      if (digit < 0 || digit >= radix) throw new IllegalArgumentException("invalid ASCII digit");
      if (result < beforeMultiply) throw new ArithmeticException("signed long overflow");
      result *= radix;
      if (result < limit + digit) throw new ArithmeticException("signed long overflow");
      result -= digit;
    }
    return negative ? result : -result;
  }
```

Exact method: [RadixConversion.java](../03-basic-mathematics/src/main/java/atlas/math/RadixConversion.java). Keep the class, radix check and ASCII classifier. The same class provides signed formatting and cross-base conversion. This excerpt is not standalone. Run `mvn -pl 03-basic-mathematics -am test`.

## Worked example

The numeral 146 in base seven represents 83. Ordinary positive accumulation would visit 1, 11, 83. The implementation stores the negatives -1, -11, -83 so the minimum long remains representable. With no minus in the input, its final negation returns 83. Input -146 instead returns -83 directly.

## Step-by-step dry run

Start at zero with limit=-Long.MAX_VALUE. Reading 1 multiplies zero by seven and subtracts one. Reading 4 turns -1 into -11. Reading 6 turns -11 into -83. Each multiplication is guarded by limit/radix, and each subtraction by limit+digit. These guards establish that the next primitive value is safe before producing it.

## Pattern-specific diagram

![Diagram: base conversion](diagrams/base-conversion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["parse 146 in base 7<br/>accumulator zero"] --> B["read 1<br/>0 times 7 minus 1 = -1"]
 B --> C["read 4<br/>-1 times 7 minus 4 = -11"]
 C --> D["read 6<br/>-11 times 7 minus 6 = -83"]
 D --> E["no input minus<br/>return 83"]
```

</details>

[Editable source](diagrams/base-conversion.mmd).

## Complexity

Parsing n characters takes O(n) fixed-width work and O(1) auxiliary scalar space. A signed formatter producing d digits takes O(d) time, O(d) builder storage and O(d) returned text. Cross-base conversion takes O(n+d) time. A leading-zero prefix can make n large even when d is one; using the output size for parsing would undercount the work.

## Common variants

For formatting, keep the work nonpositive and reverse retained remainders to handle Long.MIN_VALUE without abs. For a raw 32-bit hexadecimal contract, mask into a nonnegative long or use unsigned nibble shifts. Arbitrary-size values need wider arithmetic or string-based conversion. Fractional conversion has separate termination and precision questions.

## Common mistakes

Treating a character's code point as its digit value, accepting a digit at least as large as the base, losing a remainder, reversing the sign incorrectly, or detecting overflow only after it occurred. A prefix-looking sequence is not automatically syntax. The text `0b10` consists entirely of valid hexadecimal digits. The caller's explicit base still controls interpretation.

## Failure conditions

A primitive bridge fails when the mathematical integer does not fit long. Canonical formatting cannot preserve the original leading zeroes, plus sign or letter case. Negative bases, unary and fractional numerals are outside this API. Parsing is deliberately ASCII-only, unlike the broader Character.digit-based Java API; comparisons use only their shared domain.

## Alternative patterns

Use a character scan when the value is too large to fit but only a property or remainder is required. Use BigInteger when the exact wider integer is needed. Use bit grouping when the required contract is a fixed-width binary pattern. A division loop cannot repair an incorrectly chosen representation contract.

## Practice problems

[Base 7, Easy](../problem-sets/base-7.md) uses signed quotient/remainder formatting. [Convert a Number to Hexadecimal, Easy](../problem-sets/convert-a-number-to-hexadecimal.md) forces a different negative-output interpretation and forbids a direct built-in conversion in the solution. Test oracles remain separate from solution code.

## Related patterns

[Repeated division](repeated-division.md) | [Digit extraction](digit-extraction.md) | [Signed value versus bits](../comparisons/signed-radix-vs-fixed-width-hex.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
