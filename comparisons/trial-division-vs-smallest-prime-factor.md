# Trial division or a smallest-prime-factor table?

## Shared purpose

Both approaches decompose a positive integer into prime factors with multiplicity. They must agree on one, invalid inputs, ordering and repeated factors before timing or storage comparisons mean anything. A boolean prime flag is a different output and cannot replace either full decomposition.

## Main difference

### On-demand trial division

A query searches candidate divisors, removes every successful factor and stops when the candidate exceeds the changing residual's square root. A leftover greater than one is prime. There is no full-range table to prepare or retain. This suits isolated queries, especially when the maximum possible value is much larger than the actual set of requests.

### One reusable SPF table

Preparation stores the smallest prime divisor for every entry through M. Each query then reads and removes that stored factor until the residual becomes one. The work moves from repeated candidate searches into one shared preprocessing pass and O(M) persistent storage. Constructing the table inside every query would lose that benefit.

## Preconditions

The course trial helper accepts every positive int. It rejects zero and negatives, and one returns an empty list. The SPF constructor has an explicit teaching cap 1<=M<=5000000; queries must lie in 1..M. The cap is a memory policy, not a mathematical limit of the method. A value outside the prepared bound must be rejected even if trial division could handle it.

Both sources return fresh lists, so a caller can change one result without corrupting later queries. The SPF array itself stays private. Comparisons that expose a mutable table or reuse a single returned list are comparing different safety contracts.

## Complexity and storage

For a query n, trial division has O(sqrt(n)) worst-case candidate work and O(log(n)) returned-factor space, with constant counters beyond that output. Successful divisions are limited by the factor count. A small factor can shorten the residual dramatically, but a prime input exposes the larger candidate scan.

For maximum M, SPF construction uses O(M log log(M)) asymptotic time and O(M) storage. A query emitting k factors takes O(k) time and returned space, k at most the base-two logarithm of n. For Q queries, the setup cost must be added to their total factor work. Do not report only query time when the application builds a fresh table for one request.

These bounds assume fixed-width arithmetic. They are not big-integer bit-cost claims. If a caller collects distinct factors in a hash set, include its storage and expected insertion costs too; neither decomposition method makes that extra work disappear.

## Strengths and limits

Trial division keeps memory small and avoids preparing unused values. Its worst-case numeric work can still be too large for huge inputs. SPF gives predictable cheap repeated queries inside a dense bounded domain, but pays for every table slot even if only a few are queried. A large sparse range can therefore make it a poor fit.

A prime-only divisor list is an intermediate option when reusable primes are available but a full SPF table is too large. A linear sieve has another construction invariant and is not the algorithm used by this class. More advanced factorisation needs its own guarantees and should not be silently substituted into this beginner comparison.

## Worked comparison

For 84, trial division emits 2,2,3 while changing the residual through 84,42,21,7, then appends the leftover 7. Its stored residual remains 7 at return. SPF instead looks up factors while visiting 84,42,21,7,1. Both return the same list. If 84 is the only question, preparing a table through 100 is extra work. If many requests share that range, the prepared entries can be reused without repeating candidate searches.

For the verified LeetCode 2521 problem, the largest entry is at most 1000 and there may be 10000 entries. Both approaches are practical. One shared table is a reasonable bounded-query choice; trial division is simpler and still avoids forming the product. Neither method should prepare through the product of all entries.

## Decision diagram

![Diagram: trial division vs smallest prime factor](diagrams/trial-division-vs-smallest-prime-factor.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["prime factors"] --> B{"many<br/>queries?"}
 B -->|no| C["trial<br/>division"]
 B -->|yes| D{"setup +<br/>memory fit?"}
 D -->|no| C
 D -->|yes| E["SPF once<br/>check bounds"]
```

</details>

[Editable source](diagrams/trial-division-vs-smallest-prime-factor.mmd).

## Implementations and practice

[NumberTheoryPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/NumberTheoryPatterns.java) contains primeFactorsTrial. [SmallestPrimeFactors.java](../03-basic-mathematics/src/main/java/atlas/math/SmallestPrimeFactors.java) is the reusable table. Both are compiled and tested against dense comparisons, reconstruction, prime checks and invalid-domain cases. Run `mvn -pl 03-basic-mathematics -am test`.

[Distinct Prime Factors of Product of Array, Medium](../problem-sets/distinct-prime-factors-of-product-of-array.md) has both complete problem-shaped implementations and a union-set proof. Its tests include a product far beyond long without ever constructing that product.

## Choosing between them

Start with the required output and accepted numeric domain. Then count queries, identify whether a bound is shared, and decide whether a full table is affordable. Account for setup, query work, returned factors and caller-owned collections separately. Do not invent a universal query-count threshold without measuring the actual implementation and workload.

[Trial division guide](../patterns/trial-division.md) | [SPF guide](../patterns/smallest-prime-factor.md) | [Prime Factorisation](../03-basic-mathematics/notes/09-prime-factorisation.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
