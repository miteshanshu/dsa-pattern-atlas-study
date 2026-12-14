# Pascal's Triangle

[Official problem 118](https://leetcode.com/problems/pascals-triangle/), Easy. Return the first numRows rows. Every row starts and ends with one; each interior value is the sum of the two values directly above it. The official bound is 1<=numRows<=30.

For numRows=5, the result is `[[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]`. For numRows=1, it is `[[1]]`. Rows are indexed from zero in the reasoning below, so the final row has index numRows-1.

## Required concepts and recognition

This is not a request for one coefficient. The complete triangle is the output, containing 1+2+...+numRows values. Computing each entry independently can repeat work even when the formula for one entry is efficient. I first separate the individual count from the family of related counts that must be returned.

Each row r contains C(r,0) through C(r,r). Pascal's identity connects adjacent rows by splitting subsets according to whether one distinguished item is selected. That connection explains why two-neighbor addition is correct, instead of treating the printed shape as a pattern to memorise. See [combination counting](../patterns/combination-counting.md).

## Hints in increasing detail

1. How many values does zero-based row r contain?
2. What do the first and last values count?
3. An interior coefficient can split into subsets containing a distinguished item and subsets excluding it.
4. Keep the complete previous row, create a fresh current row, and add adjacent previous values. The requested output already retains the earlier rows.

## Approach 1, evaluate each combination independently

The direct formula-based baseline fills row r with C(r,c). It is a useful connection to the source concept and is independently testable against the additive version. It does not share work between neighboring coefficients.

```java
  public static List<List<Integer>> pascalByCombinations(int numRows) {
    requireRows(numRows);
    List<List<Integer>> result = new ArrayList<>();
    for (int r = 0; r < numRows; r++) {
      List<Integer> row = new ArrayList<>();
      for (int c = 0; c <= r; c++) row.add(CombinatoricsCounts.combinations(r, c).intValueExact());
      result.add(row);
    }
    return result;
  }
```

This method uses the [compiled exact counting class](../03-basic-mathematics/src/main/java/atlas/math/CombinatoricsCounts.java), including its bounded input validation. The larger mathematical values are narrowed with intValueExact rather than silently truncated. Under the official row bound, every output entry fits int.

## Approach 2, reuse the previous row

The two edges represent choosing no items or all items, so they are one. Interior position c receives previous[c-1]+previous[c]. Each row is a new list. No row is overwritten while it is still needed, and returning the earlier rows is part of the required output rather than extra caching invented by the algorithm.

```java
  public static List<List<Integer>> pascalByAddition(int numRows) {
    requireRows(numRows);
    List<List<Integer>> result = new ArrayList<>();
    for (int r = 0; r < numRows; r++) {
      List<Integer> row = new ArrayList<>();
      row.add(1);
      for (int c = 1; c < r; c++) {
        List<Integer> previous = result.get(r - 1);
        row.add(Math.addExact(previous.get(c - 1), previous.get(c)));
      }
      if (r > 0) row.add(1);
      result.add(row);
    }
    return result;
  }
```

Both methods call this actual validation helper:

```java
  private static void requireRows(int numRows) {
    if (numRows < 1 || numRows > 30)
      throw new IllegalArgumentException("rows must be from 1 through 30");
  }
```

[Complete compiled class](../03-basic-mathematics/src/main/java/atlas/math/CombinatoricsPractice.java). Keep its imports, owning class and helpers. Run `mvn -pl 03-basic-mathematics -am test` from the repository root. The source's Math.addExact makes any unexpected overflow fail explicitly; the published problem bound keeps all valid row values representable.

## Correctness

Row zero is [1], which is correct. Assume the previous row lists all coefficients C(r-1,c). A c-subset of r distinct items either contains one distinguished item, leaving c-1 selections from the others, or excludes it, leaving c selections. These two cases are disjoint and exhaustive. Their counts add to C(r-1,c-1)+C(r-1,c)=C(r,c).

The edge cases each have exactly one subset, so the two added ones are correct. Induction gives every value in the new row, and the outer loop constructs every requested row once. Independent row allocation also preserves earlier results and avoids making every returned row an alias of the same mutable list.

## Detailed dry run

Build row index 4 from `[1,3,3,1]`. Start a new row with its left-edge one. At c=1, add previous[0]+previous[1]=1+3=4. At c=2, add 3+3=6. At c=3, add 3+1=4. Append the right-edge one. The new row is `[1,4,6,4,1]`.

No interior addition is needed for row index 1. Its two edges produce `[1,1]`. Row zero is special only because its left and right edges are the same single element, so the code appends the second edge only when r>0.

## Worked diagram

![Diagram: pascals triangle](diagrams/pascals-triangle.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Previous row, r = 3<br/>1, 3, 3, 1"] --> B["New left edge = 1"]
 B --> C["Interior c = 1<br/>1 + 3 = 4"]
 C --> D["Interior c = 2<br/>3 + 3 = 6"]
 D --> E["Interior c = 3<br/>3 + 1 = 4"]
 E --> F["New right edge = 1<br/>Row r = 4: 1, 4, 6, 4, 1"]
```

</details>

[Editable source](diagrams/pascals-triangle.mmd).

## Complexity and tradeoffs

Let R be numRows. The output has R*(R+1)/2 integer entries, so any method explicitly returning every value needs Omega(R^2) output work and space. The additive version performs Theta(R^2) fixed-width operations and stores Theta(R^2) output entries. Beyond the returned lists, its loop counters and references use O(1) auxiliary storage. The current row becomes part of that output.

The independent-coefficient baseline performs Theta(R^3) multiplicative-loop iterations in the general unit-arithmetic model: there are quadratic many cells, and coefficients near each row's middle need linear many steps. It still has quadratic output storage, plus the growing exact-integer temporaries used by a coefficient calculation. Under the official small row bound all output entries fit int; arbitrary-precision operations should not be called constant-cost for unrestricted larger rows.

The additive approach is preferable for this whole-triangle contract. Direct combination evaluation is useful for one coefficient or as a contrasting exact implementation, not an improvement in total work here. A single requested row would have a different output requirement and could use a compressed array, but it must preserve previous-row dependencies when updating.

## Edge cases and common mistakes

One requested row must return one inner list containing one. Row r has r+1 values, not r. Do not append two ones for row zero. Do not reuse the same mutable list for every result row. Do not add neighbors from a partially built current row when the recurrence requires the previous row.

At the maximum official size, the final row is index 29. Its two largest entries are C(29,14)=C(29,15)=77558760. Larger future row counts are outside this implementation's declared contract and must not be accepted by merely assuming int remains large enough. Negative counts, zero and values above thirty are rejected before construction.

## Verification

Tests check both official examples, every official row count from one through thirty, row lengths, symmetry, row sums, the largest valid entries, separate mutable row objects, independence across calls and invalid counts. The two implementations agree across the full official size range.

## Judge signature and source boundary

The actual Java judge signature is `public List<List<Integer>> generate(int numRows)` inside Solution. The course methods have descriptive names and live in a package. For a judge adaptation, use the additive body as generate and keep requireRows plus the List/ArrayList imports. The formula baseline additionally requires the exact counting helper. These excerpts are tested course methods, not a claim that a packaged class can be pasted unchanged as the judge's Solution class.

## Related material

[Basic combinatorics](../03-basic-mathematics/notes/14-basic-combinatorics.md) | [Combination guide](../patterns/combination-counting.md) | [Ordered versus unordered counts](../comparisons/permutations-vs-combinations.md) | [Unique Paths](unique-paths.md)

[Basic mathematics](../03-basic-mathematics/README.md) | [Repository root](../README.md)
