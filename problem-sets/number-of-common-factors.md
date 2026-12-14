# Number of Common Factors

Easy. LeetCode 2427. [Verified official problem](https://leetcode.com/problems/number-of-common-factors/).

## Contract

Given positive a and b, return how many positive integers divide both. Official inputs lie in 1..1000. The course implementation accepts any two positive ints and rejects nonpositive values. It returns a count, not their GCD and not a factor list.

## Pattern recognition

A shared-divisor question suggests GCD. Every divisor of gcd(a, b) divides both inputs, and every common divisor divides their GCD. Therefore counting common factors is exactly counting positive divisors of one reduced value g. Factor pairs then shorten that count to the square-root range.

## Straightforward baseline

Scan d from 1 through min(a, b), incrementing when both remainders are zero. This uses O(min(a, b)) time and O(1) auxiliary space. It is perfectly practical for the official tiny bounds and is used as an independent dense-domain oracle. The GCD reduction teaches a reusable approach for broader inputs rather than pretending the baseline cannot solve this judge.

## Hints in increasing detail

1. Distinguish the largest common factor from the number of common factors.
2. Reduce the two-input divisibility condition to the positive divisors of their GCD.
3. Each successful small divisor gives two divisors, except the square-root pair, which gives one.

## Original solution and correctness

Euclid preserves the common-divisor set and returns g. A positive d divides both a and b exactly when it divides g. The loop then visits the smaller member of every factor pair of g. It adds two for unequal members and one for a square pair, so each positive divisor of g contributes exactly once. The returned count is therefore the number of common factors of the inputs.

## Runnable Java implementation

```java
  public static int commonFactors(int first, int second) {
    requirePositive(first);
    requirePositive(second);
    int gcd = Math.toIntExact(NumberTheoryPatterns.gcdEuclid(first, second));
    int answer = 0;
    for (int divisor = 1; divisor <= gcd / divisor; divisor++) {
      if (gcd % divisor == 0) answer += divisor == gcd / divisor ? 1 : 2;
    }
    return answer;
  }
```

Keep [NumberTheoryPractice.java](../03-basic-mathematics/src/main/java/atlas/math/NumberTheoryPractice.java), its positive-input helper, and [NumberTheoryPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/NumberTheoryPatterns.java). The GCD is returned as long by the general signed-int helper. Here both inputs are positive int, so g<=min(a, b)<=Integer.MAX_VALUE and the checked int conversion is safe. Run `mvn -pl 03-basic-mathematics -am test`.

## Detailed dry run

For a=12, b=6, Euclid gives g=6. Candidate 1 has partner 6, so answer becomes 2. Candidate 2 has partner 3, so answer becomes 4. Candidate 3 fails the square-root guard because 6/3=2. Return 4. The common factors are 1,2,3,6. For 25 and 30, the GCD 5 contributes 1 and 5, giving 2. For equal squares 36 and 36, the middle divisor 6 is counted once, giving 9 total divisors.

## Decision diagram

![Diagram: number of common factors](diagrams/number-of-common-factors.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["inputs 12 and 6"] --> B["gcd is 6<br/>same common-divisor set"]
 B --> C["factor pair 1 and 6<br/>count 2"]
 C --> D["factor pair 2 and 3<br/>count 4"]
 D --> E["return 4<br/>no list allocation"]
```

</details>

[Editable source](diagrams/number-of-common-factors.mmd).

## Complexity and tradeoffs

With m=min(a, b) and g=gcd(a, b), the iterative GCD uses O(log(m+1)) fixed-width remainder steps and the count uses O(sqrt(g)) candidate steps. Auxiliary space is O(1). No divisor list is allocated. A direct common-factor scan is simpler for the published maximum 1000; the reduced method separates reusable number-theory ideas and scales better numerically.

## Boundary checks and mistakes

One and coprime pairs return 1. Equal inputs count all divisors of that value. Squares require the one-versus-two increment. Tests compare every positive pair through 80 with a direct intersection count, cover both official examples, large prime equality, squares, and invalid nonpositive inputs. Do not return the GCD itself, forget divisor 1, or broaden the adapter to signed minima while retaining its positive-only int conversion proof.

## Related material

[GCD](../03-basic-mathematics/notes/07-gcd.md) | [Euclidean algorithm](../patterns/euclidean-algorithm.md) | [Divisor pair enumeration](../patterns/divisor-pair-enumeration.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
