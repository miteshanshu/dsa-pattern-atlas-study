[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 417. Pacific Atlantic Water Flow

Medium. Water flows from a cell to a neighbour of no greater height. The Pacific touches the top and left edges, the Atlantic touches the bottom and right edges, and the answer is the cells whose water reaches both.

## The solution

Instead of asking every cell where its water goes, the search starts at each coast and walks inward, stepping only to a cell that is at least as high as the cell it came from. That is the same rule read backwards, and it visits each cell once per ocean instead of once per path.

Two marks are kept, one for each ocean. A cell is marked when it is first reached from that coast and never cleared, because the question is which cells a coast can reach and not how many ways there are to reach them.

## What it costs

Each cell is entered at most twice, once per ocean, and each entry reads four neighbours, so the work is linear in the number of cells and the memory is two marks plus the recursion, whose depth is at most the number of cells.

## How it relates to the row

This is the row's mark without the undo. The lesson clears the mark because a cell must serve several attempts; here a cell belongs to one answer, so the mark stays set. The direction is also reversed: the lesson asks where a path can go, and this asks where the water can come from.

![Diagram: Pacific Atlantic flow](../diagrams/word-search-solution-417.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start on both coasts"] --> B["Step to a cell at least as high"]
 B --> C["Mark it once"]
 C --> D["Both marks meet"]
 D --> E["Report the cell"]
```

</details>

## The accepted source

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int rows = heights.length;
        int columns = heights[0].length;
        boolean[][] pacific = new boolean[rows][columns];
        boolean[][] atlantic = new boolean[rows][columns];
        for (int row = 0; row < rows; row++) {
            flow(heights, row, 0, pacific);
            flow(heights, row, columns - 1, atlantic);
        }
        for (int column = 0; column < columns; column++) {
            flow(heights, 0, column, pacific);
            flow(heights, rows - 1, column, atlantic);
        }
        List<List<Integer>> out = new ArrayList<>();
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (pacific[row][column] && atlantic[row][column]) {
                    out.add(List.of(row, column));
                }
            }
        }
        return out;
    }

    private void flow(int[][] heights, int row, int column, boolean[][] seen) {
        if (seen[row][column]) {
            return;
        }
        seen[row][column] = true;
        for (int[] move : STEPS) {
            int nextRow = row + move[0];
            int nextColumn = column + move[1];
            if (nextRow < 0 || nextRow >= heights.length || nextColumn < 0 || nextColumn >= heights[0].length) {
                continue;
            }
            if (heights[nextRow][nextColumn] >= heights[row][column]) {
                flow(heights, nextRow, nextColumn, seen);
            }
        }
    }
}
```
