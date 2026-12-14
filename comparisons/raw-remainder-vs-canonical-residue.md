# Raw Java remainder or a canonical residue?

## Shared information

For a positive modulus, both describe the same congruence class. They need not be the same integer. Java's remainder follows truncating integer division and can be negative. A canonical residue chooses the unique representative in [0, m). The correct choice depends on the caller's required output and use of that value.

## Fundamental difference

Java evaluates -12%5 as -2. Canonical normalisation returns three. These values differ by exactly five, so they represent the same class. Taking abs would give two, which is not congruent to -12 modulo five. Normalisation is not a sign decoration: it preserves the class while changing the representative.

The course normalize method first computes the raw remainder in long, then adds the positive int modulus only for a negative remainder. A bounded correction is sufficient because that remainder is greater than -m. Adding m once to the original input is not enough when the input lies below -m.

## Preconditions

The comparison here uses a positive int modulus and arbitrary signed-long input. Zero and negative moduli are rejected by the course API. Java itself permits a negative nonzero divisor for remainder, but that language operation has a broader contract and is not silently exposed by this canonical API.

Modulus one gives zero for both forms. Long.MIN_VALUE needs no whole-value abs or negation. The conditional addition is performed on a bounded long remainder, so it cannot overflow. An unrelated exact arithmetic operation must be made safe before normalising its result.

## Complexity

Both primitive forms use O(1) fixed-width time and O(1) auxiliary space. Canonical normalisation adds a comparison and sometimes one bounded addition. No performance benchmark is claimed. With arbitrary-precision values, division/remainder has an operand-size cost rather than a universal constant cost.

## Worked cases

| value | m | Java % | canonical |
|---|---|---|---|
|-12|5|-2|3|
|12|5|2|2|
|0|5|0|0|
|-1|1|0|0|

For Long.MIN_VALUE and five, the raw remainder is -3 and the canonical result is two. The method never tries to represent the positive magnitude of Long.MIN_VALUE in long. For an already nonnegative remainder near Integer.MAX_VALUE, a gratuitous int addition of m could overflow; the conditional version avoids that unnecessary operation.

## Strengths and failure cases

A raw remainder is appropriate when the language-defined signed result is exactly what the caller wants. Canonical residues are useful for nonnegative table indices and for grouping values by a common representative. Two raw values -2 and three describe one class modulo five, so comparing their integer values without normalization could split a class incorrectly.

Normalization cannot repair a product or sum that has already wrapped. Reducing operands before the operation and proving its intermediate width is a separate requirement. It also cannot recover the original integer, quotient or ordering after only a residue has been kept.

## Decision diagram

![Diagram: raw remainder vs canonical residue](diagrams/raw-remainder-vs-canonical-residue.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["value -12<br/>modulus 5"] --> B["raw remainder -2<br/>raw contract stops"]
 B -->|canonical requested| C["negative remainder<br/>add modulus 5"]
 C --> D["canonical result 3<br/>same class as -2"]
```

</details>

[Editable source](diagrams/raw-remainder-vs-canonical-residue.mmd).

## Practice and implementations

[ModularArithmetic.java](../03-basic-mathematics/src/main/java/atlas/math/ModularArithmetic.java) supplies the positive-int-modulus normalisation, addition and multiplication methods. [ModularBaselines.java](../03-basic-mathematics/src/main/java/atlas/math/ModularBaselines.java) uses exact BigInteger results as tested baselines. Seeded tests check canonical range, congruence, idempotence, extreme inputs and exact-operation agreement. Run `mvn -pl 03-basic-mathematics -am test`.

[Find the Divisibility Array of a String, Medium](../problem-sets/find-the-divisibility-array-of-a-string.md) never has a negative prefix or intermediate under its contract. Its raw remainder is already canonical, so an additional negative correction would be redundant. That is a consequence of its input invariant, not permission to omit normalization in signed problems.

## Choosing deliberately

Start with the required representative interval. If signed Java remainder is intended, keep it. If classes must compare consistently or index an array, canonicalise under the proved positive-modulus contract. Before either choice, make sure the operation that produced the value did not already lose information through overflow.

[Normalisation guide](../patterns/canonical-residue-normalisation.md) | [Modular arithmetic note](../03-basic-mathematics/notes/11-modular-arithmetic.md) | [Checked arithmetic](../patterns/checked-arithmetic.md)

[Mathematics topic](../03-basic-mathematics/README.md) | [Repository root](../README.md)
