# 2906. Construct Product Matrix

[Official problem](https://leetcode.com/problems/construct-product-matrix/), verified 23 November 2026, free Medium, frontend 2906 and internal 3031. Given a rectangular n-by-m matrix, return each all-other-cell product modulo 12345. There are 2..100000 cells, each positive and at most 10^9; each dimension is 1..100000. Required concepts are [exclusive prefix/suffix products](../patterns/exclusive-product-sweeps.md), row-major indexing and [modular multiplication](../patterns/modular-multiplication.md).

## Increasing hints

1. Regard cells as one sequence in row-major order, without actually copying input.
2. Which cells are strictly before or after a given cell in that order?
3. Store exclusive prefix residues in the output matrix.
4. Traverse rows and columns backward with one exclusive suffix residue. Reduce after each multiplication. Do not divide a total residue by the excluded factor.

![Diagram: construct product matrix](diagrams/construct-product-matrix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One column:<br/>12345, 2, 1"] --> B["Exclusive prefixes mod 12345:<br/>1, 0, 0"]
 B --> C["Exclusive suffixes mod 12345:<br/>2, 1, 1"]
 C --> D["Combine matching cells:<br/>2, 0, 0"]
 D --> E["The first cell excludes 12345.<br/>Other cells retain that factor."]
 E --> F["No inverse needed.<br/>12345 is composite."]
```

</details>

[Editable source](diagrams/construct-product-matrix.mmd).

## Original solution and correctness

Forward nested loops visit each cell once. Before writing a cell, prefix is the product of all earlier cells modulo 12345. After storing it, include that cell for the next visit. Reverse loops maintain the product of all later cells. Multiplying the stored prefix by that suffix excludes exactly the current cell. Reducing each multiplication is valid because congruence is preserved under multiplication. Rectangular row boundaries change traversal coordinates, not the exclusive-set proof.

The modulus is composite: `12345 = 3*5*823`. A factor such as 3 has no inverse modulo 12345. Total-residue division can lose the needed information. For cells [3,5,823,7], the total residue is zero, but excluding 3 gives 28805 mod 12345 = 4115, not zero. Prefix/suffix summaries need no inverse.

## Both official examples

For [[1,2],[3,4]], the logical sequence [1,2,3,4] produces [24,12,8,6]. Mapping positions back gives [[24,12],[8,6]]. For [[12345],[2],[1]], exclusive prefix residues are [1,0,0] and suffix residues [2,1,1]. Their products are [2,0,0], retaining the column shape [[2],[0],[0]]. The official explanation has incorrect column labels in two sentences; these are column-zero cells at rows one and two. The input/output and dimensions are clear, and no incorrect coordinates are copied into the solution.

## Retained ordinary-instance adapter

The complete helper is embedded in the [main note](../04-arrays/notes/18-product-except-self.md). This exact official signature compiles with its retained dependency. Remove the package and include or inline the helper for a single-file judge submission. No online acceptance is claimed.

```java
package atlas.arrays.adapters.productmatrix;

import atlas.arrays.ExcludingProducts;

/** Ordinary-instance official entry. Requires the retained atlas.arrays helper. */
public class Solution {
  public int[][] constructProductMatrix(int[][] grid) {
    return ExcludingProducts.matrixModulo12345(grid);
  }
}
```

## Numeric safety, validation and cost

Every stored residue is 0..12344. Multiplication uses long before reduction; multiplying two reduced residues is at most 12344^2 = 152374336. Input values are reduced before multiplying, so even full-positive-int library entries remain safe. There is no giant exact total or modular division. Output has the same shape and fresh rows, and input is unchanged.

The helper checks null rows, rectangular shape and positive entries before computation. Empty matrices, zero-width rectangular matrices and single-cell matrices are labeled library extensions; a singleton returns 1. For R rows and C columns, it scans validation and two sweeps in `O(R+R*C)` time, with O(1) auxiliary words beyond `O(R+R*C)` output storage and row objects. Official positive-width inputs simplify to `O(R*C)`. An empty outer matrix is constant work. Zero-width matrices still require visiting rows. Do not silently claim `O(R*C)` for all extended shapes.

Read [tests](../04-arrays/src/test/java/atlas/arrays/ExcludingProductsTest.java) for 700 seeded matrices checked against independent exact BigInteger products before modulo, composite factors, maximum cell counts in both orientations, invalid late entries and output/input ownership. Explain why nested reverse order visits the same sequence backward and why one-row and one-column inputs use the same proof.

[Main note](../04-arrays/notes/18-product-except-self.md) | [Array comparison](product-except-self.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
