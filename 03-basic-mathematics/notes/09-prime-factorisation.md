# Prime Factorisation

## Central idea

Prime factorisation writes a positive integer as a product of primes, including repeated copies. For 360, the result is 2*2*2*3*3*5. A list with only the distinct values 2,3,5 answers a different question. The first decision is whether I need one decomposition or many queries in a shared bounded range.

## Why this concept exists

Prime factors expose divisibility, common structure and multiplicity. They help count divisors, combine factor sets and reason about GCD/LCM exponents. Decomposing each array entry can also avoid constructing an enormous product whose factor membership is all the problem really needs.

## Prerequisites

Read [Prime Numbers](05-prime-numbers.md),[Factors & Divisors](06-factors-and-divisors.md) and [GCD](07-gcd.md). Distinguish a prime test, a full divisor list, a prime factor list with multiplicity and a distinct-prime set. Their outputs cannot be substituted for one another merely because they share remainder operations.

## Core explanation

### Trial Division

Keep a residual initially equal to n. For each candidate starting at 2, divide repeatedly while the remainder is zero, recording the candidate each time. During candidate removal, the invariant is that the product of recorded factors times the residual equals the original input. Removing a factor preserves that product identity and decreases the residual.

A successful candidate is prime: if it were composite, one of its smaller prime factors would divide the residual, but all smaller candidates have already been fully removed. After each reduction, the square-root bound can use the current residual instead of the original input. Once candidate exceeds residual/candidate, a residual greater than one has no smaller nontrivial factor and must itself be prime. Append it once. One starts with no factors and stays an empty list.

### Smallest Prime Factor

When many queries share a maximum M, prepare a table smallest[x] containing the smallest prime divisor of each x>=2. A query repeatedly reads that prime, emits it and divides x by it. Each step reduces x by at least 2, so the number of emitted factors is at most logarithmic in x.

The constructor scans candidate values in increasing order. An unmarked candidate is prime and records itself. It marks multiples from p*p only when that square lies within the table; a smaller multiple would already have a smaller prime factor. Existing marks are never overwritten, so the first stored prime remains the smallest. The table is private, preventing callers from corrupting later queries. factorize returns a fresh result list.

The class has an explicit teaching memory guard 1<=M<=5000000, not a mathematical limit of SPF. Every query must lie in [1, M]. Its long marking cursor and division-based square guard make numeric assumptions visible. Building a new table for every query throws away its main advantage.

## Visual explanation

![Diagram: 09 prime factorisation](../diagrams/09-prime-factorisation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["factor 360"] --> B["trial division<br/>remove 2 three times"]
 B --> C["residual 45<br/>remove 3 twice"]
 C --> D["residual 5 is prime<br/>append it"]
 D --> E["2, 2, 2, 3, 3, 5<br/>product is 360"]
```

</details>

[Editable source](../diagrams/09-prime-factorisation.mmd).

## Step-by-step working

For 360, trial division emits 2 while the residual goes 360,180,90,45. Candidate 3 then emits twice, leaving 15 and 5. Candidate 4 fails the new square-root bound, and the leftover 5 is appended. With an SPF table covering 360, the query reads 2,2,2,3,3,5 directly. Its divisions pass through the same intermediate residuals and finish at one. Trial division instead appends the final prime 5 without dividing that stored residual again. The factor list matches, but the query has paid for a prepared table instead of searching each candidate.

## Brute-force approach

Test potential factors up to the current residual and divide out each successful one. This can scan O(n) candidates when n is prime, using O(log(n)) returned-factor storage and constant counters. An implementation must still avoid overflow at the upper loop endpoint. For small tests, independent reconstruction and prime checks are useful correctness oracles.

The complete tested straight-scan baseline is [NumberTheoryBaselines.java](../src/main/java/atlas/math/NumberTheoryBaselines.java). It is for small-input comparison, not large-range performance. Its methods keep the documented sign/zero domain of the corresponding operation; positive-only divisor and factorisation methods need the class's requirePositive helper.

```java
  public static List<Integer> primeFactors(int value) {
    requirePositive(value);
    List<Integer> factors = new ArrayList<>();
    int remaining = value;
    for (long divisor = 2; divisor <= remaining; divisor++) {
      while (remaining % divisor == 0) {
        factors.add((int) divisor);
        remaining /= (int) divisor;
      }
    }
    return factors;
  }
```

## Improved approach

For one positive int, use square-root-bounded trial division with a shrinking residual. For many bounded queries, pay once for SPF and reuse it. The answer's factor count is unavoidable output work. A precomputed table reduces candidate search, not the need to emit repeated factors.

## Java implementation

```java
  public static List<Integer> primeFactorsTrial(int value) {
    requirePositive(value);
    List<Integer> factors = new ArrayList<>();
    int remaining = value;
    for (int candidate = 2; candidate <= remaining / candidate; candidate++) {
      while (remaining % candidate == 0) {
        factors.add(candidate);
        remaining /= candidate;
      }
    }
    if (remaining > 1) factors.add(remaining);
    return factors;
  }
```

This exact method is in [NumberTheoryPatterns.java](../src/main/java/atlas/math/NumberTheoryPatterns.java) and needs its requirePositive helper. The complete reusable table is [SmallestPrimeFactors.java](../src/main/java/atlas/math/SmallestPrimeFactors.java); its [dedicated guide](../../patterns/smallest-prime-factor.md) includes the constructor and query implementation. For example, a table bound 100 can factor 84 but must reject 101. Run `mvn -pl 03-basic-mathematics -am test`.

## Detailed dry run

For an SPF query 84, the states are:

- current 84, smallest[84]=2, emit 2, next 42.
- current 42, smallest[42]=2, emit 2, next 21.
- current 21, smallest[21]=3, emit 3, next 7.
- current 7, smallest[7]=7, emit 7, next 1.

Stop at one; the result [2,2,3,7] reconstructs 84. No factor 1 is emitted. A distinct-factor problem would convert the output to membership in {2,3,7}, not confuse its size 3 with the multiplicity count 4.

## Complexity analysis

Trial factorisation has O(sqrt(n)) worst-case candidate work under fixed-width arithmetic; successful divisions are at most O(log(n)). It uses O(log(n)) output space and O(1) counters beyond that output. The table constructor uses O(M log log(M)) time asymptotically and O(M) storage. A query takes O(k) time and returned space for k prime factors with multiplicity, k at most the base-two logarithm of n; one takes constant time and an empty list. Include setup when comparing a single SPF query with trial division.

## Problem-solving patterns

### Trial Division

Remove all copies of each factor, shrink the residual and preserve the final prime. This is the same literal label as in primality, but a different state/output contract. [Detailed guide](../../patterns/trial-division.md).

### Smallest Prime Factor

Recognise repeated bounded decompositions and amortise a reusable table across them. [Detailed guide](../../patterns/smallest-prime-factor.md).

## Edge cases

One has an empty factorisation. A prime returns itself. Prime powers expose lost multiplicity. Products of distinct primes expose missing leftover factors. Nonpositive values are rejected. SPF rejects a query above its prepared bound and a constructor above its teaching cap. Tests compare dense trial/SPF outputs, reconstruct products with wider arithmetic, check independent primality and verify caller mutations do not affect later queries.

## Common mistakes

Do not replace while with if, emit a composite residual without first exhausting the bound, forget a prime leftover, or treat table construction as free. Do not overwrite the first SPF mark, expose the mutable table, or call the teaching cap a mathematical algorithm limit.

## Practice problems

### Medium

- [Distinct Prime Factors of Product of Array](../../problem-sets/distinct-prime-factors-of-product-of-array.md), LeetCode 2521. Factor each entry and take the union. Compare on-demand trial division with one SPF table through the maximum entry. Do not multiply the array first.

## Revision notes

Preserve multiplicity for decomposition; deduplicate only when the required output asks for distinct factors. Choose on-demand work or shared precomputation based on query count and maximum value, then account for setup, storage and output separately.

## Interview questions

Why must the first successful residual divisor be prime? Why can the loop use the changing residual? Why is a leftover greater than one prime? What does one return? When does SPF repay its setup cost? Why does a private table and a fresh list matter across repeated queries?

## Related concepts

[Prime Numbers](05-prime-numbers.md) | [GCD](07-gcd.md) | [LCM](08-lcm.md)

Checked references | [Topic index](../README.md) | [Repository root](../../README.md)
