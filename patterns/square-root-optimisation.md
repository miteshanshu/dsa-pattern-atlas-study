# Square-root optimisation for paired factor witnesses

## Central idea

When a*b=n with a, b positive, one factor is at most sqrt(n). Search that smaller side and recover the other factor through division. For primality, finding the smaller witness is enough to reject a composite.

## Why it works

Assume both a and b were greater than sqrt(n). Their product would be greater than n, contradicting a*b=n. Therefore every composite has a nontrivial factor within the inclusive square-root range. If every candidate in that range fails, a supposed larger divisor would have a smaller partner that should already have succeeded.

## Recognition clues

You are scanning possible divisors or rectangular factor pairs. Candidates above a threshold mirror earlier candidates. The output depends on existence, count, sum or enumeration of those pairs. The multiplication relation is what justifies this boundary; merely seeing a numeric input does not.

## Preconditions

The paired-factor proof uses positive n and positive candidates. Primality additionally requires n>=2, with smaller signed inputs returning false before the search. The division-based guard assumes the divisor is nonzero and positive. It must not be copied unchanged into signed-factor enumeration.

## Typical problem types

Primality testing, finding positive divisors, proper-divisor sums and factoring small values. The same range can serve different output contracts: primality stops at a witness, while enumeration or summation must continue through every smaller factor and account for partners.

## Template implementation

```java
  public static boolean isPrimeTrial(int value) {
    if (value < 2) return false;
    if ((value & 1) == 0) return value == 2;
    for (int candidate = 3; candidate <= value / candidate; candidate += 2)
      if (value % candidate == 0) return false;
    return true;
  }
```

The exact owning source is [NumberTheoryPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/NumberTheoryPatterns.java). Keep the class and run `mvn -pl 03-basic-mathematics -am test`. Here the tested number is unchanged; a factorisation loop may instead use a shrinking residual in its guard.

## Worked example

For 91, a full scan might inspect candidates 2 through 90. The pair 7*13 proves compositeness, and 7 lies below sqrt(91). Checking the small side finds it without reaching 13. For 97, no candidate through 9 succeeds, so the number is prime.

## Step-by-step dry run

For 97, the odd-candidate checks are 3,5,7,9. Their remainders are 1,2,6,7. Candidate 11 fails the loop condition because 97/11=8. For 49, candidate 7 satisfies 7<=49/7 and divides exactly. This square example explains why a strict less-than guard is wrong.

## Pattern-specific diagram

![Diagram: square root optimisation](diagrams/square-root-optimisation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["91 = a times b<br/>a and b positive"] --> B["if both exceed sqrt 91<br/>their product exceeds 91"]
 B --> C["so a composite witness<br/>exists at or below sqrt 91"]
 C --> D["7 divides 91<br/>partner is 13"]
 D --> E["inspect the small side<br/>without losing the pair"]
```

</details>

[Editable source](diagrams/square-root-optimisation.mmd).

## Complexity

At most O(sqrt(n)) candidate values are examined under fixed-width arithmetic. The boolean test uses O(1) auxiliary space. Skipping evens reduces the number of candidates by a constant factor without changing that order. If the output is a divisor list, include the list and any temporary partner collection in the space bound rather than borrowing this boolean method's bound.

## Common variants

A perfect-square pair has equal members and must be counted once for divisor enumeration. A changing residual shortens factorisation work after factors are removed. A precomputed prime list skips composite candidates, but its construction and storage must be included unless an existing table is explicitly part of the input context.

## Common mistakes

Do not omit the square-root endpoint. Do not compute an overflowing int square just to test the boundary. Do not assume a floating sqrt result is exact without a rounding policy. Do not add both members of a square pair when the output requires distinct divisors.

## Failure conditions

There must be a genuine pairing proof. An arbitrary predicate on candidates may have no small partner, so this optimisation cannot shorten every linear numeric scan. It also does not make trial division suitable for enormous bit-length inputs. The primitive int API is an explicit limit, not a proof for cryptographic integers.

## Alternative patterns

Use a full scan as an easy independent small-domain oracle. Use a sieve when many prime queries share a bounded range. Use SPF when repeated factorisation dominates. A direct mathematical formula can replace the search only when its own assumptions and output contract are proved.

## Practice problems

[Prime Number of Set Bits, Easy](../problem-sets/prime-number-of-set-bits-in-binary-representation.md) applies this test to each population count. The outer range is inclusive; shortening the inner divisor loop does not justify skipping outer values.

## Related patterns

[Trial division](trial-division.md) | [Mathematical formulas](mathematical-formulas.md)

[Prime numbers note](../03-basic-mathematics/notes/05-prime-numbers.md) | [Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
