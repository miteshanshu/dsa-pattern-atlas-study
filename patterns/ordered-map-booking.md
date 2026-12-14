# Ordered map for a single booking request

[Intervals chapter](../22-intervals/README.md) · [Repository root](../README.md)

![Diagram: the two neighbours that decide a request](diagrams/ordered-map-booking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Accepted bookings never overlap] --> B[Ordered map keyed by start]
    B[Ordered map keyed by start] --> C[Floor entry must end by the start]
    C[Floor entry must end by the start] --> D[Ceiling entry must start after the end]
    D[Ceiling entry must start after the end] --> E[Free means accept]
```

</details>

## Central idea and why it works

Keep the accepted bookings in a map keyed by their start. Because accepted bookings never overlap, they are ordered and disjoint, so a new request can only collide with the booking that starts nearest before it or the one that starts nearest after it. The map answers both neighbours in logarithmic time, and the two tests decide the request.

The floor entry starts at or before the request, so the only way it can collide is by ending after the request starts. The ceiling entry starts at or after the request, so the only way it can collide is by starting before the request ends. Each neighbour is tested on the side that can fail, which is what makes two lookups enough.

## Recognition clues and preconditions

Choose it when the question is whether one range fits into a set of ranges that are already disjoint, and the ranges are half-open. The structure needs a sorted map with floor and ceiling lookups. When the ranges are not disjoint, or the question is how many overlap, this reading does not apply and a sweep or a counting tree does.

## Complexity and when to choose it

Two lookups per request, so the logarithm of the accepted bookings, and one insert when the request is accepted. The structure holds one entry per accepted booking. Choose it over a tree when only the fit question is asked, because no count is needed and nothing has to be rebuilt.

## Template implementation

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

## Pitfalls

- The boundary comparison must not be strict: a booking that ends exactly where the request starts leaves no overlap, because ranges are half-open.
- Testing the floor entry on its start instead of its end accepts a request that runs straight through it.
- Testing the ceiling entry on its end instead of its start refuses a request that ends exactly where that booking begins.
- The map only works while the bookings stay disjoint; accepting a booking that overlaps breaks every later test.

## Where to read next

- [The calendar row that uses it](../22-intervals/notes/16-calendar-booking-problems.md)
- [The segment tree for the count](segment-tree.md)
- [Endpoint sweep counting](endpoint-sweep-counting.md)
