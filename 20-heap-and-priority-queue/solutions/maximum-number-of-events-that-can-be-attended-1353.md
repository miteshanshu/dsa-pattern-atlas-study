[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 1353. Maximum Number of Events That Can Be Attended

## The statement

Each event may be attended on any day from its start to its end, only one event fits on a day, and the most events possible is wanted.

## Hints

1. The days are walked in order, so at each day the only events worth considering are the ones that have started and not yet ended.
2. A min heap keyed by the end day gives the event with the least room left, which is the one to attend today.
3. An event whose end day has passed can never be attended, so it leaves the heap without being counted.

## The solution

```java
/** LeetCode 1353. Maximum Number of Events That Can Be Attended. */
public final class Q1353 {

    private Q1353() {
    }

    /**
     * Returns how many events can be attended when one event may be attended on any day between its
     * start and its end and only one event fits on a day.
     *
     * <p>The reading is the row's with the heap holding the events that are open today: the days are
     * walked in order, every event that has started joins a min heap keyed by its end day, the events
     * that have already ended are dropped, and the event that ends soonest is the one attended today,
     * because it has the least room left.</p>
     */
    public static int maxEvents(int[][] events) {
        int[][] byStart = events.clone();
        Arrays.sort(byStart, (one, other) -> Integer.compare(one[0], other[0]));
        PriorityQueue<Integer> open = new PriorityQueue<>();
        int day = 0;
        int attended = 0;
        int at = 0;
        while (at < byStart.length || !open.isEmpty()) {
            if (open.isEmpty()) {
                day = Math.max(day, byStart[at][0]);
            }
            while (at < byStart.length && byStart[at][0] <= day) {
                open.add(byStart[at][1]);
                at++;
            }
            while (!open.isEmpty() && open.peek() < day) {
                open.poll();
            }
            if (!open.isEmpty()) {
                open.poll();
                attended++;
            }
            day++;
        }
        return attended;
    }
}
```

## What it costs

Each event enters the heap once and leaves it at most once, and the sort is over the events, so the work is the events times the logarithm of the events.

## On the official examples

- The events 1 to 2, 2 to 3 and 3 to 4 can all be attended, on days 1, 2 and 3.
- Adding a second event from 1 to 2 still allows all four, because the first day takes one of them and the second day takes the other.

## Why the earliest end goes first

An event that ends later can wait; an event that ends today cannot. So attending the open event that ends soonest never costs an attendance that could have been spent better, which is the exchange argument the greedy rests on.

![Diagram: sweep the days, keep the open events](../diagrams/ksa-solution-1353.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the events by start day] --> B[Add the events that have started]
  B[Add the events that have started] --> C[Drop the ones that have ended]
  C[Drop the ones that have ended] --> D[Attend the one that ends soonest]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/min-heap-of-size-k-plus-one.md)
- [Ugly Number II](ugly-number-ii-264.md)
- [The row that teaches the reading](../notes/18-sort-k-sorted-array.md)
