# 7. Meeting Rooms II

## The problem in one line

Given meetings as start and end pairs, how many rooms does the whole list need? The answer is the largest number of meetings running at the same instant, and the row reads that number three ways: a heap of the ends, a sweep over the two sorted endpoint lists, and a pass over the boundary events.

## The heap reading

Sort the meetings by their start, keep the end of every meeting still running in a min heap, and before a meeting is admitted take off every end that is not after the new start. The size of the heap after the new meeting is pushed is how many rooms are in use at that moment, and the largest size over the whole list is the answer. [The heap reading](../explanations/rm2-heap.md) works the reasoning through.

## The sweep and the events

The same count comes from sorting the starts and the ends apart and walking them with one pointer each: a start takes a room, an end gives one back, and the largest count is the answer. Written as a list of boundary events, the same walk becomes one pass over two events per meeting. [The sweep and the events](../explanations/rm2-sweep.md) covers both.

## The boundary decides the count

A room is free at the instant its meeting ends, so a meeting that ends at 5 and one that starts at 5 use one room between them and not two. That is the convention the official problem uses. The row also carries the closed reading, where those two meetings share the point 5 and need two rooms, because the chapter's earlier rows use closed intervals and the difference is worth seeing on the same list.

## On the lesson runs

The lesson is 0 to 30, 5 to 10 and 15 to 20: all three readings answer two rooms and the busiest moment is 5, where two meetings are running. Meetings 1 to 5 and 5 to 8 answer one room under the official convention and two under the closed one. Meetings 7 to 10 and 2 to 4 answer one room and are busiest at 2. Three copies of 1 to 3 answer three rooms, 1 to 10 with 2 to 4 and 5 to 6 answer two, and an empty list answers zero.

## The code

```java
    /** The rooms needed when a room is free at the instant its interval ends. */
    public static int minRooms(int[][] intervals) {
        int[][] byStart = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) {
            byStart[i] = new int[] {intervals[i][0], intervals[i][1]};
        }
        Arrays.sort(byStart, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<Integer> running = new PriorityQueue<>();
        int rooms = 0;
        for (int[] interval : byStart) {
            while (!running.isEmpty() && running.peek() <= interval[0]) {
                running.poll();
            }
            running.add(interval[1]);
            rooms = Math.max(rooms, running.size());
        }
        return rooms;
    }
```

## What it costs

The heap reading sorts the list and then pushes every meeting once and pops it at most once, so the time is the sort plus the list. The sweep sorts two arrays and walks them once. The event pass sorts two events per meeting. Each reading keeps space proportional to the list.

## What the count does not answer

The count says how many rooms are enough, never which meeting takes which room. Assignment is a different question, and it needs a reading that hands back a particular room.

## Where to read next

- [Practice](../problem-sets/rm2-practice.md)
- [The ledger](../worked-examples/rm2-ledger.md)
- [The three readings side by side](../comparisons/rm2-forms.md)
- [Endpoint sweep counting](../../patterns/endpoint-sweep-counting.md), the guide for the sweep
- [Min heap with interval sorting](../../patterns/min-heap-interval-sorting.md), the guide for the heap
- [Chapter 22](../README.md)

![Diagram: Meeting Rooms II](../diagrams/07-meeting-rooms-ii.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort on the left end] --> B[A heap holds the ends]
    B[A heap holds the ends] --> C[Free what ended by now]
    C[Free what ended by now] --> D[The largest size is the rooms]
```

</details>
