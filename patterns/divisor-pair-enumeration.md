# Divisor pair enumeration with ordered output

## Central idea

One successful small divisor gives two outputs: d and n/d. Visit the small side once, keep the perfect-square pair only once, and organise the two halves according to the requested output order.

## Why it works

Every positive factor pair has a member at most sqrt(n). As the successful small members increase, their large partners decrease. Recording those large partners and then reversing that collection produces increasing order. All unequal large members exceed the root, so they belong after the entire small half.

## Recognition clues

The question needs every divisor, a divisor count, a sum, or a factor-pair arrangement. The word every matters: unlike primality, a first witness is not a reason to stop. Ask whether the answer needs sorted values or only a scalar aggregate.

## Preconditions

The compiled method accepts positive int and returns all positive divisors in ascending order. One returns [1]. Zero and negatives are rejected. It allocates fresh lists rather than exposing shared mutable state. Candidate divisors are strictly positive, so the quotient guard has its intended meaning.

## Typical problem types

Listing positive divisors, enumerating integer rectangle dimensions, counting common factors after a GCD reduction, and summing proper divisors. For proper divisors, exclude the input itself; for unordered factor pairs, one pair is one output rather than two individual divisors.

## Template implementation

```java
  public static List<Integer> divisors(int value) {
    requirePositive(value);
    List<Integer> small = new ArrayList<>();
    List<Integer> large = new ArrayList<>();
    for (int candidate = 1; candidate <= value / candidate; candidate++) {
      if (value % candidate != 0) continue;
      small.add(candidate);
      int partner = value / candidate;
      if (partner != candidate) large.add(partner);
    }
    for (int i = large.size() - 1; i >= 0; i--) small.add(large.get(i));
    return small;
  }
```

This exact method belongs to [NumberTheoryPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/NumberTheoryPatterns.java) and needs requirePositive. Keep the complete class. Run `mvn -pl 03-basic-mathematics -am test`. A count-only implementation should not copy the list allocations unnecessarily.

## Worked example

For 100, the small factors are 1,2,4,5,10. Unequal partners arrive 100,50,25,20. Reversing them gives 20,25,50,100, so the returned result is 1,2,4,5,10,20,25,50,100. The root 10 occurs once.

## Step-by-step dry run

At candidate 1, the collections are small[1], large[100]. At 2, append 2 and 50; at 4, append 4 and 25; at 5, append 5 and 20. At 10, append only 10. The collection of larger partners is then traversed from its final element back to its first. Failed candidates emit nothing.

## Pattern-specific diagram

![Diagram: divisor pair enumeration](diagrams/divisor-pair-enumeration.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["100: successful small side<br/>1, 2, 4, 5, 10"] --> B["partners in discovery order<br/>100, 50, 25, 20"]
 B --> C["10 pairs with itself<br/>do not add it twice"]
 C --> D["reverse the large partners<br/>20, 25, 50, 100"]
 D --> E["append after small side<br/>the full list is sorted"]
```

</details>

[Editable source](diagrams/divisor-pair-enumeration.mmd).

## Complexity

The scan costs Theta(sqrt(n)) fixed-width candidate work. Reassembling the output adds O(tau(n)) work. The returned list occupies O(tau(n)); the temporary large-partner collection also occupies O(tau(n)). A count or sum can instead keep O(1) auxiliary state. Output order is why this exact implementation retains a second list.

## Common variants

Return a count by adding one for a square pair and two otherwise. Return a sum by adding the distinct members. Return unordered factor pairs without flattening them. Sorting an unsorted divisor list is another option, but it adds O(tau(n) log(tau(n))) sorting work and should be stated.

## Common mistakes

Double-counting a square root, forgetting 1, assuming the large partners arrive sorted upward, or silently omitting the temporary list from space complexity. A full-divisor list includes n; the proper-divisor practice must not.

## Failure conditions

The finite positive-list contract excludes zero. Large arbitrary-precision inputs need a different arithmetic model. A pair optimisation only applies when a verified relation recovers the partner; it does not shorten an arbitrary membership scan.

## Alternative patterns

Use a simple 1..n scan as a small-domain oracle. Use a count/sum loop when values are not required. Use prime-factor exponents for specialised divisor-count queries only after their multiplicity rules are understood. Use SPF when repeated factorisation, not sorted divisor enumeration, is the central workload.

## Practice problems

[Perfect Number, Easy](../problem-sets/perfect-number.md) uses paired proper-divisor sums. [Number of Common Factors, Easy](../problem-sets/number-of-common-factors.md) combines GCD with a pair count. Both differ from returning this method's sorted list.

## Related patterns

[Square-root loop](square-root-loop.md) | [Square-root optimisation](square-root-optimisation.md) | [Factors note](../03-basic-mathematics/notes/06-factors-and-divisors.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
