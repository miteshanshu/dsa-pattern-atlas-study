[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 661. Image Smoother

Easy. Every pixel is replaced by the floor of the average of the pixels in its three by three neighbourhood, counting only the neighbours that lie inside the image.

## The solution

The walk visits every cell and reads the nine positions of its neighbourhood, skipping the ones outside the image. The sum is divided by the number of positions it actually read, which is what keeps the border cells correct: a corner reads four positions and an edge reads six.

No mark is needed. Every cell is answered from the original image and nothing is refused, so the walk reads and never enters a path.

## What it costs

Nine reads per cell, so the work is linear in the number of cells and the memory is one new grid of the same size. The recursion is not used at all.

## How it relates to the row

This is the row's grid walk with the mark taken out. The lesson marks a cell because a word may not reuse it; here the question is what surrounds a cell, so the answer depends on the neighbourhood and not on a path. The honest reading is that the row's undo has no work to do here.

![Diagram: Image smoother](../diagrams/word-search-solution-661.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read one cell"] --> B["Add its neighbours"]
 B --> C["Divide by the count"]
 C --> D["Move to the next cell"]
```

</details>

## The accepted source

```java
class Solution {
    public int[][] imageSmoother(int[][] img) {
        int rows = img.length;
        int columns = img[0].length;
        int[][] out = new int[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                int sum = 0;
                int count = 0;
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        int r = row + dr;
                        int c = column + dc;
                        if (r < 0 || r >= rows || c < 0 || c >= columns) {
                            continue;
                        }
                        sum += img[r][c];
                        count++;
                    }
                }
                out[row][column] = sum / count;
            }
        }
        return out;
    }
}
```
