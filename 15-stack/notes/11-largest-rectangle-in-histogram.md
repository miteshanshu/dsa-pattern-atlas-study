[Stack](../README.md) | [Repository root](../../README.md)

# Largest Rectangle in Histogram

## The row and what it asks

This row is the sixth row's technique used for an area rather than for a position: every bar is a rectangle of its own height, and the question is the largest area any run of bars can make, which is the height of the shortest bar in the run times the number of bars in it.

The source maps the row to Monotonic Increasing Stack, and that guide already exists from the sixth row, so this row reuses it and creates no guide and no diagram for it.

## Why the stack holds the bars open

A bar is pushed only after every open bar at least as tall has been popped, so the open bars increase from the bottom to the top. The top is therefore the tallest open bar, which is the one a shorter bar closes first.

A bar is closed when a shorter bar arrives, and its width is the gap from the bar below it on the stack to the arriving index. That width is the whole run in which this bar is the shortest, so the area is known at the moment it closes and never has to be recomputed.

## The zero bar at the end

Every bar left open at the end is a bar no shorter bar ever followed, so a zero height is read after the last bar to close them all. Without that read the tallest run at the end of the histogram would never be measured.

## What the row counts

- The reads, one per bar plus the final zero.
- The pushes, one per bar.
- The pops, one per bar, because every bar closes exactly once.
- The open bars left at the end, which is none, because the zero closes whatever is left.

## The lesson heights

Seven bars: two, four, four, three, five, one, six.

- The two closes when the one arrives, with a width of five, so its area is ten.
- The first four closes at the second four, with a width of one, and the second four closes at the three, with a width of two, so its area is eight.
- The three closes at the one, with a width of four, and its area of twelve is the answer.
- The five closes at the one with a width of one, and the one closes at the end with a width of seven, so its area is seven.
- The six at the end closes at the zero, with a width of one.

The largest area is twelve, with seven pushes, seven pops and nothing left open, against twenty five neighbour reads for the expanding route.

## The three shapes worth knowing

- A rising run closes every bar at the zero, so the stack grows to the length and each area is measured at the end.
- A falling run closes every bar at the next one, so each area is measured immediately and the stack never holds more than one bar.
- Equal bars close each other, so a run of equal heights is measured once per bar with a growing width, and the widest of those measurements is the run.

## What the answer has to keep true

- Both routes give twelve on the lesson heights, with the counts above.
- Random heights agree with a scan that shares no code with either route.
- Every bar is pushed once and popped once, and the read count is the length plus the final zero.
- A bar of height zero never contributes an area, and a single bar is its own rectangle.

## Where this goes next

The next row stacks a whole matrix row by row onto the same pass, and the two after it turn the area into water and into a sum of smallest values. The practice problems here bound a cell by its neighbours: the largest square that ends at a cell, and the four arms of a plus sign.

![Diagram: Every bar is a candidate](../diagrams/11-largest-rectangle-in-histogram.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Every bar is a candidate"]
 A --> B["A shorter bar closes"]
 B --> C["The width is the gap"]
 C --> D["The tallest area wins"]
```

</details>

