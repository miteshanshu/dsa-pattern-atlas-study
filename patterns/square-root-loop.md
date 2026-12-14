# Square-root loops for divisor aggregates

## Central idea

Use a proven square-root boundary for divisor candidates, but adapt the accumulator to the output. A boolean prime test, a count, a sum and a sorted list share a search idea, not an identical implementation.

## Why it works

For positive n, every factor larger than sqrt(n) has a smaller partner n/d. Checking candidates through the root therefore reaches every pair. A sum adds each distinct member exactly once. Starting with 1 and testing from 2 omits the input n from the pair (1, n), which is required for a proper-divisor sum.

## Recognition clues

The task asks for factor counts, sums or exact integer arrangements and a direct scan would repeat paired work. Check whether the square-root endpoint can contain a genuine answer. A square does, so equality belongs in the loop guard.

## Preconditions

The template accepts positive int. One returns false before the initial proper-divisor sum of 1 is used. candidate<=n/candidate is valid because both quantities are positive. The running sum is long. This code answers a perfect-number decision, not a prime test or a request for every divisor.

## Typical problem types

Perfect-number checks, proper-divisor sums, positive divisor counts and related bounded number-theory filters. The aggregate and exclusion rules must be chosen before copying the loop; an optimisation of the range does not define those rules.

## Template implementation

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

Use the full [NumberTheoryPractice.java](../03-basic-mathematics/src/main/java/atlas/math/NumberTheoryPractice.java), including requirePositive. This exact method is compiled and tested. Run `mvn -pl 03-basic-mathematics -am test`. The accepted library domain is broader than 507's current bound 1..10^8.

## Worked example

For 28, start sum 1. Candidate 2 contributes 2 and 14, giving 17. Candidate 3 fails. Candidate 4 contributes 4 and 7, giving 28. Candidate 5 fails. The guard then stops. The proper divisors sum to 28, so the result is true.

## Step-by-step dry run

For 36, the successful additions after the initial 1 are(2,18),(3,12),(4,9), then 6 alone. Running sums are 21,36,49,55. The middle divisor 6 is not added twice. The final sum 55 differs from 36, so the result is false.

## Pattern-specific diagram

![Diagram: square root loop](diagrams/square-root-loop.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["proper divisors of 28<br/>start sum = 1"] --> B["pair 2 and 14<br/>sum = 17"]
 B --> C["pair 4 and 7<br/>sum = 28"]
 C --> D["all root-bounded<br/>candidates checked"]
 D --> E["sum equals 28<br/>return true"]
```

</details>

[Editable source](diagrams/square-root-loop.mmd).

## Complexity

The scan visits Theta(sqrt(n)) candidates and uses O(1) auxiliary space. No divisor collection is allocated. The sum is safe in long for positive int input: even the loose sum of every integer 1 through n is at most n*(n+1)/2, which is below Long.MAX_VALUE for n<=Integer.MAX_VALUE. The mathematical bound is reasoned in wider arithmetic, not evaluated as an overflowing int expression.

## Common variants

A count adds one or two instead of pair values. A full divisor list must retain outputs and possibly sort or reverse a partner half. Prime testing may stop after one successful nontrivial divisor; this aggregate loop cannot. A prime-factor formula for divisor sums is a separate method with its own proof.

## Common mistakes

Using a strict boundary, adding both members of a square pair, including n in a proper-divisor sum, or counting 1 as perfect. Using int for the accumulator because n is int is also unsafe; the sum can exceed the input and the int range.

## Failure conditions

The pairing proof assumes positive input. Zero has no finite positive-divisor sum here. Using the same range for an unrelated predicate can miss valid candidates with no paired witness. A fixed-int cost statement does not cover arbitrary-precision division.

## Alternative patterns

Use full enumeration for an independent small-input oracle. Use pair lists when actual values are needed. Use factorisation-derived formulas for many suitable queries after accounting for factorisation work. Avoid preparing an entire SPF table merely to answer one small perfect-number question.

## Practice problems

[Perfect Number, Easy](../problem-sets/perfect-number.md) is the direct use. [Number of Common Factors, Easy](../problem-sets/number-of-common-factors.md) changes the accumulator to a count after reducing the inputs with GCD.

## Related patterns

[Divisor pair enumeration](divisor-pair-enumeration.md) | [Square-root optimisation](square-root-optimisation.md) | [Factors note](../03-basic-mathematics/notes/06-factors-and-divisors.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
