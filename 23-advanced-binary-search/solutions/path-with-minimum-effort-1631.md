# 1631. Path With Minimum Effort

## The statement

A grid of heights and a walk from the top-left corner to the bottom-right, moving up, down, left or right. A route costs the largest difference between two consecutive cells on it, and the question asks for the cheapest route. The official examples are the grid one, two, two over three, eight, two over five, three, five, which answers two; the grid one, two, three over three, eight, four over five, three, five, which answers one; and a five by five grid whose open route has equal heights, which answers zero.

## Hints

For a fixed effort, the question becomes whether the far corner can be reached using only steps whose difference is within that effort, and that is a breadth-first search over the cells. A larger effort allows every step a smaller one allowed, so the efforts that connect the corners form a suffix, and the smallest one is a search.

## The solution

Search the efforts from zero to the tallest height in the grid. Test a middle effort by walking the grid from the top-left corner, stepping only where the difference is within the effort, and stop as soon as the bottom-right corner is reached. Move down when the corners are connected and up when they are not, and stop on the smallest effort that connects them.

Zero is the floor because a route of level steps costs nothing, and the tallest height is the ceiling because no step can be larger than the difference between two heights in the grid.

## The code

```java
    public static int minimumEffortPath(int[][] heights) {
        if (heights == null || heights.length == 0 || heights[0].length == 0) {
            return 0;
        }
        int high = 0;
        for (int[] row : heights) {
            for (int value : row) {
                if (value > high) {
                    high = value;
                }
            }
        }
        int low = 0;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (reachable(heights, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
```

## What it costs

One test walks the whole grid in the worst case, so it costs the number of cells, and the search runs a logarithmic number of tests over the range of efforts, so the whole answer costs the cells times the logarithm of the tallest height. The visited marks cost the same as the grid.

## Why the walk replaces the count

There is nothing to count here: the candidate is an effort, and the question it answers is whether two corners are still connected once every step above it is removed. Because removing steps can only disconnect, connectivity is monotone in the effort, and the walk over efforts is exact. The test being a search of its own is what makes this the row's contrast: the halving walk stays, and everything the row's own problem does inside one test is replaced.

![Diagram: the effort search](../diagrams/mb-solution-1631.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The effort to test] --> B[Walk the grid within it]
    B --> C{Reach the far corner?}
    C -->|yes| D[Search lower]
    C -->|no| E[Search higher]
    D --> F[The smallest effort]
    E --> F
```

</details>

## Where to read next

- [The practice route](../problem-sets/mb-practice.md)
- [1482. Minimum Number of Days to Make m Bouquets](minimum-number-of-days-to-make-m-bouquets-1482.md)
- [Minimum days to make bouquets](../notes/11-minimum-days-to-make-bouquets.md)
- [2812. Find the Safest Path in a Grid](find-the-safest-path-in-a-grid-2812.md), the same reachability contrast in the other direction
- [Chapter 23](../README.md)
