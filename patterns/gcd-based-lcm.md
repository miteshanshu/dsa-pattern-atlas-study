# GCD-based formula for a least common multiple

## Central idea

Compute a least common multiple by dividing one magnitude by the GCD before multiplying by the other. Handle zero and signs first, and prove the result width before trusting the expression.

## Why it works

For positive a=g*x and b=g*y, where g is the GCD, the reduced x and y are coprime. Their least common multiple therefore needs both reduced parts once and the shared g once: g*x*y=(a/g)*b. In prime exponents, the product minus the shared minimum leaves the required maximum.

## Recognition clues

The question asks for the first shared positive multiple, a joint integer period or a common denominator. A direct multiple scan grows with the numeric answer. GCD gives a much smaller reduction, provided the caller's zero and overflow semantics match the method.

## Preconditions

Inputs are signed int, the result is nonnegative long, and either zero input gives 0 by convention. Widen before abs. Magnitudes are at most 2^31, so their loose product bound 2^62 fits long. This is not a claim for arbitrary long inputs or for an int return value.

## Typical problem types

Period coincidence, common-denominator construction, and smallest-even-multiple questions. More than two values can be folded through repeated LCM calls only under a suitable wider API; the result may outgrow the original input domain even if each pair formula is correct.

## Template implementation

```java
  public static long lcm(int first, int second) {
    if (first == 0 || second == 0) return 0;
    long a = Math.abs((long) first), b = Math.abs((long) second);
    return Math.multiplyExact(a / gcdEuclid(first, second), b);
  }
```

The exact method is in [NumberTheoryPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/NumberTheoryPatterns.java) and requires gcdEuclid. Keep the complete class. Run `mvn -pl 03-basic-mathematics -am test`. The zero guard precedes division and Math.multiplyExact makes the arithmetic check explicit.

## Worked example

For 8 and 12, the GCD is 4. Compute 8/4=2, then 2*12=24. The raw product 96 is a common multiple but repeats shared factors and is not minimal. For (-8,12), the same positive 24 follows after normalising magnitudes.

## Step-by-step dry run

For 12 and 18, Euclid reaches 6. The division produces 2, and the final multiplication gives 36. For (0,18), the early branch returns 0 with no division. For (0,0), that same guard prevents division by the conventional GCD value 0.

## Pattern-specific diagram

![Diagram: gcd based lcm](diagrams/gcd-based-lcm.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["8 and 12<br/>gcd is 4"] --> B["remove shared overlap<br/>8 / 4 = 2"]
 B --> C["multiply 2 by 12<br/>result 24"]
 C --> D["24 is divisible<br/>by both 8 and 12"]
 D --> E["smaller shared multiple<br/>cannot contain all factors"]
```

</details>

[Editable source](diagrams/gcd-based-lcm.mmd).

## Complexity

For positive minimum magnitude m, GCD costs O(log(m+1)) remainder operations and the remaining fixed-width arithmetic is constant. The iterative helper uses O(1) auxiliary space. Any zero input returns in constant time. A big-integer API must account for multiplication/division bit costs and result size.

## Common variants

For lcm(n,2), a parity branch gives n when even and 2*n when odd. It is simpler for that fixed second input, but the general GCD route explains why it works. A repeated-multiple search is a baseline, not the preferred full-range implementation.

## Common mistakes

Multiplying ints before a cast, dividing after overflow, ignoring the zero guard, or assuming divide-first always makes an unrepresentable final answer safe. GCD and LCM solve related but different output questions. Normalise signs instead of returning a negative period.

## Failure conditions

Two long inputs can produce an LCM beyond long even after division. A fold over many int values may do the same and cannot be squeezed back into this int-input method without checking. The method's zero convention must also be appropriate for the application rather than being mistaken for a positive-period interpretation.

## Alternative patterns

Use a parity formula for the special second input 2. Use existing prime-factor exponents when already available. Use BigInteger or a checked failure result for a deliberately broader numeric contract. A naive search is useful for small independent test oracles, but needs its own cursor-overflow protection.

## Practice problems

[Smallest Even Multiple, Easy](../problem-sets/smallest-even-multiple.md) compares the general formula with parity. Its official n<=150 fits int; the course adapter additionally throws when a broader positive input's mathematical answer would exceed int.

## Related patterns

[Euclidean algorithm](euclidean-algorithm.md) | [Checked arithmetic](checked-arithmetic.md) | [LCM note](../03-basic-mathematics/notes/08-lcm.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
