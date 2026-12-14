# Base 7

Easy. LeetCode 504. [Verified official problem](https://leetcode.com/problems/base-7/).

## Contract

Return a string representing the input integer in base seven. The actual official bound is -10^7 through 10^7, inclusive. The two examples are 100 returning 202 and -7 returning -10. A negative input has a minus sign; it is not a request for an unsigned machine-bit pattern. The course adapter enforces that stated input range.

## Pattern recognition

The output changes notation but preserves an integer's value. Every base-seven position has seven possible digit values, 0 through 6. A remainder modulo seven identifies the final digit and a quotient by seven removes that position. The digits arrive backwards. Their storage and reversal belong in the solution, not merely a count of divisions.

The official 100 example happens to produce a palindrome. I also trace 83 producing 146 because a missing reversal would then be visible. A test set containing only palindromic outputs could miss that bug.

## Straightforward baseline

Find each quotient by repeatedly subtracting seven until the remaining value is below seven. Retain that remainder and repeat with the quotient. [RadixBaselines.formatBySubtraction](../03-basic-mathematics/src/main/java/atlas/math/RadixBaselines.java) implements this approach under an explicit magnitude 100000 teaching cap. It is not the full-domain judge route.

For a general positive base b, the subtraction counts form a shrinking sum, bounded by N/(b-1) for magnitude N, plus the digit work. At fixed seven, this is O(N+d) work instead of O(d) primitive divisions. The builder and returned output both use O(d) characters. The cap permits the baseline's positive magnitude safely; do not copy that abs-style conversion into an unrestricted long API.

## Hints in increasing detail

1. The remainder after division by seven is the least-significant digit, not the first output digit.
2. Zero still has the one-digit representation 0. Handle the original sign separately.
3. Retain all remainders and reverse them. A nonpositive working value also supports the full signed-long helper without overflowing its minimum.

## Original solution and correctness

Every positive-base quotient/remainder step preserves `n=7*q+r`. Therefore r is exactly the lowest position and q is the remaining prefix. Repeating reaches zero because the magnitude decreases. The reversed list of consumed digits has the correct weights and represents the original magnitude. Applying the original sign restores the signed value.

The shared formatter implements the same proof with nonpositive work. Its digit index is the negated remainder, which is always 0..6. A do-while iteration preserves the single zero digit. Its generic policy is broader than this problem, but the adapter below deliberately checks the official range.

## Runnable Java implementation

```java
  public static String baseSeven(int value) {
    if (value < -10_000_000 || value > 10_000_000)
      throw new IllegalArgumentException("official Base 7 input range exceeded");
    return RadixConversion.toBase(value, 7);
  }
```

This method is in [RadixPractice.java](../03-basic-mathematics/src/main/java/atlas/math/RadixPractice.java). Keep the original [RadixConversion.java](../03-basic-mathematics/src/main/java/atlas/math/RadixConversion.java) helper; its full formatter is shown in the [Repeated Division guide](../patterns/repeated-division.md). It does not call a built-in number formatter. Run `mvn -pl 03-basic-mathematics -am test`. A judge submission uses its required `Solution/convertToBase7` wrapper and includes the helper logic; it cannot import the private course package.

## Detailed dry run

For -7, the working value stays -7. Its remainder modulo seven is zero, so append 0; division leaves -1. The next remainder is -1, so append 1; division leaves zero. The builder is 01. Appending the original minus and reversing yields -10, whose value is `-(1*7+0)=-7`.

For 83, the emitted digits are 6, 4, 1 and the final output is 146. For 100 they are 2, 0, 2 and the output is 202. For zero, the loop appends one zero and stops. A negative input does not cause a loop that waits for value>0 to run correctly; that condition would skip it entirely.

## Diagram

![Diagram: base 7](diagrams/base-7.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["input -7<br/>keep work -7"] --> B["digit zero<br/>quotient -1"]
 B --> C["digit 1<br/>quotient zero"]
 C --> D["builder 01<br/>append minus, then reverse"]
 D --> E["signed base 7 answer<br/>-10"]
```

</details>

[Editable source](diagrams/base-7.mmd).

## Complexity and alternatives

A nonzero magnitude N has d=floor(log7(N))+1 base-seven digits mathematically. Zero has d=1. The formatter takes O(d) fixed-width time, O(d) builder storage and O(d) returned text. The official magnitude bound makes d small, but output storage is still named explicitly. Do not implement the mathematical abs/log expression on an unrestricted signed minimum or use floating logarithms merely to decide when the loop should stop.

Direct library formatting is useful as an independent test oracle. The learning solution keeps quotient/remainder logic visible. A bit mask cannot directly extract base-seven digits because seven is not a power of two.

## Boundary checks and mistakes

Tests cover both official examples, zero, signs, the exact positive/negative official bounds, a dense small range and 2000 seeded full-domain inputs against the JDK oracle. The general helper also has all-base signed-long and overflow tests. Values outside the adapter's official range are rejected, not silently claimed as judge inputs.

Do not forget to reverse, lose the minus sign, count zero as empty output, or replace division by seven with a binary shift. The returned String is newly constructed and there is no user input array to mutate. No personal solved/submitted history is claimed.

## Related material

[Number Systems](../03-basic-mathematics/notes/13-number-systems.md) | [Base conversion](../patterns/base-conversion.md) | [Repeated division](../patterns/repeated-division.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
