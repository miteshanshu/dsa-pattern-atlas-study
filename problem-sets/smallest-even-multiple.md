# Smallest Even Multiple

Easy. LeetCode 2413. [Verified official problem](https://leetcode.com/problems/smallest-even-multiple/).

## Contract

Return the smallest positive integer divisible by both n and 2. The official domain is 1<=n<=150, so the answer fits int. Both course methods accept broader positive ints and throw if the mathematical answer cannot fit int. Nonpositive input is rejected. This explicit checked policy is not needed by the judge's small bound, but prevents silent wraparound in reused code.

## Pattern recognition

Smallest shared multiple suggests LCM. One input is fixed at 2, which also suggests parity. The general route computes lcm(n,2); the specialised route asks whether n already supplies the factor 2. This is a case where a reusable formula and a simpler domain-specific branch are both useful to understand.

## Straightforward baseline

Starting at n, visit successive multiples of n until one is even. For this fixed second input, the first candidate succeeds if n is even, and the second succeeds if n is odd. That observation already proves a constant-time parity solution. A generic loop over arbitrary common multiples is not necessary here.

## Hints in increasing detail

1. If n is already even, it satisfies both divisibility conditions.
2. If n is odd, the first multiplier that makes it even is 2.
3. Equivalently, use n/gcd(n,2)*2. Check the result width if you deliberately accept inputs beyond the official bound.

## Original solutions and correctness

For the GCD route, the LCM identity returns the least positive common multiple, so it answers the problem directly. For parity, an even n already qualifies and no smaller positive multiple of n exists. When n is odd, a multiple k*n is even exactly when k is even; the smallest positive even multiplier is 2. Therefore the answer is n for even input and 2*n for odd input.

## Runnable Java implementations

The reusable GCD-based route is:

```java
  public static int smallestEvenMultiple(int value) {
    requirePositive(value);
    return Math.toIntExact(NumberTheoryPatterns.lcm(value, 2));
  }
```

The specialised parity route is:

```java
  public static int smallestEvenMultipleByParity(int value) {
    requirePositive(value);
    return value % 2 == 0 ? value : Math.multiplyExact(2, value);
  }
```

Both exact methods belong to [NumberTheoryPractice.java](../03-basic-mathematics/src/main/java/atlas/math/NumberTheoryPractice.java). Keep its requirePositive helper, and keep [NumberTheoryPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/NumberTheoryPatterns.java) for the GCD route. The course class is a compiled library; the judge uses its required Solution wrapper. Run `mvn -pl 03-basic-mathematics -am test`. No personal solve or submission claim is made.

## Detailed dry run

For n=5, gcd(5,2)=1, the divided product is 5*2=10, and the checked conversion returns 10. The parity method also doubles 5. For n=6, gcd(6,2)=2, the divided product is 3*2=6, and the parity branch returns 6 unchanged. For n=1, the result is 2. For the broader input Integer.MAX_VALUE, the mathematical result is 4294967294 and both adapters throw instead of returning a negative int.

## Decision diagram

![Diagram: smallest even multiple](diagrams/smallest-even-multiple.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["positive n = 15"] --> B["gcd 15,2 is 1"]
 B --> C["15 / 1 * 2 = 30"]
 C --> D["parity view<br/>15 is odd, so double it"]
 D --> E["both methods return 30<br/>check int width"]
```

</details>

[Editable source](diagrams/smallest-even-multiple.mmd).

## Complexity and tradeoffs

Both methods use O(1) fixed-width time and O(1) auxiliary space for this fixed second input. Even the Euclid route has a constant-bounded number of remainder steps because its second magnitude is 2. The general lcm(a, b) bound is logarithmic in the smaller positive input, but calling this special case O(log(n)) would miss that fixed bound. Parity is the simpler final implementation for this one problem; the GCD form connects it to general LCM reasoning.

## Boundary checks and mistakes

Tests check every official input, both official examples, positive-int result boundaries, explicit overflow and nonpositive rejection. The parity alternative has 5000 seeded comparisons with a long-arithmetic oracle. Do not always return 2*n, return 2 instead of a multiple of n, or claim that divide-first alone guarantees a final int result. The general LCM helper returns long; the adapter's int conversion is deliberately checked.

## Related material

[LCM](../03-basic-mathematics/notes/08-lcm.md) | [GCD-based formula](../patterns/gcd-based-lcm.md) | [Checked arithmetic](../patterns/checked-arithmetic.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
