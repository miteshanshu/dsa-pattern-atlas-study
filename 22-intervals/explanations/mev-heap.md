# The heap of end days

## The rule

One min heap holds the end day of every event that has started and not yet ended. Each day pushes the events that start that day, drops the ends that are already behind it, and reads the front.

```java
    /** The days attended, in order, when up to a given number of events may be attended each day. */
    public static int[] attend(int[][] sortedByStart, int perDay) {
        PriorityQueue<Integer> ends = new PriorityQueue<>();
        List<Integer> days = new ArrayList<>();
        int day = 0;
        int next = 0;
        while (next < sortedByStart.length || !ends.isEmpty()) {
            if (ends.isEmpty()) {
                day = Math.max(day, sortedByStart[next][0]);
            }
            while (next < sortedByStart.length && sortedByStart[next][0] <= day) {
                ends.add(sortedByStart[next][1]);
                next++;
            }
            while (!ends.isEmpty() && ends.peek() < day) {
                ends.poll();
            }
            for (int taken = 0; taken < perDay && !ends.isEmpty(); taken++) {
                ends.poll();
                days.add(day);
            }
            day++;
        }
        int[] out = new int[days.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = days.get(i);
        }
        return out;
    }
```

## Why the heap holds exactly the available events

The pointer over the sorted starts guarantees that an event is pushed on the first day it can be attended and never before. The drop loop removes an event on the first day it can no longer be attended. Between those two rules the heap holds exactly the events available today, which is the set the choice is made from.

## Why the front is the choice

The heap is keyed by end day, so its front is the available event that ends soonest. That is the event whose remaining chances are fewest, which is why it is the one to take.

## Why the day loop does not run over empty days

When the heap is empty the day jumps to the next start rather than stepping through days with nothing to attend. Without that jump a schedule of two events a year apart would still loop over every day between them.

## What it costs

One push per event and at most one pop per event, each costing the logarithm of the events in the heap, plus the sort. The heap never holds more than the events that have started and not ended.

## Where to read next

- [Why the greedy choice is safe](../explanations/mev-greedy.md)
- [Min heap with interval sorting](../../patterns/min-heap-interval-sorting.md)
- [The ledger](../worked-examples/mev-ledger.md)

![Diagram: the heap of end days](../diagrams/mev-heap.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One heap of end times] --> B[Only events that have started]
    B[Only events that have started] --> C[Ends before today are gone]
    C[Ends before today are gone] --> D[The front ends soonest]
```

</details>
