# Number Systems

## Central idea

A number is a value. A numeral is how I write it. The text 101 represents five in base two and one hundred and one in base ten. Changing the base changes the symbols and place values, not the underlying integer.

## Why this concept exists

Binary fits bits, hexadecimal groups four bits per digit, and decimal fits ordinary arithmetic. A problem can ask for a signed mathematical value or the raw bits of a fixed-width machine integer. Those are different output contracts, especially for negative inputs. I settle that question before choosing a conversion loop.

## Prerequisites

Understand integer quotient and remainder, [digit extraction](../../patterns/digit-extraction.md), [decimal digit counting](02-count-digits.md), and Java's signed primitive range. In this note, the ordinary positional base is a positive integer. The runnable signed APIs support bases 2..36 and the full long range. Unary, negative bases and fractional conversion are not silently included in that API.

## Core explanation

### Base Conversion

In base b, a digit must have a value from zero through b-1. Places from right to left have weights 1, b, b^2 and later powers. Thus 146 in base seven means `1*49+4*7+6`, or 83. The familiar bases are binary 2, octal 8, decimal 10 and hexadecimal 16. Our digit alphabet is 0..9 followed by a..z, so a has value ten. A leading minus is a sign, not a digit with a negative place value.

There are two directions. To format an integer, divide by the target base and retain remainders from least significant to most significant. To parse a numeral, scan left to right and update the accumulated value by multiplying by the base and including the next digit. This second rule is the place-value polynomial evaluated incrementally, often called Horner's rule. [The dedicated guide](../../patterns/base-conversion.md) explains both contracts and recognition clues.

### Repeated Division

For a nonnegative integer n, the identity `n=b*q+r` with 0<=r<b reveals the last digit r. The quotient contains the earlier digits. Repeating gives digits in reverse order, so a formatter must retain and reverse them. Counting digits keeps only a counter; it can discard those remainders. The shared [Repeated Division guide](../../patterns/repeated-division.md) preserves the earlier decimal-counting example and adds this different output invariant.

Java division truncates toward zero. With a nonpositive working value and a positive base, the remainder is nonpositive and its negation is a valid digit index. Keeping the work nonpositive avoids forming an unrepresentable positive magnitude for Long.MIN_VALUE. The sign of the original input is retained separately.

### Values, bit patterns and fractions

Signed formatting of -1 in base sixteen returns -1. A 32-bit two's-complement hexadecimal question instead interprets the same bits as the unsigned value 2^32-1 and returns eight f characters. Do not replace that answer with a minus sign. Grouping bits also requires the intended width; widening a negative int with sign extension changes the raw 64-bit pattern.

Fractional places have weights 1/b, 1/b^2 and so on. Decimal 10.5 is binary 1010.1, but a terminating representation in one base need not terminate in another. The methods below are integer methods. They do not parse a decimal point, round a floating value, preserve leading zeroes, or convert an arbitrary-size integer beyond long.

## Visual explanation

![Diagram: 13 number systems](../diagrams/13-number-systems.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["83 in base 7<br/>working value -83"] --> B["remainder -6 gives digit 6<br/>quotient -11"]
 B --> C["remainder -4 gives digit 4<br/>quotient -1"]
 C --> D["remainder -1 gives digit 1<br/>quotient zero"]
 D --> E["reverse retained 6,4,1<br/>output 146"]
```

</details>

[Editable source](../diagrams/13-number-systems.mmd).

## Step-by-step working

For 83 in base seven, the implementation stores -83. Its remainder is -6, so the retained digit is 6 and the quotient becomes -11. The next digit is 4 with quotient -1. The final digit is 1 with quotient zero. The builder holds 641, which reverses to 146. A negative original -83 follows the same work values, appends the sign before reversal, and returns -146.

The official 100 becoming 202 example is useful but its palindrome hides a forgotten reversal. The 83 trace makes that bug visible. Zero uses one do-while iteration and returns the single digit 0.

## Brute-force approach

A deliberately slow formatter can find each quotient by repeatedly subtracting the base, retaining what remains. The runnable baseline caps the magnitude at 100000 before any absolute-value conversion. Its actual implementation is:

```java
  public static String formatBySubtraction(long value, int radix) {
    RadixConversion.requireRadix(radix);
    if (value < -SUBTRACTION_LIMIT || value > SUBTRACTION_LIMIT)
      throw new IllegalArgumentException("linear subtraction baseline cap exceeded");
    long magnitude = value < 0 ? -value : value; // Safe only after the explicit small cap.
    StringBuilder reversed = new StringBuilder();
    do {
      long quotient = 0;
      while (magnitude >= radix) {
        magnitude -= radix;
        quotient++;
      }
      reversed.append(DIGITS.charAt((int) magnitude));
      magnitude = quotient;
    } while (magnitude != 0);
    if (value < 0) reversed.append('-');
    return reversed.reverse().toString();
  }
```

For magnitude N and fixed base b, the total subtractions are bounded by N/b+N/b^2 and later terms, plus digit processing. This gives O(N/(b-1)+d) work for d output digits, rather than O(d) primitive divisions. The builder and returned text each need O(d) storage. The explicit small cap is a teaching runtime policy, not a restriction on the fast formatter.

[RadixBaselines.java](../src/main/java/atlas/math/RadixBaselines.java) also evaluates a numeral from right to left with exact BigInteger place values, then checks the final long range. It caps the entire text at 128 characters, including a sign. It performs O(n) wider-integer updates whose operands can grow to O(n log b) bits. A straightforward digitwise bit-cost model gives O(n^2 log b) work and O(n log b) retained bits, not O(n) constant-cost primitive work. The fast parser instead checks before each bounded primitive update. The baseline shares the ASCII classifier, so independent library oracles remain important.

## Improved approaches and correctness

Formatting replaces repeated subtraction with one quotient/remainder step per output digit. After k steps, the retained digits are exactly the lowest k base-b positions of the mathematical magnitude. The remaining quotient represents the positions not yet emitted. Division strictly decreases a nonzero magnitude, and reversing places the highest consumed position first. The negative workspace changes representation of the work, not that positional argument.

Parsing maintains a nonpositive accumulator for the already-read magnitude. Before multiplying by b, compare it with limit/b. Before subtracting digit d, compare the product with limit+d. These checks prevent overflow before it happens. The limit is Long.MIN_VALUE for a negative result and -Long.MAX_VALUE for a nonnegative result. Consequently negating the final accumulator is safe only on the nonnegative-output path, exactly where the code does it.

For decimal 9223372036854775808, the nonnegative-output limit rejects the final 8. The same magnitude after a leading minus is Long.MIN_VALUE and is accepted. Building a positive magnitude first would lose that distinction. Leading zeroes keep the accumulator zero rather than causing overflow merely because the text is long.

## Java implementation

```java
package atlas.math;

/** Signed integer representations, deliberately separate from fixed-width unsigned bits. */
public final class RadixConversion {
  private static final String DIGITS = "0123456789abcdefghijklmnopqrstuvwxyz";

  private RadixConversion() {}

  public static String toBase(long value, int radix) {
    requireRadix(radix);
    // The negative range has one extra value. Never form abs(Long.MIN_VALUE).
    long remaining = value > 0 ? -value : value;
    StringBuilder reversed = new StringBuilder();
    do {
      int digit = (int) -(remaining % radix);
      reversed.append(DIGITS.charAt(digit));
      remaining /= radix;
    } while (remaining != 0);
    if (value < 0) reversed.append('-');
    return reversed.reverse().toString();
  }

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

  public static String convert(String text, int sourceRadix, int targetRadix) {
    requireRadix(sourceRadix);
    requireRadix(targetRadix);
    return toBase(fromBase(text, sourceRadix), targetRadix);
  }

  static void requireRadix(int radix) {
    if (radix < 2 || radix > 36) throw new IllegalArgumentException("radix must be 2..36");
  }

  static int asciiDigit(char c) {
    if (c >= '0' && c <= '9') return c - '0';
    if (c >= 'a' && c <= 'z') return c - 'a' + 10;
    if (c >= 'A' && c <= 'Z') return c - 'A' + 10;
    return -1;
  }
}
```

This is the complete [RadixConversion.java](../src/main/java/atlas/math/RadixConversion.java). Run `mvn -pl 03-basic-mathematics -am test`. The [demo](../src/main/java/atlas/math/RadixConversionDemo.java) prints signed, cross-base, minimum-long and fixed-width examples. Complete baselines and official adapters remain separate compiled classes.

## Detailed dry run

For parsing 146 in base seven, a is the actual nonpositive accumulator. The input has no minus, so return the negated accumulator at the end.

| digit | a before | a after |
|---|---|---|
|1|0|-1|
|4|-1|-11|
|6|-11|-83|

Each update is `a*b-digit`. The represented magnitude progresses 1, 11, 83. For input -146, the same accumulator is returned directly, giving -83. Formatting and parsing therefore travel through related place values in opposite directions, not through identical intermediate variables.

## Complexity analysis

For d output digits, formatting takes O(d) fixed-width operations. Its builder needs O(d) auxiliary characters and the returned String needs O(d) characters. For n input characters, parsing takes O(n) time and O(1) auxiliary scalar space, excluding the input. Cross-base conversion takes O(n+d) time and O(d) builder/output storage. Leading zeroes can make n much larger than the canonical output length, so those sizes should not be conflated.

A long magnitude needs at most 64 binary digits; its signed text can need 65 characters. These fixed API bounds do not justify dropping builder storage from the algorithm explanation. The separate 32-bit hexadecimal adapter consumes at most eight nibbles. For a growing W-bit analogue, that work and output grow with W.

## Problem-solving patterns

### Base Conversion

Recognise a change of positional representation, then fix the source base, target base, sign, range, alphabet and output width. Parse left to right; format least-significant digit first and reverse. A direct conversion through long fails if the exact value lies outside that range, even if the requested textual conversion is mathematically valid.

### Repeated Division

Use the quotient as a decreasing measure and the remainder only when the output needs that position. A divisor of one does not make progress. Counting, reconstructing and formatting have different retained state. [Dedicated contextual guide](../../patterns/repeated-division.md).

## Edge cases

Handle zero, negative inputs, Long.MIN_VALUE, invalid bases, sign-only text, invalid digits, mixed ASCII case, range overflow, leading zeroes and very long input prefixes. The parser accepts an optional single ASCII plus or minus and ASCII digits/letters only. It does not trim whitespace, accept Unicode digit classes, interpret radix prefixes or accept underscores. There is no special prefix syntax. The text `0x10` is invalid in base sixteen but is an ordinary valid digit sequence in base 36. Likewise `0b10` is valid hexadecimal text, not a binary-prefix instruction.

Invalid arguments/digits throw IllegalArgumentException; an out-of-range numeric value throws ArithmeticException. On inputs with several errors, the first detected error wins. This policy is explicit rather than a claim of identical exception behaviour to Long.parseLong. The formatter rejects unsupported bases instead of silently choosing decimal as Long.toString does.

## Common mistakes

Do not lose remainders, negate the minimum long, confuse a bit pattern with a signed magnitude, or call every digit operation constant-space when its output is growing.

A conversion can pass positive tests and still use the wrong contract for negative inputs. Use independent contract-specific oracles, not only format/parse round trips.

## Practice problems

### Easy

- [Base 7](../../problem-sets/base-7.md), LeetCode 504. Signed base-seven output, zero, retained remainders and reversal.
- [Convert a Number to Hexadecimal](../../problem-sets/convert-a-number-to-hexadecimal.md), LeetCode 405. The 32-bit two's-complement output contract, unsigned progress and hexadecimal groups.

## Revision notes

The base changes representation, not value. State sign and width before converting. Quotient consumes positions, remainder identifies the current digit. Formatting reverses retained digits; parsing builds the place-value polynomial. The negative working range safely includes the minimum long. Overflow checks happen before a primitive operation.

## Interview questions

Why does division reveal the last digit? Why can counting discard a remainder but formatting cannot? Why is the negative long range useful twice, in formatting and parsing? How do the two overflow guards differ? Why is -1 different from ffffffff? Why can a long string of leading zeroes still represent a small value?

## Related concepts

[Modular Arithmetic](11-modular-arithmetic.md) | [Fast Exponentiation](12-fast-exponentiation.md) | [Signed value versus fixed-width bits](../../comparisons/signed-radix-vs-fixed-width-hex.md)

Checked references | [Topic index](../README.md) | [Repository root](../../README.md)
