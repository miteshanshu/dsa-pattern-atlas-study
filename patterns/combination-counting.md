# Combination counting forgets the order of selected items

## Central idea

A combination is a selected subset, not a sequence. If the selected items are distinct, every k-item subset has exactly k! orderings. Dividing the ordered-selection count by that uniform multiplicity gives C(n,k).

## Why it works

Ordered selections can be partitioned into groups with the same selected members. A group has all k! orders of those members. No ordered selection belongs to two groups, and every group has equal size. Therefore C(n,k)=n!/(k!*(n-k)!). Choosing the omitted items instead gives the symmetry C(n,k)=C(n,n-k).

For direct evaluation, set r=min(k,n-k). After i loop steps, result represents C(n-r+i,i). The next numerator and denominator follow the binomial recurrence. Each quotient is an integer because it counts a complete family of subsets. BigInteger division itself only truncates; the invariant proves that nothing is lost here.

## Recognition clues

Look for committees, selected positions, or paths that can be described by choosing the positions of one repeated move type. Exchanging two selected members must not create a new answer. If the members instead occupy different roles, order matters and the falling product is appropriate. An obstacle grid does not automatically retain the unrestricted path-position bijection.

## Preconditions

There are n distinct candidates, exactly k selections and no replacement. This implementation accepts 0<=n<=1000 and 0<=k<=n. It rejects negative or oversized dimensions rather than adopting the mathematical convention that out-of-range coefficients can be extended to zero. A course input budget is not a mathematical upper bound. Repeated labels and choosing with replacement require different formulas and are not silently supported.

## Typical problem types

Unordered teams, choosing marked positions in a fixed-length word, simple down/right grid paths, and the entries of Pascal's triangle. Before using the formula, describe the correspondence between one answer and one chosen subset. If that mapping is not unique in both directions, the coefficient may overcount or undercount.

## Template implementation

```java
  public static BigInteger combinations(int n, int k) {
    requireSelection(n, k);
    int selected = Math.min(k, n - k);
    BigInteger result = BigInteger.ONE;
    for (int i = 1; i <= selected; i++) {
      result = result.multiply(BigInteger.valueOf(n - selected + i)).divide(BigInteger.valueOf(i));
    }
    return result;
  }
```

Use the [complete class](../03-basic-mathematics/src/main/java/atlas/math/CombinatoricsCounts.java), including validation and imports. Run `mvn -pl 03-basic-mathematics -am test`. Floating-point factorial ratios are not needed.

## Worked example

For C(8,3), there are 56 unordered triples. Ordered triples have `8*7*6=336` possibilities. Each triple appears in 3!=6 orders, so 336/6=56. The multiplicative evaluator reaches the same result without constructing 8!, 3! or 5!.

## Step-by-step dry run

With n=8 and r=3, start at C(5,0)=1. The first step is `1*6/1=6`. The second is `6*7/2=21`. The third is `21*8/3=56`. Each new state is another complete binomial coefficient, not an arbitrary fraction waiting to be rounded at the end.

## Pattern-specific diagram

![Diagram: combination counting](diagrams/combination-counting.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["C(8,3): selected = 3<br/>Start with C(5,0) = 1"] --> B["i = 1: multiply 6, divide 1<br/>C(6,1) = 6"]
 B --> C["i = 2: multiply 7, divide 2<br/>C(7,2) = 21"]
 C --> D["i = 3: multiply 8, divide 3<br/>C(8,3) = 56"]
 D --> E["Each prefix quotient is exact<br/>No floating-point rounding"]
```

</details>

[Editable source](diagrams/combination-counting.mmd).

## Complexity

The direct method performs r multiplications and r divisions. Under a fixed-width model with representable intermediates, that is O(r) time and a constant number of scalar variables. BigInteger operands grow, so the real exact-arithmetic cost also depends on their bit lengths. Constant reference count is not constant-bit memory.

The factorial-ratio baseline performs O(n) multiplications and creates larger factorial intermediates. It is valid exact arithmetic, but inefficient for a small k in a much larger n. The [baseline class](../03-basic-mathematics/src/main/java/atlas/math/CombinatoricsBaselines.java) also provides a one-row Pascal calculation:

```java
  public static BigInteger combinationsByPascal(int n, int k) {
    CombinatoricsCounts.requireSelection(n, k);
    int selected = Math.min(k, n - k);
    BigInteger[] row = new BigInteger[selected + 1];
    Arrays.fill(row, BigInteger.ZERO);
    row[0] = BigInteger.ONE;
    for (int size = 1; size <= n; size++) {
      for (int j = Math.min(size, selected); j >= 1; j--) row[j] = row[j].add(row[j - 1]);
    }
    return row[selected];
  }
```

For r>0, the Pascal baseline performs O(n*r) additions and retains r+1 growing exact entries. At r=0, its outer loop still runs n times, although there are no additions. Right-to-left updates preserve the old row's left neighbor. This form is useful as an addition-only check and for related families of queries. It is not universally faster than multiplication/division.

## Common variants

Pascal's identity partitions subsets by whether they contain one distinguished item. Its edges are one, including C(0,0). A full triangle can reuse the previous row rather than independently evaluating every coefficient. Repeated queries may justify a prepared table, but its memory and setup must be charged. Modular combinations require separate inverse and modulus conditions.

## Common mistakes

Dividing before multiplying may truncate. Computing factorials in a primitive type may overflow even when the coefficient would fit. Treating C(n,k) and P(n,k) as interchangeable loses the order condition. Updating a compressed Pascal row left to right changes its dependency. Assuming negative k returns zero contradicts this API's documented rejection policy.

## Failure conditions

The model changes when repetition is permitted, labels are indistinguishable, choices have different weights, or restrictions make some subsets invalid. A scalar coefficient also cannot return the actual selected members. A bounded grid can have a count larger than int; converting with intValue would silently lose information, whereas intValueExact rejects it.

## Alternative patterns

Use [factorial counting](factorial-counting.md) when all items are arranged, and [permutation reasoning](permutation-enumeration.md) for ordered roles or explicit orderings. Use additive state transitions for constrained paths. Use backtracking when concrete subsets are needed. The distinction starts with the output, not the appearance of a factorial in a formula.

## Practice problems

[Pascal's Triangle](../problem-sets/pascals-triangle.md) compares independent coefficient evaluation with shared row construction. [Unique Paths](../problem-sets/unique-paths.md) proves the correspondence between a path and its chosen down-move positions.

## Related patterns

See the [complete combinatorics note](../03-basic-mathematics/notes/14-basic-combinatorics.md), [comparison](../comparisons/permutations-vs-combinations.md), [binomial reference](https://mathworld.wolfram.com/BinomialCoefficient.html) and [academic proof](http://math.sun.ac.za/swagner/Combinatorics.pdf), chapters 1 and 2.

[Basic mathematics](../03-basic-mathematics/README.md) | [Repository root](../README.md)
