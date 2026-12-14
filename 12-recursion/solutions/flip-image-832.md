# Solution: Flipping an Image (832)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 832](../diagrams/reverse-array-solution-832.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take one row and two indices"] --> B
 B["Stop when left passes right"] --> C
 C["Hold the left value"] --> D
 D["Write each end as the inverse of the other"] --> E
 E["Call on the cells between"]
```

</details>

## Problem and contract

[Problem 832](https://leetcode.com/problems/flipping-an-image/) gives an `n x n` binary matrix `image`. Flip it horizontally, so each row is reversed, then invert it, so each 0 becomes 1 and each 1 becomes 0, and return the result. Official examples: `[[1,1,0],[1,0,1],[0,0,0]]` gives `[[1,0,0],[0,1,0],[1,1,1]]`, and `[[1,1,0,0],[1,0,0,1],[0,1,1,1],[1,0,1,0]]` gives `[[1,1,0,0],[0,1,1,0],[0,0,0,1],[1,0,1,0]]`. Official constraints: `n == image.length == image[i].length`, `1 <= n <= 20`, and every value is `0` or `1`.

## Approach

Each row is handled alone. A call has the two indices of the row, `left` and `right`. It holds the left value, writes the inverse of the right value into the left cell, and writes the inverse of the held value into the right cell. That is the swap and the inversion in one step. It then calls on `left + 1` and `right - 1`, and stops when `left > right`. When the two indices meet on the middle cell of an odd row, both writes go to the same cell and leave its inverse, which is correct. The method changes the matrix in place and returns it. A row of 20 cells makes 11 calls.

## Native code

```java
/** Standalone solution: each row is reversed and inverted by one recursion on its two ends, which swaps the two end cells while inverting both, then calls on the cells between them. */
public final class FlippingImage {
    public int[][] flipAndInvertImage(int[][] image) {
        for (int[] row : image) flip(row, 0, row.length - 1);
        return image;
    }

    private void flip(int[] row, int left, int right) {
        if (left > right) return;
        int first = row[left];
        row[left] = row[right] ^ 1;
        row[right] = first ^ 1;
        flip(row, left + 1, right - 1);
    }
}
```

## Complexity

Time O(n^2) for the `n * n` cells and space O(n) for the calls, at most 11 waiting.

## What was tested

The official examples above, a single cell, and 1000 random matrices of every size from 1 to 20 against a cell-by-cell copy, in the module tests, plus 30000 random cases from a separate harness (seed 1043).

## Mistakes to avoid

- Stopping at `left == right`. An even row would pass over it.
- Writing the left cell from the right cell without the inversion, or the reverse. Both ends need the inverse.
- Overwriting the left cell before holding its value. The right cell would get the wrong value.
- Inverting the middle cell twice. With one cell left, the two writes agree, so it is inverted once.
