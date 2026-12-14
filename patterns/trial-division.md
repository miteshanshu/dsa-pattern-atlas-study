# Trial division: test a witness or remove a factor

## Central idea

Try small positive divisors and use a zero remainder as an exact divisibility witness. A primality question only needs to find one witness. A factorisation question must remove and record every occurrence before continuing.

## Why it works

Every composite positive integer has a factor at most its square root. During factorisation, after smaller divisors have been removed, the smallest divisor that still succeeds must be prime. Otherwise one of its smaller prime factors would still divide the residual and would already have been removed. When no candidate can fit below the residual's square root, a residual greater than one is itself prime.

## Recognition clues

The question asks whether a number is prime, requests its prime factors, or needs prime-factor membership without a large product. Inputs are small enough that scanning candidate divisors is affordable. There is no existing reusable bounded table.

## Preconditions

Primality returns false for every signed int below 2. Factorisation accepts positive int only and returns an ascending list with multiplicity; one produces an empty list. These are intentionally different contracts. Zero has no finite prime-factor list under this API, and negative input needs an explicit sign policy rather than being silently accepted.

## Typical problem types

One-off primality checks, decomposing a modest integer, and collecting the union of factors across array entries. A factor list such as 2,2,3 describes 12; a distinct-factor set would instead be 2,3. Keep that output distinction visible.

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

Factorisation changes a residual and must preserve repeated factors:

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

Both are exact excerpts from [NumberTheoryPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/NumberTheoryPatterns.java). The second method also needs the class's requirePositive helper. Keep the complete class and run `mvn -pl 03-basic-mathematics -am test`. These excerpts are not standalone judge classes.

## Worked example

For 84, remove 2 twice to get 21. Remove 3 to get 7. The next candidate 4 cannot be at or below sqrt(7), so append 7. The result 2,2,3,7 reconstructs 84. Keeping a fixed original bound would still work but waste checks after the residual shrinks.

## Step-by-step dry run

Start residual 84 and empty factors. First division gives residual 42 and list [2]. The next division gives 21 and[2,2]. Candidate 3 divides once, giving 7 and[2,2,3]. The bound fails at 4. Appending the leftover 7 gives the final list. During candidate removal, the product of emitted factors times the residual stays 84. The final leftover is appended to complete the returned product; the stored residual does not need another update.

## Pattern-specific diagram

![Diagram: trial division](diagrams/trial-division.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["factor 84<br/>residual = 84"] --> B["divide by 2 twice<br/>emit 2, 2; residual 21"]
 B --> C["divide by 3 once<br/>emit 3; residual 7"]
 C --> D["next candidate 4<br/>4 > 7 / 4"]
 D --> E["append residual 7<br/>factors: 2, 2, 3, 7"]
```

</details>

[Editable source](diagrams/trial-division.mmd).

## Complexity

Primality uses O(sqrt(n)) fixed-width arithmetic operations and O(1) extra space. Factorisation also has O(sqrt(n)) worst-case scanning, while repeated successful divisions number at most O(log(n)). It returns O(log(n)) factors in the worst case, such as powers of two. Apart from the returned list, its counters use O(1) auxiliary space. None of these bounds count arbitrary-precision division as constant time.

## Common variants

Skip even candidates after handling 2 for primality. Factorisation can similarly remove 2 before scanning odds. A prime-only candidate list requires precomputation. A smallest-prime-factor table pays setup and O(M) storage to accelerate repeated queries through M. These are workload choices, not correctness requirements for plain trial division.

## Common mistakes

Using if instead of while loses multiplicity. Forgetting the leftover residual loses the last prime. Returning true after one failed candidate confuses absence of one witness with absence of all witnesses. Reusing a primality early return in a full factorisation stops too soon.

## Failure conditions

Scanning to sqrt(n) can still be too slow when n is huge. An unguarded candidate square can overflow. If a repeated-division loop is entered with a zero residual, division leaves zero forever. The positive-domain guard excludes that state; an outer loop bound is not a valid definition of zero's factorisation.

## Alternative patterns

Use a sieve for all prime flags in a bounded range or SPF for many bounded factorisation queries. Use more advanced deterministic/probabilistic primality methods only with their own domains and guarantees. A boolean prime flag does not replace a required factor list.

## Practice problems

[Prime Number of Set Bits, Easy](../problem-sets/prime-number-of-set-bits-in-binary-representation.md) uses the boolean variant on a derived count. [Distinct Prime Factors of Product of Array, Medium](../problem-sets/distinct-prime-factors-of-product-of-array.md) uses complete per-entry factorisation followed by set union, with both trial and SPF implementations.

## Related patterns

[Square-root optimisation](square-root-optimisation.md) | [Linear traversal](linear-traversal.md)

[Prime numbers note](../03-basic-mathematics/notes/05-prime-numbers.md) | [Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
