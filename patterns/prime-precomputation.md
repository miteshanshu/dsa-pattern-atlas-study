# Prime precomputation as a setup/query tradeoff

## Central idea

Prepare a shared bounded range once, then reuse its prime flags instead of performing a new divisor search for every request. The key question is whether the workload repays retained setup and storage.

## Why it works

The table constructor removes exactly the composites using smaller prime witnesses and leaves every prime true. Once prepared, a query indexes that already proved classification. Constant query time comes from stored results, not from solving primality in constant time without preparation.

## Recognition clues

Many prime-membership queries share a modest maximum, or a problem needs all primes/counts in a complete interval from zero. Ask how dense the queried range is. One enormous isolated input does not justify allocating every lower value.

## Preconditions

The inclusive prepared bound is 0.. 5000000 in this teaching class. Zero and one are not prime. Queries must lie inside the actual prepared range. The cap is an allocation policy. A cached count is valid because the private table is immutable after construction.

## Typical problem types

Repeated bounded primality filters, listing primes, counting primes below a translated exclusive endpoint, and supplying a reusable prime set to later work. Prime membership is not full factorisation: an SPF table answers a different query.

## Template implementation

```java
package atlas.math;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Inclusive bounded prime flags. The cap is a teaching allocation policy. */
public final class PrimeTable {
  public static final int MAX_BOUND = 5_000_000;
  private final boolean[] prime;
  private final int count;

  public PrimeTable(int bound) {
    if (bound < 0 || bound > MAX_BOUND)
      throw new IllegalArgumentException("bound must be in [0,5000000]");
    prime = new boolean[bound + 1];
    Arrays.fill(prime, true);
    prime[0] = false;
    if (bound >= 1) prime[1] = false;
    for (int candidate = 2; candidate <= bound / candidate; candidate++) {
      if (!prime[candidate]) continue;
      for (long multiple = (long) candidate * candidate; multiple <= bound; multiple += candidate) {
        prime[(int) multiple] = false;
      }
    }
    int total = 0;
    for (int value = 2; value <= bound; value++) if (prime[value]) total++;
    count = total;
  }

  public boolean isPrime(int value) {
    if (value < 0 || value >= prime.length)
      throw new IllegalArgumentException("query outside prepared range");
    return prime[value];
  }

  public int primeCount() {
    return count;
  }

  /** Fresh ascending output, not the internal flag array. */
  public List<Integer> primes() {
    List<Integer> answer = new ArrayList<>();
    for (int value = 2; value < prime.length; value++) if (prime[value]) answer.add(value);
    return answer;
  }
}
```

This is the complete compiled [PrimeTable.java](../03-basic-mathematics/src/main/java/atlas/math/PrimeTable.java). Run `mvn -pl 03-basic-mathematics -am test`. The private flags and cached count are not caller-mutable.

## Worked example

Prepare through 20 once. Query 17 returns true, 18 returns false, and primeCount returns eight. A query 21 is rejected because there is no prepared slot. Repeated primes calls return fresh ascending lists rather than exposing the table.

## Step-by-step dry run

Construction initializes flags, marks from the squares of 2 and 3, then counts survivors. A later query 17 only checks the range and reads flag 17. Listing instead scans indices two through twenty and appends 2, 3, 5, 7, 11, 13, 17, 19. The count query and list query therefore have different costs.

## Pattern-specific diagram

![Diagram: prime precomputation](diagrams/prime-precomputation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["prepare through 20<br/>pay setup once"] --> B["query 17<br/>true"]
 B --> C["query 18<br/>false"]
 C --> D["count query<br/>8"]
 D --> E["query 21<br/>outside range"]
```

</details>

[Editable source](diagrams/prime-precomputation.mmd).

## Complexity

Construction costs O(M log log M) time asymptotically and O(M) retained storage. Q valid membership queries add O(Q). A cached count takes O(1); creating a fresh prime list costs O(M) scanning plus O(pi(M)) output storage. Small bounds are constant cases.

## Common variants

A boolean sieve stores membership. SPF stores a smallest-factor witness. A segmented sieve bounds retained interval storage and needs its own algorithm. A prime list alone can be compact output, but membership then needs an index or search rather than direct flag lookup.

## Common mistakes

Calling all queries O(1) without charging setup, treating a sparse huge maximum as cheap, returning a mutable internal array, or assuming an out-of-range value is composite. Do not forget that a fresh output list still needs a scan.

## Failure conditions

The dense O(M) range may not fit memory or may prepare mostly unused values. Increasing the explicit cap needs allocation/index review. Precomputation is not automatically better than one trial test. A boolean flag cannot recover all prime factors.

## Alternative patterns

Use on-demand trial division for a few modest values, a reusable prime list for suitable division workloads, or SPF for repeated bounded decompositions. Compare the same required output before comparing costs.

## Practice problems

[Count Primes, Medium](../problem-sets/count-primes.md) asks for primes strictly below n. Prepare n-1 only after handling the small n cases. Its current official maximum is 5000000.

## Related patterns

[Sieve pattern](sieve-pattern.md) | [Trial division](trial-division.md) | [SPF](smallest-prime-factor.md) | [Sieve note](../03-basic-mathematics/notes/10-sieve-of-eratosthenes.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
