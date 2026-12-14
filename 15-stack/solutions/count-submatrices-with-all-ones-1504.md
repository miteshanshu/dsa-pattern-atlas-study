[Stack](../README.md) | [Repository root](../../README.md)

# 1504 Count Submatrices With All Ones

## What the problem asks

A matrix of zeros and ones, and the answer is the number of submatrices whose every cell is one. The official statement is at https://leetcode.com/problems/count-submatrices-with-all-ones/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

A submatrix is fixed by its bottom row and by a run of columns, so the count can be built one row at a time from the height of ones above each column.

</details>

<details>
<summary>Hint two</summary>

For one row, the number of all ones submatrices with that bottom edge is the sum of the smallest height over every subarray of heights, because a subarray of columns is only as tall as its shortest column.

</details>

<details>
<summary>Hint three</summary>

That sum is a sum over the smallest value, so each column needs the nearest strictly smaller column on its left and the nearest smaller or equal column on its right, and one pass each way gives both.

</details>

## The solution

Each row adds a height, two passes bound every column, and each column is charged once for every subarray in which it is the shortest.

```java
    public static int numSubmat(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;
        int[] heights = new int[cols];
        int total = 0;
        Deque<Integer> waiting = new ArrayDeque<>();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                heights[j] = mat[i][j] == 1 ? heights[j] + 1 : 0;
            }
            int[] left = new int[cols];
            int[] right = new int[cols];
            waiting.clear();
            for (int j = 0; j < cols; j++) {
                while (!waiting.isEmpty() && heights[waiting.peek()] >= heights[j]) {
                    waiting.pop();
                }
                left[j] = waiting.isEmpty() ? -1 : waiting.peek();
                waiting.push(j);
            }
            waiting.clear();
            for (int j = cols - 1; j >= 0; j--) {
                while (!waiting.isEmpty() && heights[waiting.peek()] > heights[j]) {
                    waiting.pop();
                }
                right[j] = waiting.isEmpty() ? cols : waiting.peek();
                waiting.push(j);
            }
            for (int j = 0; j < cols; j++) {
                total += heights[j] * (j - left[j]) * (right[j] - j);
            }
        }
        return total;
    }
```

The two comparisons are not interchangeable: the left pass pops greater or equal so the left bound is strictly smaller, and the right pass pops strictly greater so the right bound is smaller or equal. That split is what gives each subarray exactly one shortest column.

## Complexity

Two linear passes per row, so the time is the number of cells and the space is the number of columns plus two arrays of bounds.

## Where it goes wrong

- Counting submatrices per cell instead of per shortest column, which counts the same submatrix many times.
- Using the same comparison on both sides, which counts a submatrix twice when its shortest column repeats.
- Forgetting to reset a height to zero when the cell is zero, which carries a band across a gap.
- Summing the heights instead of the smallest height, which counts bands that are not all ones.
- Taking the answer as an int without checking the size, which overflows on a large matrix.

![Diagram: Each row adds a height](../diagrams/ps-solution-1504.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each row adds a height"]
 A --> B["Two passes bound a column"]
 B --> C["The span multiplies the height"]
 C --> D["Each column charged once"]
```

</details>

