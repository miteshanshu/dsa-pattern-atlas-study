# Factorial counting multiplies the remaining choices

## Central idea

When all n distinct items must occupy n different positions, each placement leaves one fewer choice. Multiplying those remaining choices gives n!. The product counts arrangements without creating their contents.

## Why it works

Every first choice can be followed by every valid ordering of the remaining items. Those groups are disjoint because their first item differs. This gives n choices times (n-1)! arrangements in each group. Repeating that argument gives the factorial product. There is one empty arrangement, so 0!=1 is the correct stopping value, not a special exception to the counting model.

## Recognition clues

Look for all distinct people assigned to distinct positions, all items arranged in a line, or an ordering count that uses each item exactly once. The word "ways" alone is not enough. A committee ignores order. Selecting only some positions uses a falling product. Repeated labels do not produce n! different visible arrangements.

## Preconditions

Items are distinguishable and used without replacement. Every complete arrangement has n positions. The mathematical domain is a nonnegative integer. The runnable exact example caps n at 1000 to keep work bounded; that is a course implementation policy. The checked-long variant supports zero through twenty because twenty-one factorial exceeds signed long. Neither method takes a container whose duplicates or null elements it could inspect.

## Typical problem types

Counts of full schedules without extra restrictions, arrangement-size checks before exhaustive search, and factorial terms inside exact selection formulas. Extra adjacency restrictions usually remove many arrangements, so multiplying all remaining choices unchanged would overcount.

## Template implementation

```java
  public static BigInteger factorial(int n) {
    requireN(n);
    BigInteger result = BigInteger.ONE;
    for (int i = 2; i <= n; i++) result = result.multiply(BigInteger.valueOf(i));
    return result;
  }
```

Use the [complete compiled class](../03-basic-mathematics/src/main/java/atlas/math/CombinatoricsCounts.java), including requireN and the BigInteger import. The following separate method makes the fixed-width boundary explicit:

```java
  public static long factorialLongChecked(int n) {
    if (n < 0) throw new IllegalArgumentException("negative n");
    if (n > 20) throw new ArithmeticException("factorial does not fit signed long");
    long result = 1;
    for (int i = 2; i <= n; i++) result = Math.multiplyExact(result, i);
    return result;
  }
```

Run `mvn -pl 03-basic-mathematics -am test`. Checked multiplication does not turn an unrepresentable result into a valid one. It provides a clear failure policy instead of silent wraparound.

## Worked example

Five distinct people can take the first position in five ways. Each choice leaves four possible second people, then three, two and one. The result is 120. This is not the number of two-person committees, and it does not return a list of those 120 arrangements.

## Step-by-step dry run

Start with result one. Multiplying by two gives two, by three gives six, by four gives 24, and by five gives 120. Before multiplying by i, result equals (i-1)!. Afterward it equals i!. For n=0 or n=1, no iteration is needed and the empty product remains one.

## Pattern-specific diagram

![Diagram: factorial counting](diagrams/factorial-counting.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Empty product: result = 1<br/>0! and 1! are both 1"] --> B["i = 2<br/>1 times 2 = 2"]
 B --> C["i = 3<br/>2 times 3 = 6"]
 C --> D["i = 4<br/>6 times 4 = 24"]
 D --> E["i = 5<br/>24 times 5 = 120"]
 E --> F["5! counts full arrangements<br/>of 5 distinct items"]
```

</details>

[Editable source](diagrams/factorial-counting.mmd).

## Complexity

There are exactly max(0,n-1) multiplications. Under a representable fixed-width unit-cost model, the loop is O(n) time with O(1) workspace. The checked-long implementation has a fixed supported range, so actual work is bounded by nineteen multiplications.

BigInteger changes the arithmetic model. A constant number of object references is not constant-bit storage. Intermediate products and the answer grow, multiplication cost depends on their bit lengths, and library-internal workspace is not specified here. Count multiplications separately from the cost of each multiplication. A recursive factorial has the same product structure but retains O(n) call frames; it does not remove repeated work compared with this simple iterative loop.

## Common variants

A prefix factorial table avoids rebuilding earlier products across repeated queries, at the cost of storing all table entries. Exact factorial ratios are a direct baseline for permutations and combinations, but may build values much larger than the requested answer. A modular factorial has a different output contract. Dividing reduced residues afterward is invalid unless the needed inverse exists.

## Common mistakes

Starting at zero makes every nonempty factorial zero. Returning zero for 0! breaks empty constructions. Computing in int or long and converting an already-overflowed result to BigInteger does not recover the value. Claiming n! operations because the answer is n! confuses numeric magnitude with runtime.

## Failure conditions

If items are repeated, some position changes are not visibly different. If only k items are selected, the product stops after k choices. If adjacency or resource constraints remove arrangements, the unrestricted product is no longer the answer. If actual arrangements are requested, this scalar result does not satisfy the output contract.

## Alternative patterns

Use a [falling product](permutation-enumeration.md#counting-ordered-selections-is-a-different-output-contract) for ordered selection of only k items. Use [combinations](combination-counting.md) when order does not distinguish answers. Use the original backtracker when the complete arrangements are required. For repeated-label arrangements, derive the appropriate multiplicity correction rather than applying the distinct-item formula unchanged.

## Practice problems

[Permutations](../problem-sets/permutations.md) is an explicit enumeration problem whose answer count is n! for distinct input. [Pascal's Triangle](../problem-sets/pascals-triangle.md) and [Unique Paths](../problem-sets/unique-paths.md) show why a factorial-based formula is often better evaluated through a different recurrence.

## Related patterns

See the [complete combinatorics note](../03-basic-mathematics/notes/14-basic-combinatorics.md), [ordered-versus-unordered comparison](../comparisons/permutations-vs-combinations.md) and [MathWorld factorial reference](https://mathworld.wolfram.com/Factorial.html).

[Basic mathematics](../03-basic-mathematics/README.md) | [Repository root](../README.md)
