[Stack](../README.md) | [Repository root](../../README.md)

# 1727 Largest Submatrix With Rearrangements

## What the problem asks

A binary matrix whose columns may be reordered in any way, and the answer is the largest area of a submatrix of ones after the best reordering. The official statement is at https://leetcode.com/problems/largest-submatrix-with-rearrangements/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The reordering is of whole columns, so a submatrix is a band of rows and any set of columns that are all ones through that band.

</details>

<details>
<summary>Hint two</summary>

Track the height of ones above each column, and for one row the best band ending there is decided by the tallest heights, because the columns can be put in any order.

</details>

<details>
<summary>Hint three</summary>

Sorting the heights from the largest down is enough: the first k of them give a band of height heights[k] and width k plus one, so no stack and no bounds are needed.

</details>

## The solution

The pass keeps a height per column, sorts a copy of the heights for each row, and takes the best product of a height and its width.

```java
    public static int largestSubmatrix(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] heights = new int[cols];
        int best = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                heights[j] = matrix[i][j] == 1 ? heights[j] + 1 : 0;
            }
            int[] sorted = Arrays.copyOf(heights, cols);
            Arrays.sort(sorted);
            for (int k = 0; k < cols; k++) {
                best = Math.max(best, sorted[cols - 1 - k] * (k + 1));
            }
        }
        return best;
    }
```

The difference from the count of all ones submatrices is the freedom to reorder, and that is exactly what replaces the two bounds with one sort.

## Complexity

A sort of the columns per row, so the time is the rows times the columns log the columns, and the space is the number of columns plus the copy that is sorted.

## Where it goes wrong

- Sorting the matrix columns instead of the heights, which reorders the data rather than the heights of one row.
- Taking the product of the largest height and the number of columns, which ignores that the band is only as tall as its shortest chosen column.
- Forgetting that a zero resets the height, which builds a band across a gap.
- Reusing the sorted array as the heights, which loses the running heights for the next row.
- Assuming the answer needs a stack, which is slower and more code for the same result.

![Diagram: Each row adds a height](../diagrams/ps-solution-1727.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each row adds a height"]
 A --> B["Sort the heights downward"]
 B --> C["Width times height"]
 C --> D["The best band wins"]
```

</details>

