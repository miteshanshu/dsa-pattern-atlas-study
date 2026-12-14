# Smallest prime factor tables for repeated queries

## Central idea

Pay once to store the smallest prime divisor of each integer in a bounded range. Then factor a query by repeated table lookup and division instead of searching candidate divisors again.

## Why it works

Process primes in increasing order. The first prime to mark a composite is its smallest prime divisor, and later passes never overwrite that mark. An unmarked candidate must be prime because any smaller factor would already have marked it. Marking from p*p is sufficient: smaller multiples have a smaller prime factor already handled. Every query lookup emits a prime divisor and strictly reduces the residual.

## Recognition clues

There are many factorisation queries sharing a modest maximum M. The table can be reused across them, and O(M) storage is acceptable. A single isolated large value usually does not justify preparing every smaller value. A boolean prime sieve does not store enough information for the same direct factor extraction.

## Preconditions

The constructor accepts 1<=M<=5000000 as an explicit teaching memory guard. Queries accept 1..M. Zero and negative values are rejected. smallest[1]=1 is a sentinel, but one returns an empty list because factor extraction stops before reading it. The table stays private and each query returns a fresh list.

## Typical problem types

Repeated bounded decompositions, per-entry factor unions, prime-factor multiplicity queries, and related number-theory preprocessing. A distinct-factor problem may deduplicate emitted factors in a set. The table itself represents smallest factors, not full divisor lists or all prime exponents.

## Template implementation

```java
package atlas.math;

import java.util.ArrayList;
import java.util.List;

/** Reusable bounded precomputation. The table stays private to preserve its invariant. */
public final class SmallestPrimeFactors {
  // Explicit teaching memory guard, not a mathematical upper bound for the algorithm.
  public static final int MAX_BOUND = 5_000_000;
  private final int[] smallest;

  public SmallestPrimeFactors(int bound) {
    if (bound < 1 || bound > MAX_BOUND)
      throw new IllegalArgumentException("bound must be in [1,5000000]");
    smallest = new int[bound + 1];
    smallest[1] = 1;
    for (int prime = 2; prime <= bound; prime++) {
      if (smallest[prime] != 0) continue;
      smallest[prime] = prime;
      if (prime > bound / prime) continue;
      for (long multiple = (long) prime * prime; multiple <= bound; multiple += prime) {
        int index = (int) multiple;
        if (smallest[index] == 0) smallest[index] = prime;
      }
    }
  }

  /** O(log value) factors per query after the table is built. */
  public List<Integer> factorize(int value) {
    if (value < 1 || value >= smallest.length)
      throw new IllegalArgumentException("value outside precomputed domain");
    List<Integer> factors = new ArrayList<>();
    while (value > 1) {
      int factor = smallest[value];
      factors.add(factor);
      value /= factor;
    }
    return factors;
  }
}
```

This is the complete compiled [SmallestPrimeFactors.java](../03-basic-mathematics/src/main/java/atlas/math/SmallestPrimeFactors.java), including imports, constructor and query. Run `mvn -pl 03-basic-mathematics -am test`. Keep one instance for repeated queries rather than reconstructing the table inside the query loop.

## Worked example

Prepare a bound of 72. Factoring 72 reads 2,2,2,3,3 and reaches 1. Factoring 71 returns [71]. A query 73 must be rejected even though trial division could handle it: the prepared-domain contract is about which table entries actually exist.

## Step-by-step dry run

At residual 72, smallest is 2, next 36. At 36, it is 2, next 18. At 18, it is 2, next 9. At 9, it is 3, next 3. At 3, it is 3, next 1. The emitted product stays complementary to the residual: their product is always 72. No emitted factor is 1.

## Pattern-specific diagram

![Diagram: smallest prime factor](diagrams/smallest-prime-factor.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["prepare SPF through 72"] --> B["2 owns even entries<br/>3 fills still-empty multiples"]
 B --> C["query 72<br/>read 2; residual 36"]
 C --> D["read 2, then 2<br/>residual 9"]
 D --> E["read 3, then 3<br/>residual 1"]
 E --> F["output 2, 2, 2, 3, 3"]
```

</details>

[Editable source](diagrams/smallest-prime-factor.mmd).

## Complexity

Asymptotic construction uses O(M log log(M)) marking/scan time and O(M) table storage. A query emitting k factors uses O(k) time and returned-list space, with k at most the base-two logarithm of value. One takes constant work. Beyond the shared table and returned list, the query uses constant counters. Include construction in a one-query comparison and retain expected set-insertion costs if a caller deduplicates factors.

## Common variants

A linear sieve can build smallest factors in O(M) time with a different invariant and an explicit prime list; that is not this constructor. Trial division stores no full range and suits isolated queries. A prime-flag sieve only answers primality without directly providing repeated factor lookups.

## Common mistakes

Overwriting an earlier mark, starting extraction from an unprepared value, emitting the sentinel 1, calling setup free, or returning the internal table. Confusing the number of distinct primes with the number of emitted copies also changes the answer in multiplicity problems.

## Failure conditions

The memory cap is an implementation policy, not a mathematical SPF limit. A huge sparse query range can make O(M) memory unreasonable even with few actual queries. Raising the cap or changing index types needs a new allocation/overflow review; do not remove the guard casually.

## Alternative patterns

Use on-demand trial division for a few values. Use a prime list for repeated divisions when a full SPF table is too large. Use a boolean sieve if only primality is needed. More advanced factorisation methods need separate contracts and are outside this bounded table implementation.

## Practice problems

[Distinct Prime Factors of Product of Array, Medium](../problem-sets/distinct-prime-factors-of-product-of-array.md) builds one table through the largest entry, not through the potentially enormous product. Its alternative trial solution exposes when the setup is optional.

## Related patterns

[Trial division](trial-division.md) | [Prime Factorisation note](../03-basic-mathematics/notes/09-prime-factorisation.md) | [Preprocessing costs](constraint-based-analysis.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
