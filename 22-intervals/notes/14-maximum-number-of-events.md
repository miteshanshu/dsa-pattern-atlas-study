# 14. Maximum Number of Events

## The problem in one line

Each event runs from a start day to an end day and only one event can be attended a day: how many can be attended? Sort by start, keep a min heap of end days, and each day attend the event that ends soonest.

## The convention first

An event that ends on a day can still be attended that day, so a day is inside the event when it is between the start and the end inclusive. That is why the heap drops an end only when it is already behind the current day.

## Two steps

Sorting by start fixes the order in which events become available, so a single pointer pushes every event that has started. A min heap keyed by end then holds the events that are still available, and the day's choice is its front.

```java
    /** The events as start and end pairs, sorted by start and then by end. */
    public static int[][] sortByStart(int[][] events) {
        int[][] sorted = new int[events.length][];
        for (int i = 0; i < events.length; i++) {
            sorted[i] = new int[] {events[i][0], events[i][1]};
        }
        Arrays.sort(sorted, Comparator.<int[]>comparingInt(a -> a[0]).thenComparingInt(a -> a[1]));
        return sorted;
    }
```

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

## Why the earliest end is the right choice

If two events are available today, attending the one that ends sooner cannot cost anything: the other one is still available tomorrow, while the one ending today is not. That exchange is the whole argument, and it is why one greedy choice a day is enough.

## On the lesson runs

The lesson is 1 to 2, 2 to 3 and 3 to 4, which attends all three on days 1, 2 and 3. Three copies of 1 to 2 answer 2, because only two days are inside them, but 3 when two events a day may be attended. A single 1 to 1 answers 1. A long 1 to 10 with 2 to 2 and 3 to 3 answers 3, because the long one can wait for a later day. The crowded set 1 to 2, 1 to 2, 1 to 5 and 2 to 3 answers 4 on days 1, 2, 3 and 4. Two events apart, 1 to 1 and 5 to 5, answer 2. An empty list answers nothing.

## The days, not just the count

The same pass can report which days were attended, which is what the ledger prints:

```java
    /** The days attended, in order, when one event a day may be attended. */
    public static int[] attendedDays(int[][] events) {
        return attend(sortByStart(events), 1);
    }
```

## What it costs

The sort dominates, then every event is pushed once and popped at most once, so the heap work is the events times the logarithm of the events. The heap holds at most the events that have started and not ended.

## What the count does not answer

The count says how many events were attended, never which ones were worth attending or what they were worth. The chapter's weighted row answers the version where each event carries a value.

![Diagram: maximum number of events](../diagrams/14-maximum-number-of-events.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort events by start] --> B[Push every event that has started]
    B[Push every event that has started] --> C[Drop what has ended]
    C[Drop what has ended] --> D[Attend the one that ends first]
    D[Attend the one that ends first] --> E[Move to the next day]
```

</details>
