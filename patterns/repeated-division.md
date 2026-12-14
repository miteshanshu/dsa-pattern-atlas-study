# Consuming a representation by repeated division

## Central idea

Use the remaining quotient as a decreasing measure. Division is the progress step; remainder is optional and supplies information about the consumed position.

## Why it works

For any nonzero signed long, truncation toward zero makes the magnitude of value / 10 strictly smaller. That statement does not require representing abs(Long.MIN_VALUE) in a long. Repeating reaches zero after all decimal positions have been removed. The do-while form gives zero one position rather than none.

## Recognition clues

Look for a representation being consumed one least-significant position at a time: digit count, extraction, repeated radix conversion or exponent-bit processing. The divisor must match the representation.

## Preconditions

The example uses decimal integer division by positive 10 and accepts all signed longs. Different languages may round negative division differently. A general base must be at least two to give the same progress argument.

## Typical problem types

Decimal digit counting and extraction, signed radix output, and binary exponentiation with division by two. Sharing the reduction step does not make the associated output invariants identical.

## Template implementation

```java
  public static int countByDivision(long value) {
    int count = 0;
    do {
      count++;
      value /= 10; // Truncation toward zero also handles Long.MIN_VALUE.
    } while (value != 0);
    return count;
  }
```

This is an exact method excerpt from [DigitPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/DigitPatterns.java). Keep the owning class and its helpers, including the threshold table where used. Run `mvn -pl 03-basic-mathematics -am test` from the root. The excerpt alone is not a standalone class.

## Worked example

507 becomes 50, then 5, then 0. Three divisions consume its three decimal positions. -507 follows -50, -5, 0 and has the same magnitude digit count.

## Step-by-step dry run

Before the first division the counter is zero. After consuming 7 it is one and the quotient is 50. After consuming 0 it is two and the quotient is 5. After consuming 5 it is three and the quotient is zero.

## Pattern-specific diagram

![Diagram: repeated division](diagrams/repeated-division.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["507 = 10 * 50 + 7"] --> B["50 = 10 * 5 + 0"]
 B --> C["5 = 10 * 0 + 5"]
 C --> D["quotient zero<br/>all positions consumed"]
 D --> E["retained remainders, if needed<br/>7, 0, 5 from right to left"]
```

</details>

[Editable source](diagrams/repeated-division.mmd).

## Complexity

There are d divisions for a d-digit magnitude, O(d) time and O(1) workspace in this counting template. For nonzero n, d = floor(log10(abs(n))) + 1 mathematically; do not implement that expression by overflowing abs at the signed minimum.

## Common variants

A base-b loop consumes b-ary digits. Counting, summing, reconstructing and powering digits keep different accumulators. Their costs must include those updates, not just the shrinking quotient.

## Common mistakes

A divisor of one makes no progress. A divisor of zero is invalid. A plain while(value > 0) skips negative inputs. A plain while(value != 0) counts zero as no digits unless it is handled separately.

## Failure conditions

Repeated division is not suitable when discarded positions must later be revisited without having stored them. It also cannot recover leading zeroes already removed by numeric parsing.

## Alternative patterns

Use a character index for an existing string, or a proven closed form for an aggregate. For a decimal long digit count, prefer the direct division loop over floating logarithms when nineteen or fewer steps are already enough.

## Practice problems

[Find Numbers with Even Number of Digits, Easy](../problem-sets/find-numbers-with-even-number-of-digits.md). The quotient is the decreasing measure; parity is applied only after the complete count.

## Radix output retains the consumed positions

The Number Systems source row uses this same label, but its output is a numeral rather than a count. In a positive base b, each remainder identifies one consumed position. Retain all those digits and reverse their order. Keeping only the counter from the decimal template above would destroy the requested output. The divisor must also be b rather than always ten.

For 83 in base seven, mathematical quotient/remainder pairs are 11 with 6, 1 with 4, and 0 with 1. The consumed digits are 6, 4, 1, weighted by 1, 7, 49. Reading the numeral from the highest position gives 146. This explains the reversal; it is not a cosmetic string operation.

![Diagram: repeated division radix](diagrams/repeated-division-radix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["base 7 least-significant digit<br/>6 at weight 1"] --> B["next consumed digit<br/>4 at weight 7"]
 B --> C["last consumed digit<br/>1 at weight 49"]
 C --> D["6 plus 28 plus 49 = 83<br/>emit highest position first: 146"]
```

</details>

[Editable radix source](diagrams/repeated-division-radix.mmd).

The exact signed-long formatter keeps a nonpositive workspace so the minimum long never needs an overflowing positive magnitude:

```java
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
```

Keep the complete [RadixConversion.java](../03-basic-mathematics/src/main/java/atlas/math/RadixConversion.java), including its 2..36 radix check. For a nonpositive working value, Java's remainder is nonpositive, so its negation is in 0..b-1. At most b-1 is negated, not the whole signed minimum. The original sign is appended before reversing the builder. Zero still needs one iteration.

The quotient's magnitude strictly decreases until zero. After k iterations, the retained digits represent the lowest k positions and the quotient represents the unconsumed prefix. That is a richer invariant than digit counting. For d output digits the loop takes O(d) fixed-width work, with O(d) builder storage and O(d) returned text. The earlier counter still uses O(1) auxiliary scalar space; adding this formatter does not change that analysis.

See the [base-conversion guide](base-conversion.md) for the opposite left-to-right parsing direction and pre-operation overflow guards. [Base 7](../problem-sets/base-7.md) uses signed formatting. [The hexadecimal practice](../problem-sets/convert-a-number-to-hexadecimal.md) instead asks for raw 32-bit two's-complement output. Reusing a reduction step does not make those contracts interchangeable.

## Related patterns

[Iterative counting](iterative-digit-counting.md) | [Digit extraction](digit-extraction.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
