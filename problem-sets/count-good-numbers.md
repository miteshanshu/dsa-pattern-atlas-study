# Count Good Numbers

Medium. LeetCode 1922. [Verified official problem](https://leetcode.com/problems/count-good-numbers/).

## Contract

Count digit strings of length n whose even zero-based positions contain an even digit and whose odd positions contain a prime digit. Leading zeroes are explicitly allowed. Return the count modulo 1000000007. The official length is 1..10^15. The course entry point accepts long and rejects lengths outside that domain.

## Pattern recognition

A position does not constrain another position. There are five even digit choices, including zero, and four prime digit choices: 2, 3, 5 and 7. Count the two position groups, then use the multiplication rule. Their exponents can be around 5*10^14, so evaluating those powers needs binary exponentiation rather than a loop over all positions.

If a new condition linked neighbours, these choices would no longer be independent. For example, forbidding equal adjacent digits makes the next choice depend on the preceding digit because the allowed sets overlap. The fixed product below would then need a new argument or different state. It is also a count, not an algorithm that returns every string.

## Straightforward baseline

Multiply by five at every even index and by four at every odd index, reducing after each position. The actual small-input baseline is:

```java
  public static int countGoodLinear(int length) {
    if (length < 1 || length > MAX_LINEAR_EXPONENT)
      throw new IllegalArgumentException("linear baseline length outside cap");
    int result = 1;
    for (int index = 0; index < length; index++)
      result = ModularArithmetic.multiply(result, (index & 1) == 0 ? 5 : 4, PowerPractice.MODULUS);
    return result;
  }
```

Keep [PowerBaselines.java](../03-basic-mathematics/src/main/java/atlas/math/PowerBaselines.java), the fixed modulus in PowerPractice and the tested modular helper. This is O(n) fixed-width time and O(1) auxiliary space. Its 100000-position cap is explicit and does not narrow the fast method's official domain. Enumerating all valid strings is a separate, much larger output task; tests use that only for lengths through six.

## Hints in increasing detail

1. Index parity starts at zero, so the first position has five choices, not four.
2. There are ceil(n/2) even positions and floor(n/2) odd positions. Compute the ceiling as n/2+n%2.
3. Evaluate 5^even and 4^odd modulo the fixed modulus with binary exponentiation, then multiply their residues safely.

## Original solution and correctness

Each even position independently chooses one of five digits, producing 5^even assignments to those positions. The odd positions independently produce 4^odd assignments. Every pair determines exactly one complete string, and every valid string determines exactly one such pair, so the total is their product. Leading zeroes stay valid because these are strings, not canonical integer representations.

Reducing each power and their product preserves the final class. The power helper's bit invariant and canonical multiplication proof therefore establish the implementation, not only the counting formula. The positive int modulus bounds every primitive product safely in long. The original full count is never constructed.

## Runnable Java implementation

```java
  public static int countGoodNumbers(long length) {
    if (length < 1 || length > MAX_LENGTH)
      throw new IllegalArgumentException("length outside published 1922 bounds");
    long evenPositions = length / 2 + length % 2;
    long oddPositions = length / 2;
    int evenChoices = PowerPatterns.modIterative(5, evenPositions, MODULUS);
    int oddChoices = PowerPatterns.modIterative(4, oddPositions, MODULUS);
    return ModularArithmetic.multiply(evenChoices, oddChoices, MODULUS);
  }
```

The complete [PowerPractice.java](../03-basic-mathematics/src/main/java/atlas/math/PowerPractice.java) defines MODULUS=1000000007 and MAX_LENGTH=1000000000000000. Keep [PowerPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/PowerPatterns.java) and [ModularArithmetic.java](../03-basic-mathematics/src/main/java/atlas/math/ModularArithmetic.java). Run `mvn -pl 03-basic-mathematics -am test`. A judge uses its required Solution wrapper and includes the needed helper logic. This is an original course implementation, not a personal submission claim.

## Detailed dry run

For n=5, indices 0, 2 and 4 give three even positions; indices 1 and 3 give two odd positions. The first power is 5^3=125 and the second is 4^2=16. Their product is 2000, already below the modulus. For official n=1 the second exponent is zero, so the answer is five. For n=4 the count is 5^2 times 4^2, or 400. The official n=50 answer is 564908303 after reduction.

At maximum n=1000000000000000, each group has 500000000000000 positions. A linear position loop is not used. Each modular power consumes only the bits of that exponent. For the adjacent odd maximum, n/2+n%2 correctly adds the extra even position without narrowing the length to int.

## Decision diagram

![Diagram: count good numbers](diagrams/count-good-numbers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["length 5<br/>zero-based indices"] --> B["indices 0,2,4<br/>three sets of 5 choices"]
 B --> C["indices 1,3<br/>two sets of 4 choices"]
 C --> D["independent product<br/>125 times 16"]
 D --> E["2000 modulo 1000000007<br/>leading zeroes count"]
```

</details>

[Editable source](diagrams/count-good-numbers.mmd).

## Complexity and tradeoffs

Counting the two groups takes O(1). Two iterative modular powers take O(log n) fixed-width time and O(1) auxiliary space. The returned result is one int, not an n-character string or an output collection. This is why counting can be cheap even though producing all valid strings cannot be.

The course chooses the iterative helper to avoid a recursive stack. A one-half recursive power would have the same time order with O(log n) frames. Constructing exact huge BigInteger powers before reducing would create output-sized intermediates and is unnecessary; tests use BigInteger.modPow rather than materialising those enormous integers.

## Boundary checks and mistakes

Tests cover all official examples, odd/even lengths, the leading-zero contribution, an independent allowed-digit enumeration through length six, a linear position baseline, 500 seeded lengths across the full domain checked by BigInteger.modPow, the maximum and adjacent odd length, and invalid bounds. A separate recurrence check verifies that adding two positions multiplies the count by twenty modulo the fixed modulus.

Do not count even-valued positions instead of even indices, exclude a leading zero, use an int for n, multiply raw enormous powers, or assume all digit restrictions are independent. Negative length is not an exponent case; the public problem entry point rejects it.

## Related material

[Fast Exponentiation](../03-basic-mathematics/notes/12-fast-exponentiation.md) | [Binary exponentiation](../patterns/binary-exponentiation.md) | [Modular multiplication](../patterns/modular-multiplication.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
