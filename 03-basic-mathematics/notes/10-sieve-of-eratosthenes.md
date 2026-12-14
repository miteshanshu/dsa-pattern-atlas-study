# Sieve of Eratosthenes

## Central idea

Instead of asking each number whether it has a divisor, prepare one bounded range and cross out numbers that already have a prime-factor witness. The unmarked values from two onward are prime. The useful change is shared work: one prime marks many composites, so later queries do not repeat their own divisor searches.

## Why this concept exists

[Trial primality](05-prime-numbers.md) is a good fit for one value. Repeating it for every value through M throws away shared divisibility information. A sieve pays setup once, stores one flag per value and answers later membership queries by indexing. It does not factor a query: a true/false flag contains less information than the [SPF table](09-prime-factorisation.md).

## Prerequisites

Understand the inclusive square-root proof from [Prime Numbers](05-prime-numbers.md), indexed arrays, and [setup versus query costs](../../patterns/constraint-based-analysis.md). Distinguish an inclusive bound from an exclusive endpoint before allocating an array. Java evaluates a product in the operands' promoted type, so a cast after multiplication cannot repair an already overflowing int product.

## Core explanation

### Prime Precomputation

PrimeTable prepares flags for every integer in [0, M]. Values zero and one are explicitly not prime. A query inside that range reads one private flag in O(1). An out-of-range query is rejected rather than interpreted as composite. The constructor also counts its final prime flags, making primeCount an O(1) query. Returning the ascending prime list still scans the range and allocates fresh output.

The cap M<=5000000 is an explicit allocation policy for this teaching implementation, not a mathematical sieve limit. A sparse workload with a huge maximum may not justify a dense table. A segmented sieve is a different storage design, not an undocumented feature of this class.

### Sieve Pattern

Start with all flags true, then clear zero and one. Visit candidate p while p<=M/p. If its flag is already false, it is composite and need not start a marking pass. Otherwise mark `p*p`, `p*p+p` and later multiples through M as false.

Why is an unmarked candidate prime? A composite p would have a smaller prime divisor, whose earlier pass would already have marked it. Why start at `p*p`? Every smaller multiple `p*k` with 2<=k<p has a prime factor smaller than p and was already marked. Why stop after sqrt(M)? Every composite in the range has a prime factor at or below that bound. These arguments show both that no prime is crossed out and that no composite survives.

The division guard avoids squaring an int to test the boundary. The marking cursor is long from the initial multiplication through its final increment. The current allocation cap already keeps these values small, but the numeric policy stays explicit instead of relying on a lucky test size.

## Visual explanation

![Diagram: 10 sieve of eratosthenes](../diagrams/10-sieve-of-eratosthenes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["through 30<br/>0,1 not prime"] --> B["p=2<br/>mark 4,6,...30"]
 B --> C["p=3<br/>mark 9,12,...30"]
 C --> D["p=4 already false<br/>skip"]
 D --> E["p=5<br/>mark 25,30"]
 E --> F["p=6 fails guard<br/>ten primes remain"]
```

</details>

[Editable source](../diagrams/10-sieve-of-eratosthenes.mmd).

## Step-by-step working

For M=30, p=2 marks even values from four. Candidate three is still true and marks multiples from nine. Candidate four is already false and is skipped. Candidate five marks 25 and 30. Candidate six fails 6<=30/6. The remaining primes are 2, 3, 5, 7, 11, 13, 17, 19, 23, 29, giving ten true prime flags.

## Brute-force approach

Prepare the same boolean output by calling the tested trial-primality helper for every value. Each call independently searches for a divisor. The following actual baseline is useful for small comparisons and tests, but does not exploit shared factor work.

```java
  public static boolean[] flagsByTrial(int bound) {
    if (bound < 0 || bound > PrimeTable.MAX_BOUND)
      throw new IllegalArgumentException("bound must be in [0,5000000]");
    boolean[] prime = new boolean[bound + 1];
    for (int value = 2; value <= bound; value++)
      prime[value] = NumberTheoryPatterns.isPrimeTrial(value);
    return prime;
  }
```

Keep [PrimeTableBaselines.java](../src/main/java/atlas/math/PrimeTableBaselines.java) and [NumberTheoryPatterns.java](../src/main/java/atlas/math/NumberTheoryPatterns.java). The summed upper bound is `O(M*sqrt(M))` fixed-width work with O(M) flags. This is an upper bound, not a claimed tight count for every range.

## Improved approach

Mark multiples only from surviving prime candidates. For each prime p the pass takes roughly M/p steps. Summing over primes, with the standard reciprocal-prime bound, gives O(M log log M) construction time asymptotically. Initialising flags and counting the result add O(M), already included. The improvement is shared elimination, not an assumption that every query is free before setup.

## Java implementation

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

This is the complete [PrimeTable.java](../src/main/java/atlas/math/PrimeTable.java). Run `mvn -pl 03-basic-mathematics -am test` from the repository root. The private array cannot be changed by a caller, and each primes call returns an independent list. The cached count remains valid because the table never changes after construction.

## Detailed dry run

For M=12, after clearing zero and one, p=2 clears 4, 6, 8, 10, 12. Candidate three clears nine and twelve. Candidate four fails the root guard because 12/4=3. Surviving indices are 2, 3, 5, 7, 11. Notice that twelve can be marked more than once; assigning false again is harmless. The algorithm does not require every composite to have exactly one witness.

## Complexity analysis

For growing M, construction takes O(M log log M) time and O(M) storage. Small bounds zero and one are constant cases. isPrime and the cached primeCount take O(1) after setup. primes scans O(M) flags and returns O(pi(M)) values in new storage. The table remains O(M) while that output exists. These are word-operation costs, not arbitrary-precision index or division costs.

## Problem-solving patterns

### Prime Precomputation

Use a shared modest maximum and repeated prime membership/count queries to justify retained flags. Include preparation and memory. [Detailed guide](../../patterns/prime-precomputation.md).

### Sieve Pattern

Use surviving candidates to eliminate their composite multiples, starting at the square. A boolean table cannot answer full factorisation queries by itself. [Detailed guide](../../patterns/sieve-pattern.md).

## Edge cases

Bounds zero and one contain no primes. Bound two includes two. A prime at the inclusive endpoint must remain true. Prime squares such as 49 and 121 must be marked. Negative or over-cap construction bounds and out-of-range queries are rejected. The [Count Primes adapter](../../problem-sets/count-primes.md) instead counts strictly below its input and handles n<3 before preparing n-1.

## Common mistakes

Do not leave zero or one prime, mark p itself, stop before a square endpoint, or mix <=M with <n without translating the bound. Do not expose the mutable flag array or call a dense table constant-space. A prime-flag sieve and an SPF table share marking ideas but return different information.

## Practice problems

### Medium

- [Count Primes](../../problem-sets/count-primes.md), LeetCode 204. Translate an exclusive upper limit into an inclusive prepared range, then count the surviving flags.

## Revision notes

A sieve reuses prime-factor witnesses across a bounded range. Clear zero/one, mark from p squared, keep the inclusive endpoint clear, and charge setup, queries and returned output separately.

## Interview questions

Why must an unmarked candidate be prime? Why is p squared the first needed multiple? Why can marking stop at the root? Why does listing primes still take a scan after a count is cached? When would trial division or a segmented range be preferable?

## Related concepts

[Prime Numbers](05-prime-numbers.md) | [Prime Factorisation](09-prime-factorisation.md) | [Trial primality versus a sieve](../../comparisons/trial-primality-vs-prime-sieve.md)

Checked references | [Topic index](../README.md) | [Repository root](../../README.md)
