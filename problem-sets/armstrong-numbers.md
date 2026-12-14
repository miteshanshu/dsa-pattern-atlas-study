# Armstrong Numbers

Easy. GeeksforGeeks. [Verified problem](https://www.geeksforgeeks.org/problems/armstrong-numbers2727/1).

## Contract

The current practice statement asks whether a positive n equals the sum of each digit raised to its digit count, with 1 <= n < 10^6. Its Java method returns boolean and is named armstrongNumber(int n). Current examples include 153 and 1634 returning true, and 100 returning false. The course library additionally supports zero and the full nonnegative-int range.

## Pattern recognition

Every digit uses the same exponent, and there are only ten possible digit values. Digit extraction plus a ten-entry power table is a direct fit. This is not always a three-digit cube check.

## Straightforward baseline

For each of d positions, compute the digit power with d repeated multiplications. That is an exact O(d^2) baseline with a sufficiently wide sum. Reusing the ten possible power values removes repeated work. Floating Math.pow is unnecessary for this bounded exact-integer question.

## Hints in increasing detail

1. Count the decimal positions while preserving the original input.
2. Compute v^d once for each digit v from zero to nine, using long state.
3. Scan the original digits and sum those precomputed values. Compare with the original only after consuming every digit.

## Original solution and correctness

DigitPatterns.armstrong first determines k, then builds exact kth powers for the ten possible digits. The extraction scan maintains the sum of powers of exactly the consumed positions. At termination that sum contains every digit contribution once, so equality with the saved input is equivalent to the definition. For all int inputs, k <= 10 and the loose sum bound 10 * 9^10 fits long, preventing integer wraparound.

## Runnable Java implementation

```java
  public static boolean armstrongNumber(int value) {
    return DigitPatterns.armstrong(value);
  }
```

Use [DigitPractice.java](../03-basic-mathematics/src/main/java/atlas/math/DigitPractice.java) and the complete [DigitPatterns.java helper](../03-basic-mathematics/src/main/java/atlas/math/DigitPatterns.java). The course class is a compiled library, not a pasted judge class. For a judge submission, keep the required Solution class and method signature and include the helper logic. No submission or personal solve claim is made.

## Detailed dry run

For 1634, k=4 and digits are consumed as 4,3,6,1. The partial sums are 256,337,1633,1634. The final value equals the input. For 100, k=3 and the power sum is 1, so the result is false.

## Decision diagram

![Diagram: armstrong numbers](diagrams/armstrong-numbers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["current judge example: 1634"] --> B["count 4 digits<br/>not a fixed cube rule"]
 B --> C["lookup fourth powers<br/>256, 81, 1296, 1"]
 C --> D["sum = 1634"]
 D --> E["saved input also 1634<br/>return boolean true"]
```

</details>

[Editable source](diagrams/armstrong-numbers.mmd).

## Complexity and tradeoffs

Counting, ten power builds and scanning use O(d) bounded-arithmetic work. The ten-slot table uses O(1) auxiliary space. An arbitrary-length BigInteger version needs a different numeric-cost analysis; the current implementation does not claim that broader contract.

## Boundary checks and mistakes

The current live problem and Java 21 editor were checked on 22 November 2026; the implementation remains Java 17 compatible. An older publisher walkthrough says three digits and Yes/No, but that is not the present contract. Tests cover the current examples, 548834, 999999 and a full-int BigInteger oracle. This free checked exercise supplements the preferred standard LeetCode references.

## Related material

[Armstrong note](../03-basic-mathematics/notes/04-armstrong-numbers.md) | [Power table](../patterns/digit-power-calculation.md) | [Digit extraction](../patterns/digit-extraction.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
