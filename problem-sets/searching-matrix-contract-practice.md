# Practise matrix search by stating the promise first

[Lesson](../06-searching-algorithms/notes/13-search-in-2d-matrix.md) | [Separate solutions](../solutions/searching-matrix-74-240-1351.md) | [Repository](../README.md)

![Diagram: Practise matrix search by stating the promise first](diagrams/searching-matrix-contract-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["74 Medium\nStrictly separated row boundaries\nSearch virtual ordered offsets"]
 B["240 Medium\nRows and columns nondecreasing\nSearch one shrinking rectangle"]
 C["1351 Easy\nBoth axes non-increasing\nCount certified negative row suffixes"]
 A ~~~ B
 B ~~~ C
```

</details>

These current official statements and Java signatures were read directly. Work out which cells one comparison can remove before opening the solutions. The tests are local oracle checks, not online acceptance or personal solve history.

## Easy 1351 Count Negative Numbers in a Sorted Matrix

[Official problem](https://leetcode.com/problems/count-negative-numbers-in-a-sorted-matrix/). Both rows and columns are non-increasing, unlike the increasing matrices in the membership patterns. Dimensions are 1..100 and values -100..100. Return the number of negative cells. The follow-up asks for O(m+n). The official examples return 8 for the four-by-four mixed grid and 0 for`[[3,2],[1,0]]`.

Recognition: a boundary separates nonnegative from negative cells in each row, and that boundary moves monotonically between rows. Hint 1: choose a corner where a comparison removes one row or column. Hint 2: from bottom left, a negative cell certifies the entire right suffix of that row. Hint 3: add n-column, move up, and otherwise move right. Prove that already counted suffixes never overlap. Zero must not count as negative.

## Medium 74 Search a 2D Matrix

[Official problem](https://leetcode.com/problems/search-a-2d-matrix/). Rows are nondecreasing and each row starts strictly above the previous row's final value. Dimensions are 1..100; cell values and target lie in[-10000,10000]. Required query time is O(log(m*n)). The official matrix`[[1,3,5,7],[10,11,16,20],[23,30,34,60]]`returns true for 3 and false for 13.

Recognition: the row boundary sentence makes the entire reading order sorted. Hint 1: search virtual offsets rather than allocating a copy. Hint 2: divide by the column count for the row and take remainder for the column. Hint 3: use a half-open interval over `(long)m*n` with cast before multiplication. Do not scan all row values to verify a promise that the statement already supplies.

## Medium 240 Search a 2D Matrix II

[Official problem](https://leetcode.com/problems/search-a-2d-matrix-ii/). Both axes ascend, but row ranges can overlap. Dimensions are 1..300, and cell values/target lie in[-10^9,10^9]. The official five-by-five matrix returns true for 5 and false for 20.

Recognition: top right is maximum in the active row and minimum in the active column. Hint 1: draw the remaining candidate rectangle. Hint 2: greater-than removes a column; less-than removes a row. Hint 3: keep the column between row moves and handle equality before eliminating. The result asks only whether a match exists. Duplicates do not require searching all equal cells.

## Boundaries and deliberate non-examples

Test 1 by 1, one row, one column, all equal values where the statement allows it, targets below/above all entries and absent interior values. For 74 make duplicate rows invalid if their strict boundary fails, while duplicate values inside one row remain valid. For 240 allow overlapping ranges and duplicates. For 1351 include zero, no negatives, all negatives and a boundary reaching the first/last column.

There is no added Hard problem just to complete a visual difficulty ladder. Selection of kth smallest changes the output contract and deserves another proof, not a misleading membership solution. Our generic APIs also test empty/jagged/null inputs and full integer extremes, but those tests are separate from the official domains. Each exact standalone source passed 60010 independent cases, including its two official examples. See [solutions](../solutions/searching-matrix-74-240-1351.md) for the original code and correctness reasoning.
