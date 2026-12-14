# 3111. Minimum Rectangles to Cover Points

![Diagram: one rectangle per uncovered point](../diagrams/isb-solution-3111.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Each point sets an interval of width w] --> B[Sort the points by x]
    B[Sort the points by x] --> C[Take the first point not yet covered]
    C[Take the first point not yet covered] --> D[Start a rectangle at its x]
    D[Start a rectangle at its x] --> E[Skip every point within w]
    E[Skip every point within w] --> F[One rectangle per skip]
```

</details>

## The statement

A list of points, each a pair of an x and a y, and a width w. Every rectangle has its lower end at (x1, 0) and its upper end at (x2, y2) with x1 not past x2, y2 at least zero, and x2 minus x1 at most w, and a point counts as covered when it lies inside or on the boundary. Return the fewest rectangles that cover every point.

## Hints

1. The height never decides anything, because a rectangle can always be tall enough, so only the x coordinate of a point matters.
2. Each rectangle is then an interval of length w on the x axis, and the question is the fewest intervals of that length that contain every point.
3. Sort the x coordinates, start a rectangle at the leftmost point not yet covered, and skip every point within w of it.

## The solution

```java
    /**
     * The fewest rectangles of width at most w that cover every point. The height never decides anything,
     * because a rectangle can always be tall enough, so only the x coordinate is read.
     */
    public static int minRectanglesToCoverPoints(int[][] points, int w) {
        int[] xs = new int[points.length];
        for (int i = 0; i < points.length; i++) {
            xs[i] = points[i][0];
        }
        Arrays.sort(xs);
        int rectangles = 0;
        int i = 0;
        while (i < xs.length) {
            rectangles++;
            int reach = xs[i] + w;
            while (i < xs.length && xs[i] <= reach) {
                i++;
            }
        }
        return rectangles;
    }
```

## What it costs

One sort of the coordinates and one pass over them, so the cost is the sort's and the extra space is a copy of the coordinates. The points themselves are never reordered.

## Why the rectangle starts at the first uncovered point

Some rectangle of any cover holds the leftmost point not yet covered, and moving that rectangle's left edge to the point's x keeps every point it held, because a point it held is at or right of the old edge and within w of it, and so is within w of the new edge too. So a best cover starts a rectangle at that x, and the points left over are the same question again. That is the row's rule read in the other direction: the intervals are now the choices and the points are what has to be stabbed.

## Where to read next

- [The practice route](../problem-sets/isb-practice.md)
- [The stabbing rule](../explanations/isb-points.md)
- [The three questions side by side](../comparisons/isb-forms.md)
