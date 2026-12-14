# Basic combinatorics counts choices without listing them

## Central idea

Before multiplying anything, I ask what makes two answers different. If A followed by B is different from B followed by A, order matters. If both describe the same selected pair, order does not matter. That one distinction changes the count.

This source row covers Factorials, Permutations and Combinations. The formulas below assume distinct items selected without replacement. They count results. They do not build the arrangements or subsets themselves.

## Why this concept exists

A search can generate every answer and count its leaves. That is useful when the actual answers must be inspected, but wasteful when the question asks only how many exist. A count can fit in a short number of machine words while the corresponding list is already too large to store.

For five distinct items, choosing an ordered pair gives twenty possibilities. Choosing an unordered pair gives ten. Arranging all five gives 120. These are different questions about the same input size, not competing formulas for one answer.

## Prerequisites

Read the [for-loop note](../../01-programming-fundamentals/notes/04-for-loops.md), [exhaustive-search analysis](../../patterns/exhaustive-search-analysis.md) and [integer overflow explanation](../../01-programming-fundamentals/notes/01-variables-and-data-types.md). The existing [permutation enumeration guide](../../patterns/permutation-enumeration.md) provides the useful contrast between counting arrangements and returning them. Exact division here is ordinary integer division with a proof that its remainder is zero. It is not modular division.

## Core explanation

### Factorials

There are n choices for the first position in a full arrangement, then n-1 for the next, until only one remains. The product `n!` is `n*(n-1)*...*1`. For `n=5`, that is `5*4*3*2*1=120`.

Zero factorial is one. There is exactly one arrangement of no items, the empty arrangement. This also makes the recurrence n!=n*(n-1)! consistent at n=1. Zero choices do not always mean zero constructions. An empty construction can be the single valid answer.

### Permutations

For an ordered selection of only k items, stop after k positions. The product is `P(n,k)=n*(n-1)*...*(n-k+1)`, which equals `n!/(n-k)!`. For P(5,2), there are five first choices and four remaining second choices, giving twenty.

When k=n, this is a complete permutation and the count is n!. When k=0, the product has no factors and its value is one. Reusing an item would change the model: each position would retain n choices, giving n^k instead. Repeated labels also need their own treatment. The formulas here must not silently count indistinguishable labels as different answers.

### Combinations

An unordered k-item selection has k! orderings. Every k-subset has the same number of orderings because the selected items are distinct. Dividing the ordered count by k! therefore removes exactly that repeated counting:

`C(n,k)=P(n,k)/k!=n!/(k!*(n-k)!)`.

Choosing k items is equivalent to deciding which n-k items to leave out, so C(n,k)=C(n,n-k). For C(5,2), twenty ordered pairs collapse into ten groups of two. The two items in one group are not new selections merely because their positions were exchanged.

These elementary identities and their proofs are supported by [Wagner's combinatorics notes](http://math.sun.ac.za/swagner/Combinatorics.pdf), chapters 1 and 2, and MathWorld's [factorial](https://mathworld.wolfram.com/Factorial.html), [permutation](https://mathworld.wolfram.com/Permutation.html) and [binomial coefficient](https://mathworld.wolfram.com/BinomialCoefficient.html) references.

## Visual explanation

![Diagram: 14 basic combinatorics](../diagrams/14-basic-combinatorics.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose 2 distinct items<br/>from A, B, C"] --> B["Ordered choices: 6<br/>AB, AC, BA, BC, CA, CB"]
 B --> C["AB and BA<br/>are the same unordered pair"]
 C --> D["AC and CA<br/>are the same unordered pair"]
 D --> E["BC and CB<br/>are the same unordered pair"]
 E --> F["Each pair appears 2! times<br/>C(3,2) = 6 / 2 = 3"]
```

</details>

[Editable source](../diagrams/14-basic-combinatorics.mmd).

The diagram groups all six ordered selections, not just one example pair. Each unordered result occurs twice. Dividing by two works because that multiplicity is uniform. Dividing an arbitrary search count by a convenient constant would not be justified.

## Step-by-step working

To count unordered choices from n=8 items with k=3, first use symmetry if it reduces the work. Here selected=min(3,5)=3. Start with result=1. Multiply by 6 and divide by 1 to get 6. Multiply by 7 and divide by 2 to get 21. Multiply by 8 and divide by 3 to get 56.

The state after step i is C(n-selected+i,i). It starts at C(5,0)=1 and ends at C(8,3)=56. Each step already represents a complete integer count, which is why division at that particular point is exact.

## Brute-force approach

The [compiled baseline class](../src/main/java/atlas/math/CombinatoricsBaselines.java) counts ordered selections by choosing an unused item recursively and undoing the choice before the next branch. Its search cap is n<=8. A leaf with no remaining positions contributes one, including the root when k=0.

This baseline stores only used flags and the active call stack. It counts leaves rather than materializing answer rows. Its running time still follows the growing search tree. If S is the number of visited prefixes, scanning n flags per internal prefix gives the safe bound O(1 + n * S), with O(n+k) auxiliary flags and stack. That is different from returning full permutations, whose output alone contains n * n! item slots.

A second baseline computes factorial ratios directly with BigInteger. It is mathematically clear, but computes large factorial values even when k is small. A third uses Pascal's recurrence, updating one row right to left so each addition still reads the previous row. These are useful comparisons and independent checks, not claims that every alternative is equally fast.

## Improved approaches and correctness

Factorial iteration maintains result=(i-1)! before multiplying by i. After the update it equals i!. Starting at one handles zero and one without a special multiplication.

The ordered-selection loop maintains the number of distinct prefixes of the processed length. Extending a prefix after i selections has n-i available choices. The product therefore counts every next prefix once and cannot reuse an item.

For one binomial coefficient, the multiplicative recurrence avoids building three complete factorials. Let r=min(k,n-k). Initially result=C(n-r,0)=1. Assuming result=C(n-r+i-1,i-1), multiplying by n-r+i and dividing by i gives C(n-r+i,i). Induction proves each quotient is exact and the final value is C(n,r)=C(n,k).

Multiply before dividing. Java integer division truncates, including BigInteger.divide. A different evaluation order can discard information. For C(6,3), a partial value of ten must become ten times six divided by three, giving twenty. Dividing ten by three first would give three and then eighteen.

## Java implementation

The complete class below uses exact integers and an explicit runnable-example budget. BigInteger methods accept 0<=n<=1000 and 0<=k<=n. This cap is an implementation policy, not a mathematical limit. The separate checked-long method accepts exactly the nonnegative inputs whose factorial fits signed long, zero through twenty. Negative inputs are invalid; a larger factorial throws rather than wrapping.

```java
package atlas.math;

import java.math.BigInteger;

/** Counts for distinct items without replacement. BigInteger-returning methods cap n at 1000. */
public final class CombinatoricsCounts {
  private CombinatoricsCounts() {}

  public static BigInteger factorial(int n) {
    requireN(n);
    BigInteger result = BigInteger.ONE;
    for (int i = 2; i <= n; i++) result = result.multiply(BigInteger.valueOf(i));
    return result;
  }

  public static long factorialLongChecked(int n) {
    if (n < 0) throw new IllegalArgumentException("negative n");
    if (n > 20) throw new ArithmeticException("factorial does not fit signed long");
    long result = 1;
    for (int i = 2; i <= n; i++) result = Math.multiplyExact(result, i);
    return result;
  }

  public static BigInteger permutations(int n, int k) {
    requireSelection(n, k);
    BigInteger result = BigInteger.ONE;
    for (int i = 0; i < k; i++) result = result.multiply(BigInteger.valueOf(n - i));
    return result;
  }

  public static BigInteger combinations(int n, int k) {
    requireSelection(n, k);
    int selected = Math.min(k, n - k);
    BigInteger result = BigInteger.ONE;
    for (int i = 1; i <= selected; i++) {
      result = result.multiply(BigInteger.valueOf(n - selected + i)).divide(BigInteger.valueOf(i));
    }
    return result;
  }

  static void requireN(int n) {
    if (n < 0 || n > 1000) throw new IllegalArgumentException("n must be from 0 through 1000");
  }

  static void requireSelection(int n, int k) {
    requireN(n);
    if (k < 0 || k > n) throw new IllegalArgumentException("k must be from 0 through n");
  }
}
```

[Compiled source](../src/main/java/atlas/math/CombinatoricsCounts.java). Run `mvn -pl 03-basic-mathematics -am test`. The [demo](../src/main/java/atlas/math/CombinatoricsDemo.java) also shows counts, Pascal rows and a grid-path count. BigInteger removes ordinary primitive overflow from these bounded calculations; it does not make arithmetic free or promise physically unlimited memory.

## Detailed dry run

For combinations(8,3), selected is three and n-selected is five.

| Step | Old | Multiply / divide | New |
|---|---:|---|---:|
| 1 | 1 | 6 / 1 | 6 |
| 2 | 6 | 7 / 2 | 21 |
| 3 | 21 | 8 / 3 | 56 |

For permutations(8,3), no grouping by order occurs. The successive products are eight, 56 and 336. Dividing 336 by 3!=6 gives the same 56 unordered choices. The trace separates the two invariants instead of mixing their intermediate values.

## Complexity analysis

Factorial performs exactly max(0,n-1) multiplications. The direct ordered product performs k multiplications. One binomial coefficient performs r=min(k,n-k) multiplications and divisions. These are arithmetic-operation counts, not constant-cost BigInteger time bounds. Operands grow with the result. Even writing a B-bit exact answer requires space for B bits.

With a fixed-width unit-cost model and representable intermediates, the corresponding loop costs are O(n), O(k) and O(r). That model is not a license to multiply overflowing long factorials and divide afterward. The checked-long factorial is limited to n=20 and uses constant workspace. BigInteger versions hold a constant number of growing integer values, not constant-bit workspace. Their stored numeric payload grows with the intermediate/result bit lengths, and internal arithmetic workspace depends on the library implementation.

The one-row Pascal baseline performs O(n*r) additions in the usual nontrivial range and retains r+1 exact integer entries. The factorial-ratio baseline performs O(n) multiplications but builds much larger intermediates than a small-k direct count. Search pays for visited prefixes. Materializing permutations or all Pascal rows has an additional output-size cost that a scalar counting formula cannot eliminate.

The zero-selection fast path executes no multiplicative loop. General complexity statements describe the algorithm as n and k vary; the runnable example's safety cap bounds the actual accepted inputs.

## Problem-solving patterns

### Factorials

Use a factorial when arranging all distinct items. A checked primitive implementation is enough only when the entire result and every intermediate fit. A factorial table can help repeated queries, but one query does not automatically justify storing all earlier results. [Detailed factorial reasoning](../../patterns/factorial-counting.md).

### Permutations

Use the falling product when selecting ordered roles without replacement. Count when only a scalar is required; use [permutation enumeration](../../patterns/permutation-enumeration.md) when actual arrangements are required. Assigning a captain and a vice-captain differs from selecting a two-person committee.

### Combinations

Use a binomial coefficient when selecting an unordered subset, or when a bijection maps the answers to selected positions. In a down/right grid path, selecting the down-move positions uniquely determines the path. Obstacles or other move rules break that simple correspondence. [Detailed combination reasoning](../../patterns/combination-counting.md).

Do not reduce factorials modulo a number and then use ordinary division. Modular division requires a valid inverse, and that inverse may not exist. The earlier [modular arithmetic note](11-modular-arithmetic.md) explains why multiplication and division have different conditions.

## Edge cases

- n=0,k=0 gives one empty selection, not zero.
- k=0 and k=n both give one combination, but k=n gives n! permutations.
- Negative dimensions and k>n are rejected by this API. Some mathematical treatments extend those binomial values to zero; that is a different explicit convention.
- Duplicate labels and selection with replacement do not satisfy the distinct-without-replacement model.
- Twenty factorial fits signed long; twenty-one factorial does not. The actual fixtures were independently computed with Python's integer arithmetic.
- BigInteger arithmetic is exact within the supported bounded inputs. Converting the answer back to int or long can still fail. Use the exact narrowing methods when information loss would be a bug.
- These methods take primitive counts, so a null array or an empty container is not an input case. Empty construction is represented by zero counts.

## Common mistakes

The usual first mistake is picking a formula before checking whether order matters. Another is treating a count as an enumeration and claiming that a formula returns every arrangement.

Computing n! in long and dividing afterward cannot repair overflow that already happened. Dividing a partial binomial product too early can truncate. Updating a one-row Pascal table left to right reuses the current row instead of the previous one. Assuming all arithmetic is constant-cost hides the size of exact answers.

A grid bounded by one hundred rows and columns does not necessarily have an int-sized path count. The official answer-size promise is an additional condition. The supplied practice helpers use exact arithmetic and reject an unrepresentable int result explicitly.

## Practice problems

### Easy

[Pascal's Triangle](../../problem-sets/pascals-triangle.md) connects binomial counts to an entire output triangle. Compare computing each coefficient independently with reusing adjacent values. The latter avoids repeated work across the required quadratic output.

### Medium

[Unique Paths](../../problem-sets/unique-paths.md) maps a path to chosen move positions. Compare the direct binomial count with a complete additive-grid baseline. Neither method permits obstacles or diagonal moves without changing the model.

These difficulty labels and actual Java signatures were checked against the official statements.

## Revision notes

First fix the answer identity: order, repetition and distinctness. Then choose factorial, falling product or binomial coefficient. Prove that each multiplication counts available choices and each division removes a uniform multiplicity. Separate operation counts, integer bit costs and output size. State the accepted input policy before using code.

## Interview questions

1. Why is zero factorial one, and where does that appear in a recursion base case?
2. Why does a k-subset correspond to exactly k! ordered selections?
3. What invariant makes each multiplicative binomial division exact?
4. Why can factorial ratios overflow when the final coefficient would fit?
5. When is Pascal addition better than independently evaluating every coefficient?
6. Which path rules are required before the grid problem becomes a combination count?
7. Why is a constant number of BigInteger variables not constant-bit storage?

## Related concepts

See [permutation enumeration](../../patterns/permutation-enumeration.md), [exhaustive search](../../patterns/exhaustive-search-analysis.md), [the ordered-versus-unordered comparison](../../comparisons/permutations-vs-combinations.md) and [modular arithmetic](11-modular-arithmetic.md). Counting is the result type here. Backtracking and dynamic programming remain separate techniques whose own later source rows are not completed by these examples.

[Basic mathematics](../README.md) | [Repository root](../../README.md)
