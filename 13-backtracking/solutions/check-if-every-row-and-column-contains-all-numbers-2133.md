# 2133 Check if Every Row and Column Contains All Numbers

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

The input is an n by n matrix of numbers from one to n. The answer is true when every row and every column holds each number from one to n once.

![Diagram: One flag array per line](../diagrams/sudoku-solution-2133.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["An n by n matrix"] --> B["Flags for each row"]
 B --> C["Flags for each column"]
 C --> D["A repeated number fails"]
 D --> E["Every line holds one to n"]
```

</details>

## Approach

The check is the row's constraint with no search behind it. For each row a flag array of n plus one slots records the numbers it holds, and a number that is out of range or already flagged fails the row. The columns are checked the same way in a second pass.

The row's lesson keeps three flag arrays and the search fills the grid; here nothing is placed, and the flags answer whether the lines already hold everything. That is the smallest form of the same idea: state that can be looked up instead of a scan that has to be repeated.

```java
class Solution {
    public boolean checkValid(int[][] matrix) {
        int n = matrix.length;
        for (int row = 0; row < n; row++) {
            boolean[] seen = new boolean[n + 1];
            for (int column = 0; column < n; column++) {
                int value = matrix[row][column];
                if (value < 1 || value > n || seen[value]) {
                    return false;
                }
                seen[value] = true;
            }
        }
        for (int column = 0; column < n; column++) {
            boolean[] seen = new boolean[n + 1];
            for (int row = 0; row < n; row++) {
                int value = matrix[row][column];
                if (value < 1 || value > n || seen[value]) {
                    return false;
                }
                seen[value] = true;
            }
        }
        return true;
    }
}
```

## Cost

Two passes over the matrix, so the work is linear in the number of cells and the memory is one array of n plus one flags at a time. At the official limit of one hundred the matrix has ten thousand cells.

## What the tests check

The official cases of a valid three by three matrix and an invalid one, the single cell matrix, a matrix that is not square, a null matrix, and two hundred random matrices of size up to five compared with a set count of every row and every column. The practice page says the check is the row's constraint with no search behind it.
