[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 733. Flood Fill

Easy. The image is a grid of pixel values, and one pixel is given with a new colour. The answer is the image with the whole region of equal valued pixels that touches the start pixel repainted, where a region is connected up, down, left and right.

## The solution

The start pixel's colour is remembered, and then the pixel is repainted. The walk then tries the four neighbours and repaints each one whose colour still equals the remembered colour, which is exactly the pixels of the region that have not been reached yet.

The repaint is the mark. A pixel that has been painted no longer equals the remembered colour, so the walk refuses it on the way back, and the search ends when no neighbour of the region is left. That is why the judge form needs no visited matrix at all.

## What it costs

Every pixel of the region is entered once and looks at four neighbours, so the work is linear in the size of the image and the memory is the recursion, whose depth is at most the number of pixels in the region. The lesson class keeps an explicit visited matrix as well, which is one boolean per pixel.

## How it relates to the row

This is the row's mark without the undo. Nothing is cleared, because a pixel belongs to one region and the question is which pixels the region holds, not which paths run through it. The lesson class keeps both the matrix and the repaint, which is the honest way to see that the two marks answer the same question here.

![Diagram: Flood fill](../diagrams/rat-in-a-maze-solution-733.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start at one pixel"] --> B["Remember its colour"]
 B --> C["Repaint the pixel"]
 C --> D["Walk to equal neighbours"]
 D --> E["Stop at another colour"]
 E --> F["The region is painted once"]
```

</details>

## The accepted source

```java
class Solution {
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        walk(image, sr, sc, image[sr][sc], color);
        return image;
    }

    private void walk(int[][] image, int row, int column, int start, int color) {
        if (row < 0 || row >= image.length || column < 0 || column >= image[0].length) {
            return;
        }
        if (image[row][column] != start) {
            return;
        }
        image[row][column] = color;
        for (int[] step : STEPS) {
            walk(image, row + step[0], column + step[1], start, color);
        }
    }
}
```
