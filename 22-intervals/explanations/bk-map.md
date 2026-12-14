# The ordered map that decides one request

## The rule

Keep the accepted bookings in a map keyed by start. A request only has to look at the entry at or before its start and the entry at or after it.

```java
    /** Whether a booking can be accepted alongside the ones already taken, whose ranges are sorted and disjoint. */
    public static boolean canBook(int[][] booked, int[] request) {
        TreeMap<Integer, Integer> byStart = new TreeMap<>();
        for (int[] interval : booked) {
            byStart.put(interval[0], interval[1]);
        }
        Map.Entry<Integer, Integer> before = byStart.floorEntry(request[0]);
        if (before != null && before.getValue() > request[0]) {
            return false;
        }
        Map.Entry<Integer, Integer> after = byStart.ceilingEntry(request[0]);
        return after == null || request[1] <= after.getKey();
    }
```

## Why the two neighbours are enough

The accepted bookings never overlap, so they are ordered and disjoint. A request can only collide with the booking that starts nearest before it or the one that starts nearest after it: anything further away ends earlier or starts later, and so cannot reach it. That is why two lookups decide the question.

## Why the floor test uses the end and the ceiling test uses the start

The floor entry starts at or before the request, so the only way it can collide is by ending after the request starts. The ceiling entry starts at or after the request, so the only way it can collide is by starting before the request ends. Each neighbour is tested on the side that can fail.

## Why the boundary is not strict

A booking that ends exactly where the request starts leaves no overlap, because ranges are half-open. Reading the comparison as strict would refuse the 20 to 30 request that fits exactly between 10 to 20 and 30 to 40.

## What it costs

Two lookups in a sorted map, so the logarithm of the accepted bookings, with no scan over the calendar.

## Where to read next

- [The tree that counts](../explanations/bk-tree.md)
- [The three readings side by side](../comparisons/bk-forms.md)
- [The ledger](../worked-examples/bk-ledger.md)

![Diagram: the ordered map](../diagrams/bk-map.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Floor entry ends at or before the start] --> B[It must end by the start]
    B[It must end by the start] --> C[Ceiling entry starts after it]
    C[Ceiling entry starts after it] --> D[The request must end by that start]
```

</details>
