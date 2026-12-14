# Histogram + Monotonic Stack

[Stack](../15-stack/README.md) | [Main lesson](../15-stack/notes/12-maximal-rectangle-in-matrix.md) | [Root](../README.md)

## Central idea and why it works

A matrix of zeros and ones becomes a histogram the moment each column keeps the run of ones directly above it. A one adds a layer to its bar and a zero drops that bar to nothing, so after every row the bars hold the whole column history and one pass over them answers the best rectangle that ends on that row.

The pass is the increasing stack: bars increase from the bottom to the top, a bar at least as tall as the arriving one is closed, and the gap to the bar below gives the width of the run it closes. The closing zero after the last column ends whatever is left.

What the row adds to the stack is not a new comparison but a new source of heights. Every cell is read once to keep the bars, and every bar is pushed and popped once per row, so the whole matrix costs one pass per row.

![Diagram: Each row makes bars](diagrams/histogram-monotonic-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each row makes bars"]
 A --> B["Ones add one"]
 B --> C["Zeros reset to zero"]
 C --> D["The stack closes a bar"]
 D --> E["The widest run wins"]
```

</details>

## Complexity and when to choose it

One read per cell to keep the heights, then one read, one push and one pop per bar, so the time is the number of cells and the space is one height per column plus the open bars.

Choose it when a rectangle, a square of ones or an area has to be found inside a grid and the grid arrives row by row. Choose a single dynamic pass over the cells instead when the shape is a filled square, and a pair of prefix passes when the question is about borders or sums rather than ones.

## Template implementation

The row's engine: one histogram pass, which every row of the matrix feeds.

```java
    public static MaxRectResult histogram(int[] heights) {
        int n = heights.length;
        Deque<Integer> open = new ArrayDeque<>();
        long largest = 0;
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = 0; i <= n; i++) {
            int height = i == n ? 0 : heights[i];
            reads++;
            while (!open.isEmpty() && heights[open.peek()] >= height) {
                int bar = open.pop();
                pops++;
                int left = open.isEmpty() ? 0 : open.peek() + 1;
                largest = Math.max(largest, (long) heights[bar] * (i - left));
            }
            if (i < n) {
                open.push(i);
                pushes++;
            }
        }
        return new MaxRectResult(largest, reads, pushes, pops, 1);
    }
```

## Where it goes wrong

- Forgetting to reset a column to zero on a zero cell, which lets a rectangle cross a hole.
- Running the pass on the raw row instead of the accumulated heights, which loses every rectangle taller than one row.
- Popping with greater than instead of at least as tall, which measures a flat run one bar at a time.
- Dropping the closing zero, which leaves the last run of every row unmeasured.
- Counting the pushes once for the matrix instead of once per row, which reports the wrong work for every row after the first.

