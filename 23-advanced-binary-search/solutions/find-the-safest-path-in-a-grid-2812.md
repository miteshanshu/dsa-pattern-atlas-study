# 2812. Find the Safest Path in a Grid

## The statement

A grid of n rows and n columns holds empty cells and thieves. The safeness of a path is the smallest distance from any cell of the path to any thief, and the question asks for the largest safeness of a path from the top left corner to the bottom right, moving one cell at a time. The official examples answer zero for a grid whose two corners are thieves, and two for the other two grids.

## Hints

The distance from a cell to the nearest thief does not depend on the path, so it can be read once for the whole grid by a walk that starts at every thief at once and spreads outwards. After that, a candidate safeness is a filter: a cell is usable when its distance is at least the candidate, and the question is whether a path of usable cells joins the two corners.

## The solution

Read the distances first, with one multi-source walk. Then search the safeness factor between zero and the smaller of the two corner distances, and test each candidate by a walk from the top left corner that steps only into cells whose distance is at least the candidate.

Keep the largest candidate that still reaches the far corner. The test is a reachability question rather than a count, which is the contrast this page shares with 1631 at row 23.11: there the walk asked whether the far corner could be reached within a candidate effort, and here it asks whether the far corner can be reached while staying a candidate distance from every thief.

```java
    public static int maximumSafenessFactor(List<List<Integer>> grid) {
        int n = grid.size();
        int[][] distance = distances(grid, n);
        int low = 0;
        int high = Math.min(distance[0][0], distance[n - 1][n - 1]);
        while (low < high) {
            int mid = low + (high - low + 1) / 2;
            if (reaches(distance, n, mid)) {
                low = mid;
            } else {
                high = mid - 1;
            }
        }
        return low;
    }
```

## What it costs

The distance pass is linear in the number of cells. Each test is another pass over the cells, and the search runs a logarithmic number of tests over the range of distances, so the whole answer costs the area times the logarithm of the grid's side. Nothing is stored beyond two grids.

## Why the search answers the exact question

If a candidate safeness can be reached, every smaller candidate can be reached along the same path, because a path whose cells are all at least the candidate's distance away is also at least a smaller distance away. So the reachable candidates form a prefix, and the largest of them is the answer. The search keeps the middle when it reaches and moves up when it does not, so it ends on that largest candidate.

![Diagram: find the safest path in a grid](../diagrams/km-solution-2812.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Grid with thieves] --> B[Spread from thieves]
    B --> C[Guess a safeness]
    C --> D[Walk the safe cells]
    D --> E{Corner reached?}
    E -->|yes| F[Search higher]
    E -->|no| G[Search lower]
```

</details>

## Where to read next

- [The practice route](../problem-sets/km-practice.md)
- [1508. Range Sum of Sorted Subarray Sums](range-sum-of-sorted-subarray-sums-1508.md)
- [1631. Path With Minimum Effort](path-with-minimum-effort-1631.md), the same reachability contrast in the other direction
- [Kth smallest in a sorted matrix](../notes/16-kth-smallest-in-sorted-matrix.md)
- [Chapter 23](../README.md)
