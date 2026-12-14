# Sieve pattern: eliminate candidates with shared witnesses

## Central idea

A surviving prime candidate marks its composite multiples across a range. Shared elimination replaces repeated independent searches for divisors. The table records which candidates have already been disproved.

## Why it works

A composite candidate has a smaller prime factor, so an unmarked candidate is prime. For a prime p, every smaller multiple `p*k` with 2<=k<p already has a smaller prime factor. Starting at p squared misses nothing new. Every composite through M has a prime factor at most sqrt(M), so all composites are eventually marked.

## Recognition clues

The task asks for a classification of many values in a dense bounded range and one discovered witness can eliminate many candidates. Here the witness is a prime divisor. Seeing an array alone is not a reason to use a sieve; the elimination relation must be proved.

## Preconditions

Use nonnegative bounds, explicitly remove zero and one, retain an inclusive endpoint and keep marking arithmetic in range. This constructor has an explicit 5000000 allocation cap. Its boolean table is not an SPF table, and a composite may be marked repeatedly.

## Typical problem types

All-prime flags, bounded prime counts and reusable primality preprocessing. Other sieve-like algorithms may store smallest factors or multiplicative functions, but they need different update invariants and are not supplied by this boolean constructor.

## Template implementation

```java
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
```

This is the exact constructor excerpt from [PrimeTable.java](../03-basic-mathematics/src/main/java/atlas/math/PrimeTable.java). Keep its fields, imports and query methods in the complete compiled class. Run `mvn -pl 03-basic-mathematics -am test`.

## Worked example

For prime five, the smaller products 10, 15, 20 already have witnesses two or three. 25 is the first multiple whose cofactor is not smaller than five, so marking from 25 is sufficient. Starting from five itself would incorrectly remove a prime.

## Step-by-step dry run

For M=30, candidate two marks even composites from four. Three marks from nine. Four is already false and is skipped. Five marks 25 and 30. Six fails the root guard. Re-marking 30 is harmless; requiring each composite to be marked exactly once would describe a different sieve.

## Pattern-specific diagram

![Diagram: sieve pattern](diagrams/sieve-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["prime 5<br/>consider earlier products"] --> B["10=5*2<br/>marked by 2"]
 B --> C["15=5*3<br/>marked by 3"]
 C --> D["20=5*4<br/>marked by 2"]
 D --> E["25=5*5<br/>start new marking"]
```

</details>

[Editable source](diagrams/sieve-pattern.mmd).

## Complexity

Initialization and final counting take O(M). Prime marking passes sum roughly M/p steps over prime p, yielding O(M log log M) asymptotic construction time and O(M) storage. This bound uses the reciprocal-prime result; it is not obtained by counting every pass as a full M scan.

## Common variants

Starting at `2*p` is correct but repeats already handled smaller products. An odd-only layout saves a constant factor with a different index mapping. A linear sieve has a different once-per-composite invariant and should not be used to justify this implementation's bound.

## Common mistakes

Leaving one true, marking p itself, using a strict root boundary, reading beyond M, or taking `p*p` in an unchecked narrow type. Marking passes must advance by p, not by one. A false flag is a composite witness only for values at least two; zero and one were cleared separately.

## Failure conditions

Without a justified elimination relation, marking can remove valid answers or miss invalid ones. A huge bound can exhaust dense memory even when the loop arithmetic is safe. A boolean-only table does not retain the factor needed for direct decomposition.

## Alternative patterns

Trial primality uses no retained range. SPF retains factor witnesses for later decomposition. Segmentation changes storage to a bounded interval. Choose according to the required query and numeric range, not because all these algorithms mention primes.

## Practice problems

[Count Primes, Medium](../problem-sets/count-primes.md) exercises the exclusive-versus-inclusive boundary. Square cases such as 49 and 121 expose omitted endpoints in the table tests.

## Related patterns

[Prime precomputation](prime-precomputation.md) | [Square-root optimisation](square-root-optimisation.md) | [Trial versus sieve](../comparisons/trial-primality-vs-prime-sieve.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
