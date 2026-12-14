# The depth is a different reading

## The rule

The depth at a point is how many intervals cover it, and it changes only where an interval opens or closes. So instead of walking the intervals, the row turns each interval into two boundary events, sorts them and keeps a running count: an opening raises it, a closing lowers it, and the largest count is the answer.

```java
        int[][] events = new int[intervals.length * 2][];
        for (int i = 0; i < intervals.length; i++) {
            events[2 * i] = new int[] {intervals[i][0], 1};
            events[2 * i + 1] = new int[] {intervals[i][1] + 1, -1};
        }
```

The closing event is placed one point past the end because the intervals are closed: an interval that ends at 5 still covers 5, so the count must not drop until 6.

## Why the sweep is not the adjacent test

The adjacent test answers whether anything overlaps; the sweep answers how many overlap at the worst point. A collection can have depth three with only two sharing pairs among neighbours, and a collection can have depth two with every pair sharing a point. They are different questions about the same list, and the row keeps both.

## The slot totals

Reading the count at every slot is the same sweep written as additions: add one at the first slot, subtract one past the last, and run a prefix sum. That is the difference array, and it is how the two practice problems are solved.

## On the lesson runs

The lesson 0 to 30, 5 to 10 and 15 to 20 reaches depth two, and the point-by-point count agrees. Three copies of 1 to 3 reach depth three. Intervals that are apart reach depth one. An empty list has depth zero, which the row prints rather than leaving as a dash.

## What it costs

Two sorts of the boundary events, or one sort of two per interval, and then one step per event. The slot totals cost one pass over the slots.

![Diagram: the sweep](../diagrams/ovl-sweep.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Two boundary events per interval] --> B[Sort the events]
    B --> C[Opening raises the count]
    C --> D[The largest count is the depth]
```

</details>
