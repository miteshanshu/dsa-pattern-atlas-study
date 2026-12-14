# Prime Number of Set Bits in Binary Representation

Easy. LeetCode 762. [Verified official problem](https://leetcode.com/problems/prime-number-of-set-bits-in-binary-representation/).

## Contract

Count values in the inclusive range[left, right] whose number of one bits is prime. Published bounds are 1<=left<=right<=10^6 and right-left<=10^4. The tested course entry point enforces that domain. The required result is a count of accepted values, not a list and not a test of whether the original integers are prime.

## Pattern recognition

There are at most 10001 values to visit. Each value produces a tiny derived integer: its population count. An ordinary outer scan plus a prime test on that count is enough. The Java 17 Integer.bitCount API computes the population count of the int representation; the judge inputs here are positive.

## Straightforward baseline

Convert each value to a binary string, count the one characters, then enumerate every positive divisor of that count. Accept counts with exactly two divisors. This is useful as an independent small-domain oracle, but string allocation and full divisor scans are unnecessary in the production path.

## Hints in increasing detail

1. Keep the original range value separate from the quantity whose primality matters.
2. Compute Integer.bitCount(value), then pass that count to the tested prime helper.
3. Include both endpoints and increment the answer once per accepted value. Counts zero and one are not prime.

## Original solution and correctness

The outer loop visits every integer in the inclusive range exactly once. For a visited value, Integer.bitCount supplies its number of one bits. NumberTheoryPatterns.isPrimeTrial returns true exactly for prime counts, using the inclusive factor-pair bound. Therefore the increment happens exactly for qualifying values. After processing any prefix of the range, answer equals the number of qualifying values in that prefix. At termination the prefix is the complete range, so answer is the required result.

## Runnable Java implementation

```java
  public static int countPrimeSetBits(int left, int right) {
    if (left < 1 || left > right || right > 1_000_000 || right - left > 10_000)
      throw new IllegalArgumentException("range must satisfy the published 762 constraints");
    int answer = 0;
    for (int value = left; value <= right; value++) {
      if (NumberTheoryPatterns.isPrimeTrial(Integer.bitCount(value))) answer++;
    }
    return answer;
  }
```

Use [NumberTheoryPractice.java](../03-basic-mathematics/src/main/java/atlas/math/NumberTheoryPractice.java) and its complete [NumberTheoryPatterns.java helper](../03-basic-mathematics/src/main/java/atlas/math/NumberTheoryPatterns.java). Run `mvn -pl 03-basic-mathematics -am test`. A judge submission needs the required Solution class and helper logic rather than importing this repository package. No submission or personal solve claim is made.

## Detailed dry run

| n | binary | ones | keep |
|---|---|---|---|
|6|110|2|yes|
|7|111|3|yes|
|8|1000|1|no|
|9|1001|2|yes|
|10|1010|2|yes|

The running answers are 1,2,2,3,4. Notice that 6 is composite but qualifies, while the prime value 2 has only one set bit and does not qualify.

## Decision diagram

![Diagram: prime number of set bits in binary representation](diagrams/prime-number-of-set-bits-in-binary-representation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["range 6 through 10<br/>include both endpoints"] --> B["6, 7, 8, 9, 10"]
 B --> C["population counts<br/>2, 3, 1, 2, 2"]
 C --> D["prime-count decisions<br/>true, true, false, true, true"]
 D --> E["count four accepted values<br/>the answer is 4"]
```

</details>

[Editable source](diagrams/prime-number-of-set-bits-in-binary-representation.mmd).

## Complexity and tradeoffs

Let R=right-left+1. With Java's fixed 32-bit representation, population counting and the bounded prime test have constant upper bounds, giving O(R) time and O(1) auxiliary space. In a wider-word model, a bit-by-bit population count takes O(w), and trial primality on a count at most w takes O(sqrt(w)); that broader implementation would cost O(R*(w+sqrt(w))). A tiny precomputed prime-count lookup can remove repeated prime work but does not remove the outer scan. Its setup is not required for these small constraints.

## Boundary checks and mistakes

The published upper endpoint prevents the int outer cursor from wrapping. The adapter rejects reversed, zero, oversized and overly wide ranges. Tests compare 300 seeded ranges with binary-string plus divisor-count oracles, check singletons, both official examples and the maximum allowed span near the upper bound. Do not accidentally use an exclusive right endpoint, call one prime, or test the original number instead of its population count.

## Related material

[Prime numbers](../03-basic-mathematics/notes/05-prime-numbers.md) | [Trial division](../patterns/trial-division.md) | [Square-root optimisation](../patterns/square-root-optimisation.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
