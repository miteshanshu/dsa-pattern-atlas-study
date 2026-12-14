# Find the Divisibility Array of a String

Medium. LeetCode 2575. [Verified official problem](https://leetcode.com/problems/find-the-divisibility-array-of-a-string).

## Contract

Given an ASCII decimal string word of length 1.. 10^5 and an integer modulus in 1.. 10^9, return one flag per prefix. A flag is one exactly when that prefix's numeric value is divisible by the modulus. Leading zeroes are allowed by the digit-only contract, and a zero prefix is divisible by every positive modulus. The course method rejects null, empty/oversized strings, non-ASCII digits and out-of-range moduli.

## Pattern recognition

The required output asks only for divisibility, so each prefix can be represented by its remainder rather than its full integer. Appending digit d changes an exact prefix P into `10*P+d`. Congruence under multiplication and addition means the next remainder depends only on the preceding remainder and d. The full input may have 100000 digits; even long is not a valid prefix representation.

## Straightforward baseline

Accumulate each exact prefix in BigInteger and test its remainder. That is a correct small-input oracle and appears independently in tests. It retains increasingly large integers and performs growing-width operations at every step. Parsing each substring separately repeats still more work. The production solution instead retains one bounded primitive remainder.

## Hints in increasing detail

1. The boolean decision needs a remainder, not the full prefix or quotient.
2. Appending a digit means multiply the preceding remainder by ten, add the digit, then reduce.
3. Keep the intermediate in long. Even when m fits int, `10*(m-1)+9` can exceed int. Write a one when the new remainder is zero.

## Original solution and correctness

Initially the empty-prefix remainder is zero. Assume remainder is congruent to the exact prefix P modulo m and lies in [0, m). The next exact prefix is `10*P+d`, congruent to `10*remainder+d`. Taking its remainder therefore gives exactly the next prefix class, again in [0, m) because both operands are nonnegative. Induction proves the invariant for every processed position. A prefix is divisible by m exactly when that remainder is zero, so each written flag is correct.

## Runnable Java implementation

```java
  public static int[] divisibilityArray(String word, int modulus) {
    Objects.requireNonNull(word, "word");
    if (word.isEmpty() || word.length() > 100_000 || modulus < 1 || modulus > 1_000_000_000)
      throw new IllegalArgumentException("input outside published 2575 bounds");
    int[] answer = new int[word.length()];
    long remainder = 0;
    for (int index = 0; index < word.length(); index++) {
      int digit = word.charAt(index) - '0';
      if (digit < 0 || digit > 9)
        throw new IllegalArgumentException("ASCII decimal digits required");
      remainder = (remainder * 10 + digit) % modulus;
      answer[index] = remainder == 0 ? 1 : 0;
    }
    return answer;
  }
```

Use the complete [DivisibilityArrayPractice.java](../03-basic-mathematics/src/main/java/atlas/math/DivisibilityArrayPractice.java), including Objects. Run `mvn -pl 03-basic-mathematics -am test`. The judge uses its required Solution wrapper. This implementation is original course code, not a claim of a personal judge submission.

## Detailed dry run

For word 1400 and m=7:

Here d is the new digit, r is the preceding remainder, next is the updated remainder, and ok is the output flag.

| d | r | `10*r+d` | next | ok |
|---|---|---|---|---|
|1|0|1|1|0|
|4|1|14|0|1|
|0|0|0|0|1|
|0|0|0|0|1|

The exact prefixes are 1, 14, 140, 1400, but the retained states are only 1, 0, 0, 0. For the official 1010, m=10 example, remainders 1, 0, 1, 0 produce [0, 1, 0, 1]. For the other official 998244353, m=3 example, the result is [1, 1, 0, 0, 0, 1, 1, 0, 0]. The method returns flags, not the remainders themselves.

## Decision diagram

![Diagram: find the divisibility array of a string](diagrams/find-the-divisibility-array-of-a-string.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["word 1400<br/>modulus 7; r=0"] --> B["digit 1<br/>r=1; flag 0"]
 B --> C["digit 4<br/>r=0; flag 1"]
 C --> D["digit 0, then 0<br/>r=0; flags 1,1"]
 D --> E["output<br/>0,1,1,1"]
```

</details>

[Editable source](diagrams/find-the-divisibility-array-of-a-string.mmd).

## Complexity and tradeoffs

There is one fixed-width update and one output write per character, giving O(n) time. Counters and the remainder use O(1) auxiliary space. The returned array requires O(n) output space and must not disappear from the total-storage description. The intermediate is at most `10*(m-1)+9=10*m-1`, below 10^10 for the official bound and safely within long. The code does not need negative normalisation because the prefix, digits and modulus are nonnegative/positive by contract.

## Boundary checks and mistakes

Tests cover both official examples, leading zeroes, zero prefixes, modulus one, a product-sized intermediate beyond int, prefixes longer than long can represent, 300 seeded BigInteger prefix comparisons, maximum length/modulus, independent outputs and invalid input. A 100000-digit all-nine string has no prefix divisible by 10^9 because every prefix is odd. The same-length all-zero string has every flag one.

Do not parse the whole word as long, multiply the current remainder in int, use the character code without subtracting zero, treat a zero prefix as nondivisible, or say the entire method uses constant memory while returning an n-element array. ASCII validation is deliberate; accepting every Unicode digit would violate the stated conversion.

## Related material

[Modular arithmetic](../03-basic-mathematics/notes/11-modular-arithmetic.md) | [Multiplication](../patterns/modular-multiplication.md) | [Addition](../patterns/modular-addition.md) | [Normalisation](../patterns/canonical-residue-normalisation.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
