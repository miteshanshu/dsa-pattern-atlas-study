# Sorted overlap detection

## Central idea and why it works

Sort the intervals on the left end and one comparison per neighbour answers whether any two of them share a point: an interval shares a point with the one before it exactly when it starts no later than that one ends. Nothing further has to be compared, because the list is sorted: if an interval does not reach back to its neighbour, it cannot reach back past it either.

That is the whole test, and it is what a booking system runs before it accepts a request: sort the meetings that are already booked, and a new one conflicts when it overlaps any of them.

## Complexity and when to choose it

The sort dominates, so the time is that of sorting the list and the check after it is one pass. The extra space is the sorted copy, unless the list may be reordered in place.

Choose this reading when the question is whether anything overlaps at all, or how many pairs do, rather than how deep the sharing goes. Counting the depth is a sweep over the endpoints, because the depth changes only where an interval opens or closes and the adjacent check says nothing about how many are open at once.

## Template implementation

```java
    /** Whether any two closed intervals in the list share a point. */
    public static boolean anyOverlap(int[][] intervals) {
        int[][] sorted = sortedByStart(intervals);
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] <= sorted[i - 1][1]) {
                return true;
            }
        }
        return false;
    }
```

## Pitfalls

- The boundary decides the answer. Closed intervals that meet at one point share it, so the test is "starts no later than the neighbour ends"; half-open intervals do not share that point, so the same test becomes a strict comparison.
- The sort key matters. Sorting on the right end does not put the intervals that could overlap next to each other, so the adjacent check means nothing in that order.
- Checking only neighbours is enough only because the list is sorted. On an unsorted list the same loop misses pairs that are not adjacent.

## Where to read next

- [Meeting Rooms I](../22-intervals/notes/06-meeting-rooms-i.md), the row that teaches this test
- [Endpoint sweep counting](endpoint-sweep-counting.md) for the depth, which is a different reading
- [Interval sorting](interval-sorting.md) for the choice of key
- [Patterns](../README.md)

![Diagram: sorted overlap detection](diagrams/sorted-overlap-detection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort on the left end] --> B[Compare each interval with the one before]
  B[Compare each interval with the one before] --> C[Starts no later than it ends]
  C[Starts no later than it ends] --> D[Two intervals share a point]
```

</details>
