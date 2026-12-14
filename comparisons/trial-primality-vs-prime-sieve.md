# Trial primality or a prepared prime sieve?

## Shared question

Both can decide whether a nonnegative integer is prime. To compare them fairly, keep that boolean output separate from full prime factorisation. A flag sieve does not return factors, while the trial helper can be used in a separate factor-removal algorithm with a different contract.

## Main difference

Trial primality searches for a divisor of one input at request time. It rejects small/even values early and checks odd divisors through the inclusive square-root boundary. There is no dense retained range. A prime sieve instead prepares every classification through a shared maximum M, then answers a valid membership query by looking up its flag.

## Preconditions

The trial helper accepts signed int and returns false below two. PrimeTable accepts a nonnegative inclusive bound through its explicit 5000000 allocation cap. Queries outside its prepared range are rejected, not classified as composite. A comparison on negative inputs must account for those different entry contracts rather than claiming both return the same boolean for every int.

Dense setup needs a realistic shared maximum and available memory. A huge sparse range can make it a poor choice even when individual inputs fit int. The teaching cap is a policy of this class, not a mathematical claim about the sieve's maximum input.

## Complexity and retained state

One trial query takes O(sqrt(n)) worst-case fixed-width candidate work and O(1) auxiliary space. It may stop much earlier on a small witness, but that does not remove its worst case. Q queries must pay their own searches; using `O(Q*sqrt(M))` is an upper bound when each is at most M, not a universal tight cost.

The sieve costs O(M log log M) construction time and O(M) retained flags. Q membership queries then add O(Q). Initialization and the final cached-count scan are part of construction. A cached count takes O(1), while a fresh ascending prime list still scans O(M) and allocates O(pi(M)) output storage.

## Worked workload comparison

For one request asking whether 97 is prime, trial tests 3, 5, 7, 9 and needs no table. Preparing every lower flag only for that query is extra setup. For a workload repeatedly asking about all values through 100000, the table reuses prime-factor witnesses across those values and makes later membership checks direct.

No universal break-even query count is claimed. Actual constants, memory limits, input distribution and whether a table already exists matter. An early composite witness makes many trial queries cheaper than their maximum bound; a sparse enormous maximum makes a sieve expensive even with constant-time lookup.

## Strengths and limitations

Trial division keeps memory small and supports isolated int inputs beyond the teaching table cap. A sieve suits complete bounded ranges and repeated membership/count queries. It must not expose caller-mutable flags: changing one flag could make later classifications and the cached count inconsistent. The course class keeps its array private and returns fresh prime lists.

SPF is another precomputation, but it stores a factor witness per value rather than only true/false. Choose it when decomposition is required. A segmented sieve can change range storage, but it is not this class and needs its own marking/index proof.

## Decision diagram

![Diagram: trial primality vs prime sieve](diagrams/trial-primality-vs-prime-sieve.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph SINGLE["One request"]
 A["is 97 prime?"] --> B["trial divisors<br/>3,5,7,9"]
 end
 subgraph MANY["Many bounded requests"]
 C["all values<br/>through 100000"] --> D["sieve once<br/>table fits"]
 D --> E["later queries<br/>read one flag"]
 end
 B ~~~ C
```

</details>

[Editable source](diagrams/trial-primality-vs-prime-sieve.mmd).

## Suitable problems and implementations

[Count Primes, Medium](../problem-sets/count-primes.md) asks about a complete range below n, so shared sieve work is appropriate. [Prime Number of Set Bits, Easy](../problem-sets/prime-number-of-set-bits-in-binary-representation.md) tests tiny derived counts, so the trial helper is already bounded and simple.

[NumberTheoryPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/NumberTheoryPatterns.java) contains isPrimeTrial. [PrimeTable.java](../03-basic-mathematics/src/main/java/atlas/math/PrimeTable.java) is the inclusive immutable flag table. Tests compare every prepared flag through 100000 with the independent trial algorithm and include square endpoints, memory guards and result isolation. Run `mvn -pl 03-basic-mathematics -am test`.

## How I choose

First identify the output, query count and actual maximum. If only one modest value matters, trial division is the simple starting point. If many requests share a dense affordable bound, charge setup once and retain the sieve. If factors are required, do not confuse either boolean result with a complete decomposition.

[Prime precomputation](../patterns/prime-precomputation.md) | [Sieve pattern](../patterns/sieve-pattern.md) | [Sieve note](../03-basic-mathematics/notes/10-sieve-of-eratosthenes.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
