# Unique Paths

[Official problem 62](https://leetcode.com/problems/unique-paths/description/?tab=Description), Medium. A robot starts at the top-left cell of an m-by-n grid and must reach the bottom-right cell. It may move only down or right. Return the number of different paths.

The official dimensions satisfy 1<=m,n<=100. The statement separately promises that its test answers are at most 2*10^9. Those are two conditions. Dimensions alone do not imply an int-sized path count. The supplied methods check dimension bounds, calculate exactly, and reject a count that cannot be represented as int.

The official examples are m=3,n=7 giving 28 and m=3,n=2 giving 3. There are no obstacles, no diagonal moves, and no requirement to return the actual move sequences.

## Required concepts and recognition

Every valid path makes exactly m-1 down moves and n-1 right moves. The only freedom is where those moves appear in a sequence of length m+n-2. Choosing the positions of the down moves uniquely determines the entire path. Conversely, any such selection produces one legal monotone path inside the rectangular grid.

That is a bijection to an unordered selection of positions. The count is C(m+n-2,m-1), equivalently C(m+n-2,n-1). Treating the down moves as distinct individuals and multiplying by their order would overcount identical paths. The source concept is [combination counting](../patterns/combination-counting.md), not permutation enumeration.

## Hints in increasing detail

1. How many moves of each type does every successful path make?
2. If the down-move positions are fixed, is anything left undecided?
3. Count subsets of m-1 positions among m+n-2 positions.
4. Use an exact binomial recurrence instead of computing primitive factorials. A one-row additive-grid method provides an independent alternative.

## Approach 1, accumulate ways through the grid

Every interior cell can be reached from its upper neighbor or its left neighbor, and these last-step choices are disjoint. The first row and first column each have one route. Store one row of counts, keeping the shorter dimension as its width.

```java
  public static int uniquePathsByGrid(int m, int n) {
    requireGrid(m, n);
    int width = Math.min(m, n), height = Math.max(m, n);
    BigInteger[] ways = new BigInteger[width];
    Arrays.fill(ways, BigInteger.ONE);
    for (int r = 1; r < height; r++) {
      for (int c = 1; c < width; c++) ways[c] = ways[c].add(ways[c - 1]);
    }
    return ways[width - 1].intValueExact();
  }
```

Before updating column c, ways[c] is the count from above and ways[c-1] is the newly updated count from the left. The scan must therefore run left to right. This is the opposite update direction from the compressed Pascal subset-count baseline, where both operands must still belong to the previous row. The recurrence, not a memorised direction rule, decides the update order.

## Approach 2, count move positions directly

```java
  public static int uniquePathsByCombinations(int m, int n) {
    requireGrid(m, n);
    return CombinatoricsCounts.combinations(m + n - 2, m - 1).intValueExact();
  }
```

Both methods use the actual bounded-grid helper:

```java
  private static void requireGrid(int m, int n) {
    if (m < 1 || m > 100 || n < 1 || n > 100) {
      throw new IllegalArgumentException("grid dimensions must be from 1 through 100");
    }
  }
```

[Complete compiled practice class](../03-basic-mathematics/src/main/java/atlas/math/CombinatoricsPractice.java) and [exact binomial implementation](../03-basic-mathematics/src/main/java/atlas/math/CombinatoricsCounts.java). Keep their imports, class context and validation helpers. Run `mvn -pl 03-basic-mathematics -am test`. The counting method's largest n argument is 198 under the dimension bounds, within the exact helper's declared budget.

BigInteger prevents silent arithmetic wrap in the exact count. intValueExact is the separate final result-width check. The same dimensions with a path count outside signed-int range throw ArithmeticException; they are not silently rounded, wrapped or claimed to satisfy the official answer-size promise.

## Correctness

For the grid method, the initialized first row has one route per cell: move right repeatedly. The first column retains one route: move down repeatedly. At an interior cell, every path ends with exactly one of the two allowed last moves. Adding the counts of those disjoint predecessor families gives all paths to that cell. The loop order preserves the needed upper and left counts, so induction across rows and columns proves the final value.

For the combination method, encode a path as the positions of its down moves. Two different legal paths differ at a move position, so they encode different subsets. Every subset of the required size decodes to exactly one down/right sequence. Its prefixes never use more than the total required number of either move, so they remain within the rectangle. The encoding is one-to-one and onto. The binomial helper's invariant proves its evaluation exact.

## Detailed dry run

For m=3,n=2, each path contains two down moves and one right move. The right move can be in position one, two or three. The resulting sequences are RDD, DRD and DDR. Thus C(3,1)=C(3,2)=3.

The additive method uses width two and height three. Its first row is `[1,1]`. After the second grid row it is `[1,2]`, and after the third it is `[1,3]`. The final entry is three. For the other official example, choosing two down positions among eight move positions gives C(8,2)=28.

## Worked diagram

![Diagram: unique paths](diagrams/unique-paths.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["3 rows, 2 columns<br/>Need 2 Down moves and 1 Right"] --> B["Choose the Right-move position<br/>among 3 positions"]
 B --> C["Right in position 1<br/>RDD"]
 C --> D["Right in position 2<br/>DRD"]
 D --> E["Right in position 3<br/>DDR"]
 E --> F["3 distinct paths<br/>C(3,1) = C(3,2) = 3"]
```

</details>

[Editable source](diagrams/unique-paths.mmd).

## Complexity and output accounting

Let r=min(m-1,n-1). The combination method performs O(r) exact multiply/divide steps and retains a constant number of integer values. The grid method performs O(m*n) additions and retains O(min(m,n)) exact values. Both return one int rather than all paths.

Under a bounded fixed-width arithmetic model, these are the usual time and numeric-workspace bounds. BigInteger values outside the official bounded-answer domain can grow, so operation counts are not unrestricted bit-time bounds, and a constant number of exact integers is not constant-bit space. Library arithmetic also has its own workspace. The grid baseline is useful for its local recurrence and as an independent check; the direct count avoids visiting every cell for this unrestricted rectangle.

A one-cell grid has one empty move sequence and requires no combination loop. A single row or column also has exactly one path. If the caller asks to enumerate every path, output size and path copying become additional costs that neither scalar method pays here.

## Limits and common mistakes

Use m+n-2 move positions, not m+n cells. Use m-1 down moves and n-1 right moves. Starting and finishing at the same single cell has one valid empty path, not zero. Do not compute large primitive factorials and expect later division to undo overflow.

The binomial argument fails if obstacles remove some move sequences, if diagonal or backward moves are allowed, or if paths have additional constraints. A different recurrence or state may then be required. Changing an obstacle grid into the unobstructed formula merely because both problems mention a grid is a pattern-recognition error.

Zero, negative or above-one-hundred dimensions are rejected before allocation. A 100-by-100 grid satisfies the dimension bounds but its exact result does not fit int, so both helpers reject it at exact narrowing. This is a deliberate extension/failure policy outside the official answer promise, not a contradiction of that promise.

## Verification

Tests cover both official examples, all single-axis dimensions, invalid bounds, transposed shapes, and all 10,000 grid shapes with dimensions from one through one hundred. An independent two-dimensional BigInteger addition table supplies the oracle. Representable counts must match both implementations; unrepresentable int results must throw. This checks the full bounded shape range without assuming every shape satisfies the official test-answer promise.

## Judge signature and source boundary

The actual Java judge signature is `public int uniquePaths(int m, int n)` inside Solution. The course methods are named uniquePathsByCombinations and uniquePathsByGrid. A judge adaptation must preserve the selected method's validation, imports and helpers. The combination version also needs the exact binomial helper; the grid version needs BigInteger and Arrays. These are compiled course methods with a documented signature mapping, not an assertion that packaged files are unchanged judge submissions.

## Related material

[Basic combinatorics](../03-basic-mathematics/notes/14-basic-combinatorics.md) | [Combination counting](../patterns/combination-counting.md) | [Pascal's Triangle](pascals-triangle.md) | [Ordered versus unordered counts](../comparisons/permutations-vs-combinations.md)

[Basic mathematics](../03-basic-mathematics/README.md) | [Repository root](../README.md)
