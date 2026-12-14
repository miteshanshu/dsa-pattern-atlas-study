[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 2326. Spiral Matrix IV

Medium. A chain of integers and a matrix shape arrive together. The values are written into the matrix in clockwise spiral order from the top left, and whatever cells are left over hold minus one. The matrix has at most a hundred thousand cells and the chain has at most one node per cell.

## The examples

- Three rows and five columns from thirteen values: the first row is three, zero, two, six, eight; the second is five, zero, minus one, minus one, one; the third is five, two, four, nine, seven.
- One row and four columns from three values: zero, one, two, minus one.

## The solution

Keep four boundaries, top, bottom, left and right. Write the top row from left to right, then the right column downwards, then the bottom row backwards, then the left column upwards, and move each boundary in as its side is finished. Every inner loop checks the cursor as well as the boundary, because the chain can run out in the middle of a side.

![Diagram: Spiral matrix](../diagrams/mg-solution-2326.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start at the top left"]
 A --> B["Fill left to right"]
 B --> C["Then down, left and up"]
 C --> D["Shrink the boundaries"]
 D --> E["Pad the rest with minus one"]
```

</details>

```java
class Solution {
    public int[][] spiralMatrix(int m, int n, ListNode head) {
        int[][] matrix = new int[m][n];
        for (int[] row : matrix) {
            java.util.Arrays.fill(row, -1);
        }
        ListNode node = head;
        int top = 0;
        int bottom = m - 1;
        int left = 0;
        int right = n - 1;
        while (top <= bottom && left <= right && node != null) {
            for (int column = left; column <= right && node != null; column++) {
                matrix[top][column] = node.val;
                node = node.next;
            }
            top++;
            for (int row = top; row <= bottom && node != null; row++) {
                matrix[row][right] = node.val;
                node = node.next;
            }
            right--;
            for (int column = right; column >= left && node != null; column--) {
                matrix[bottom][column] = node.val;
                node = node.next;
            }
            bottom--;
            for (int row = bottom; row >= top && node != null; row--) {
                matrix[row][left] = node.val;
                node = node.next;
            }
            left++;
        }
        return matrix;
    }
}
```

## What it costs

Every cell is written at most once and the chain is read once, so time is linear in the number of cells. The matrix is the answer, so space is linear in the same number, and nothing else is allocated.

## How it relates to the row

The cursor is the same cursor the merge uses: it moves forward exactly once per value and never goes back. What changes is where the values go. In a merge the destination is the previous node; here it is a cell chosen by shrinking boundaries, which makes the boundary arithmetic the hard part and the walking the easy part.

## Three hints

<details>
<summary>Hint one</summary>

The order is a spiral, and a spiral is four straight runs with the rectangle shrinking after each one.

</details>

<details>
<summary>Hint two</summary>

The chain can run out before a side is finished, so every inner loop has to stop on the cursor as well as on the boundary.

</details>

<details>
<summary>Hint three</summary>

Fill the matrix with minus one first and the padding costs nothing.

</details>
