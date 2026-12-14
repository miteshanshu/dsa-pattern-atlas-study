# Perfect Number

Easy. LeetCode 507. [Verified official problem](https://leetcode.com/problems/perfect-number/).

## Contract

Return whether a positive integer equals the sum of its positive divisors excluding itself. The official domain is 1<=num<=10^8. The course method additionally supports every positive int and rejects zero or negative inputs. The output is boolean, not the divisor list or the sum.

## Pattern recognition

The phrase divisors suggests remainder tests. The input is large enough that scanning all values below it wastes work. Divisors occur in pairs, so inspect the smaller side through the square root. The word excluding is important: the pair (1, n) contributes 1 but not n. A perfect-square middle divisor contributes once.

## Straightforward baseline

Start sum 0, scan d from 1 through n-1, and add d when n%d==0. Equality with n decides the result. This uses O(n) fixed-width work and constant auxiliary space with a wide accumulator. The tests use this direct proper-divisor scan on a dense small domain as an independent oracle. Building a full divisor list first is correct if n is removed, but allocates storage the boolean output does not need.

## Hints in increasing detail

1. Handle one before initialising its proper-divisor sum; one has no proper positive divisors.
2. For larger input, start with the divisor 1 and inspect candidates from 2 through the inclusive square-root bound.
3. On a successful candidate, add its partner only when it differs. Compare the final long sum with the original input.

## Original solution and correctness

After rejecting one, start sum 1. Every remaining proper divisor belongs to a pair whose smaller member is at least 2 and at most sqrt(n). The loop visits that member, adds it, and adds its unequal partner. These partners cannot equal n because their smaller member is not 1. Equal square members are added once. Thus the sum after the loop contains every proper positive divisor exactly once and nothing else. Returning sum==n is equivalent to the definition.

## Runnable Java implementation

```java
  public static boolean checkPerfectNumber(int value) {
    requirePositive(value);
    if (value == 1) return false;
    long sum = 1;
    for (int divisor = 2; divisor <= value / divisor; divisor++) {
      if (value % divisor != 0) continue;
      sum += divisor;
      int partner = value / divisor;
      if (partner != divisor) sum += partner;
    }
    return sum == value;
  }
```

Use the full [NumberTheoryPractice.java](../03-basic-mathematics/src/main/java/atlas/math/NumberTheoryPractice.java), including requirePositive. Run `mvn -pl 03-basic-mathematics -am test`. The judge submission uses its required Solution class and checkPerfectNumber signature; do not paste a package import that the judge cannot access. No submission or personal solve claim is made.

## Detailed dry run

For the official example 28, start sum 1. Candidate 2 gives the pair 2,14 and sum 17. Candidate 3 fails. Candidate 4 gives 4,7 and sum 28. Candidate 5 fails. The next guard fails and the method returns true. For the official example 7, only the initial 1 contributes, so the result is false. For 36, the square divisor 6 is added once and the final proper-divisor sum is 55, not 36.

## Decision diagram

![Diagram: perfect number](diagrams/perfect-number.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["28: exclude itself<br/>start proper sum at 1"] --> B["2 pairs with 14<br/>sum becomes 17"]
 B --> C["4 pairs with 7<br/>sum becomes 28"]
 C --> D["all candidates through<br/>the root were checked"]
 D --> E["proper sum equals input<br/>return true"]
```

</details>

[Editable source](diagrams/perfect-number.mmd).

## Complexity and tradeoffs

The scan examines Theta(sqrt(n)) candidates under fixed-width arithmetic and uses O(1) auxiliary space. The long sum is justified even for the broader positive-int library domain: the sum of all integers through n is at most n*(n+1)/2, below long's maximum for n<=Integer.MAX_VALUE. This is a mathematical bound, not an instruction to evaluate that product in int. A prime-factor divisor-sum formula is another option, but its factorisation cost and multiplicity proof must be counted.

## Boundary checks and mistakes

Tests cover the official examples through known-value and exhaustive checks, one, primes, squares, several perfect numbers and an abundant input whose proper-divisor sum exceeds int. An independent BigInteger prime-factor-sum oracle checks that wide-sum case. Do not include n, double a square partner, forget one's empty proper-divisor set, or assume an int input implies an int accumulator.

## Related material

[Factors & Divisors](../03-basic-mathematics/notes/06-factors-and-divisors.md) | [Divisor pairs](../patterns/divisor-pair-enumeration.md) | [Square-root loop](../patterns/square-root-loop.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
