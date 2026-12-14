# Count Primes

Medium. LeetCode 204. [Verified official problem](https://leetcode.com/problems/count-primes/).

## Contract

Return the number of prime integers strictly less than n. The official domain is 0<=n<=5000000. The course adapter enforces that bound. This is an exclusive limit, unlike PrimeTable's inclusive prepared endpoint. Zero, one and two all have an answer of zero.

## Pattern recognition

The task asks about a complete bounded range, not one isolated number. Repeated trial tests would search many of the same divisibility relationships independently. A sieve shares elimination work across the range and then counts true prime flags. Nothing requires the prime factors of each value, so an SPF table stores information this output does not need.

## Straightforward baseline

Visit each value from two through n-1 and call the tested trial-primality helper. Its worst-case summed upper bound is `O(n*sqrt(n))` primitive work and constant counters beyond the helper. [PrimeTableBaselines.java](../03-basic-mathematics/src/main/java/atlas/math/PrimeTableBaselines.java) retains the related full-flag baseline. Tests use repeated independent trial checks on small ranges rather than trusting a second copy of the marking loop.

## Hints in increasing detail

1. Settle the endpoint before allocating: n itself must not be counted even when prime.
2. Clear zero and one, then mark multiples of surviving prime candidates from their squares.
3. Handle n<3 directly. Otherwise prepare through n-1 and read the final count. Repeated writes of false are harmless.

## Original solution and correctness

For n<3 there is no prime below n. For a larger n, PrimeTable(n-1) classifies exactly the integers from zero through n-1. A prime is never marked because no smaller prime divides it. Every composite has a prime factor at most its square root and is marked by that factor's pass. Zero and one are cleared separately. Therefore precisely the primes below n survive, and primeCount returns their number.

## Runnable Java implementation

```java
  public static int countPrimes(int limit) {
    if (limit < 0 || limit > PrimeTable.MAX_BOUND)
      throw new IllegalArgumentException("limit must be in [0,5000000]");
    if (limit < 3) return 0;
    return new PrimeTable(limit - 1).primeCount();
  }
```

Keep [SievePractice.java](../03-basic-mathematics/src/main/java/atlas/math/SievePractice.java) and the complete [PrimeTable.java](../03-basic-mathematics/src/main/java/atlas/math/PrimeTable.java), including its private flags and constructor. Run `mvn -pl 03-basic-mathematics -am test`. A judge submission uses its required Solution wrapper and includes the helper logic; it cannot import a private repository package. No personal solve/submission claim is made.

## Detailed dry run

For the official n=10 example, the prepared endpoint is nine. Start with two through nine as candidates. Prime two marks 4, 6, 8. Prime three marks nine. The next candidate fails the root guard. Surviving values 2, 3, 5, 7 give four. For n=11, the endpoint is ten and eleven is not included, so the answer is still four. For n=12, eleven enters the prepared range and the answer becomes five.

## Decision diagram

![Diagram: count primes](diagrams/count-primes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["limit 11<br/>strictly below"] --> B["prepare through 10"]
 B --> C["survivors<br/>2,3,5,7"]
 C --> D["return 4<br/>11 excluded"]
```

</details>

[Editable source](diagrams/count-primes.mmd).

## Complexity and tradeoffs

For growing positive n, construction takes O(n log log n) time and O(n) table space. The final cached-count lookup is O(1), but that does not erase setup. The n<3 branch takes constant time and space. Only an integer count is returned, so there is no required prime-list output allocation. A segmented range can reduce retained memory but is a separate implementation, not a hidden promise of this class.

## Boundary checks and mistakes

Tests cover all official examples, prime endpoints two/three/eleven, dense limits through 500, 80 seeded limits below 10000, the maximum official limit and invalid bounds. The table tests independently compare every flag through 100000 with trial primality, exercise prime squares and the full teaching bound, and verify returned lists cannot mutate prepared state. Do not count n, leave one prime, start marking at p itself, or claim O(1) total work because the final count query is cached.

## Related material

[Sieve note](../03-basic-mathematics/notes/10-sieve-of-eratosthenes.md) | [Prime precomputation](../patterns/prime-precomputation.md) | [Sieve pattern](../patterns/sieve-pattern.md) | [Trial versus sieve](../comparisons/trial-primality-vs-prime-sieve.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
