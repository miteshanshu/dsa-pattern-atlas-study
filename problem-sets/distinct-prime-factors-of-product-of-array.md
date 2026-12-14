# Distinct Prime Factors of Product of Array

Medium. LeetCode 2521. [Verified official problem](https://leetcode.com/problems/distinct-prime-factors-of-product-of-array/).

## Contract

Given 1..10^4 array entries, each in 2..1000, return the number of distinct prime factors in their product. The course methods enforce those bounds, do not mutate the array, and never construct the product. A null array is rejected separately from an invalid length or value. Repeated copies of the same prime contribute only one to the final answer.

## Pattern recognition

The requested output is prime membership, not the numeric product. Multiplying factorisations adds exponents: prime p appears in the product exactly when it appears in at least one entry. Therefore take a union of per-entry prime factors. Many entries share a small maximum value, so both on-demand trial division and one reusable SPF table are reasonable choices.

## Straightforward baseline

Factor each entry by scanning candidate divisors up to that entry and collect successful primes in a set. This avoids the giant product but can take O(N*M) candidate work for N values bounded by M. Constructing a BigInteger product first is unnecessary even if it avoids overflow: it creates a much larger object and a harder factorisation problem just to recover information already present in the inputs.

## Hints in increasing detail

1. Do not multiply the entries. Think about which primes occur anywhere.
2. Fully factor each entry, then add the factors to a set so multiplicity and repeated entries do not inflate the result.
3. Compare a shrinking-residual trial helper with one SPF table built through the largest entry. Include setup cost in that comparison.

## Original solutions and correctness

The trial method factors each input exactly, including multiplicity, and adds its factors to a shared set. The SPF method builds a valid smallest-factor table once, then obtains the same per-entry prime factors by repeated lookup/division. In either case, a prime belongs to the accumulated set after a prefix exactly when it divides at least one entry in that prefix. Prime exponents add when entries are multiplied, so that is also exactly when its exponent in the prefix product is positive. At the end, the set is the distinct prime-factor set of the full mathematical product, and its size is the required answer.

## Runnable Java implementations

On-demand trial division:

```java
  public static int distinctPrimeFactorsTrial(int[] values) {
    validateFactorArray(values);
    Set<Integer> factors = new HashSet<>();
    for (int value : values) factors.addAll(NumberTheoryPatterns.primeFactorsTrial(value));
    return factors.size();
  }
```

One shared SPF table:

```java
  public static int distinctPrimeFactorsSpf(int[] values) {
    int maximum = validateFactorArray(values);
    SmallestPrimeFactors table = new SmallestPrimeFactors(maximum);
    Set<Integer> factors = new HashSet<>();
    for (int value : values) factors.addAll(table.factorize(value));
    return factors.size();
  }
```

Keep [NumberTheoryPractice.java](../03-basic-mathematics/src/main/java/atlas/math/NumberTheoryPractice.java), including validateFactorArray, and the complete [NumberTheoryPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/NumberTheoryPatterns.java) and [SmallestPrimeFactors.java](../03-basic-mathematics/src/main/java/atlas/math/SmallestPrimeFactors.java) helpers. The validator returns the actual largest entry for the SPF bound. Run `mvn -pl 03-basic-mathematics -am test`. A judge submission needs its required Solution wrapper and helper logic, no repository-package import or personal solve claim.

## Detailed dry run

For [6,10,15], factor 6 into[2,3], giving set {2,3}. Factor 10 into[2,5], giving{2,3,5}. Factor 15 into[3,5], leaving the set unchanged. Return 3. The product 900 is not needed. For the official[2,4,3,7,10,6], the final set is{2,3,5,7}, so return 4. For [2,4,8,16], every factor is 2 despite differing multiplicities, so return 1.

## Decision diagram

![Diagram: distinct prime factors of product of array](diagrams/distinct-prime-factors-of-product-of-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["entries 6, 10, 15<br/>do not build their product"] --> B["6 adds primes 2 and 3<br/>set is 2, 3"]
 B --> C["10 adds 2 and 5<br/>set is 2, 3, 5"]
 C --> D["15 adds 3 and 5<br/>set stays 2, 3, 5"]
 D --> E["return set size 3<br/>multiplicity is not counted"]
```

</details>

[Editable source](diagrams/distinct-prime-factors-of-product-of-array.mmd).

## Complexity and tradeoffs

Let N be the array length, M its largest value, and U the number of distinct prime factors found. Trial factorisation costs O(N*sqrt(M)) fixed-width candidate work in the worst case, with expected constant-time set insertions. The set plus one temporary factor list uses O(U+log(M)) auxiliary space. SPF preparation costs O(M log log(M)) time and O(M) storage; the N queries add O(N log(M)) factor work in the worst case. Including the set and one temporary factor list, its auxiliary space is O(M+U+log(M)). Initial validation adds O(N) time to both. For the published M<=1000, both are practical; SPF's repeated-query benefit is a workload tradeoff, not an automatic win for every tiny array.

## Boundary checks and mistakes

Tests cover both official examples, prime powers, repeated primes, overlapping factor sets, a singleton, all permitted values,400 seeded arrays with an independent prime-divisibility oracle, and 10000 copies of 1000 whose mathematical product cannot fit long. Input snapshots verify no mutation. Invalid lengths, values and null arrays are checked. Do not count emitted copies, use a sum instead of a set size, omit a leftover prime, build the table through the array product, or rebuild it per entry.

## Related material

[Prime Factorisation](../03-basic-mathematics/notes/09-prime-factorisation.md) | [Trial division](../patterns/trial-division.md) | [SPF tables](../patterns/smallest-prime-factor.md) | [Approach comparison](../comparisons/trial-division-vs-smallest-prime-factor.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
