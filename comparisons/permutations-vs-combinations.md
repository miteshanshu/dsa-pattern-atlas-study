# Permutations and combinations answer different questions

## Shared structure

Both approaches begin with n distinct candidates and choose k of them without replacement. They use the same candidate pool but disagree about answer identity. There is no meaningful claim that combinations are a faster replacement for permutations when the question requires ordered roles.

I test the distinction with two named candidates. If exchanging A and B changes the result, order matters. If the selected members remain the same answer, order is irrelevant. This simple test should happen before selecting a formula.

## Ordered roles

Choosing a captain and a deputy from five people gives five first choices and four remaining second choices. AB and BA are different assignments. P(5,2)=20. The [direct falling-product method](../03-basic-mathematics/src/main/java/atlas/math/CombinatoricsCounts.java) computes that one count with two multiplications.

If the request is to return all twenty assignments, a scalar twenty is not enough. A backtracker must construct them, and copying each answer is part of the work. The earlier [permutation-enumeration guide](../patterns/permutation-enumeration.md) keeps its complete-arrangement example and separately explains the counting contract.

## Unordered members

Choosing a two-person committee from the same five people gives C(5,2)=10. AB and BA now name the same committee. Every committee appears twice in the ordered count because there are 2! ways to order its members. Dividing twenty by two removes exactly that repeated counting.

For k selected distinct items, each unordered subset corresponds to k! ordered sequences. Thus P(n,k)=C(n,k)*k!. The division is justified by equal group size. It is not a general rule that any constrained ordered search count can be divided by k! without checking its constraints.

## Compare the contracts

### Full arrangements

Use n! when all n distinct items occupy n distinct positions. Empty input has one empty arrangement. The exact count does not contain the arrangements themselves. Duplicate visible labels require a different multiplicity argument.

### Ordered partial selection

Use the falling product P(n,k). The loop uses exactly k factors, beginning at n. At k=0 it returns one. At k=n it equals n!. Extra position restrictions can make different branches have different numbers of continuations, breaking the unrestricted product.

### Unordered selection

Use C(n,k), reduce k with symmetry, and evaluate a binomial coefficient. At k=0 and k=n the answer is one. The complete triangle of coefficients is often better built by neighboring additions than by evaluating each cell independently.

The supplied exact APIs accept 0<=n<=1000 and 0<=k<=n. Invalid selections are rejected, although some mathematical texts define an extension returning zero. The separate long-factorial method fails above twenty. The safety caps are implementation policies; the counting identities are not limited to those sizes.

## Worked classification diagram

![Diagram: permutations vs combinations](diagrams/permutations-vs-combinations.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Same 5 distinct people<br/>Select 2 without replacement"] --> B["Question 1: captain and deputy<br/>AB and BA are different"]
 B --> C["5 first choices, then 4<br/>P(5,2) = 20"]
 C -->|"Contrast: change the question"| D["Question 2: a two-person committee<br/>AB and BA are the same"]
 D --> E["Every committee has 2 orders<br/>C(5,2) = 20 / 2! = 10"]
 E --> F["Need the actual people in each answer?<br/>A scalar count is not enumeration"]
```

</details>

[Editable source](diagrams/permutations-vs-combinations.mmd).

The middle transition explicitly changes the question. It does not transform a required captain/deputy assignment into a committee merely to obtain a smaller number.

## Operation and storage costs

A factorial uses O(n) multiplications; a falling product uses k. One multiplicative binomial uses r=min(k,n-k) multiply/divide steps. Those are operation counts. BigInteger arithmetic also pays for growing operands, and the retained exact numbers occupy increasing bits.

Factorial-ratio formulas are valid with exact arithmetic, but often create larger intermediate integers than a direct small-k calculation. Using primitive factorials and dividing later is unsafe if any intermediate overflows. Computing with double and rounding afterward also lacks an exactness argument.

Explicit full-permutation output has n! rows of length n, so its time and result storage are Theta(n*n!). A formula for its count avoids that output only because it returns a different result type. The used flags/path/stack remain separate from the output storage in the enumeration method. Generating all k-subsets has its own output-size lower bound.

## Strengths and limits

Direct products make one unrestricted count small and clear. Factorial formulas make relationships between counts visible. Pascal recurrence exposes shared work across neighboring coefficients. Enumeration lets a caller inspect concrete results and apply additional checks that a plain unrestricted formula cannot express.

None of these choices erases assumptions. Reusing an item changes ordered counts to a different model. Obstacles break the simple unrestricted-grid bijection. Multiset arrangements collapse some visible orderings. Position-specific restrictions can destroy equal group sizes. State the changed model before adapting the code.

## How to choose

1. State what one answer contains and when two answers are equal.
2. Check distinctness, replacement and any extra constraints.
3. Decide whether the output is one number or actual selections.
4. Use a factorial, falling product or binomial only after its counting argument fits.
5. Select an arithmetic policy that preserves the entire calculation, including intermediates.
6. Charge for output construction or shared-table setup when the output/query workload requires it.

## Suitable problems

[Permutations](../problem-sets/permutations.md) requires actual full arrangements. [Pascal's Triangle](../problem-sets/pascals-triangle.md) requires many related coefficients, so reusing adjacent values is useful. [Unique Paths](../problem-sets/unique-paths.md) requires one count and admits a path-to-position-subset bijection only under its down/right, obstacle-free rules.

See [factorials](../patterns/factorial-counting.md), [combinations](../patterns/combination-counting.md), [the full source note](../03-basic-mathematics/notes/14-basic-combinatorics.md) and [MathWorld's ordered-selection formula](https://mathworld.wolfram.com/Permutation.html).

[Basic mathematics](../03-basic-mathematics/README.md) | [Repository root](../README.md)
