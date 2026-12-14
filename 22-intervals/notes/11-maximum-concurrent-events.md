# 11. Maximum Concurrent Events

## The problem in one line

Given events as start and end pairs, how many run at once at the busiest moment? Turn every event into two boundary events, one opening at its start and one closing at its end, sort them, and keep a running count: the largest count is the answer.

## The convention first

The row uses half-open intervals, so an event that ends at a moment is over before another begins then. That is why a pair that touches at one instant never runs together, and it is the same convention the chapter's platform and room rows use.

## The sweep

Two events per event: one that adds at the start and one that takes away at the end. Sorting by time with the closings first at a shared moment makes one pass enough, and the running count after each change is the number of events in play.

## Four answers from one pass

The same pass answers the maximum, the earliest moment it is reached, the count at any one moment, and the first moment a target count is reached. The profile of counts per instant is the same reading written out, which is what makes the answers consistent rather than four separate algorithms.

## On the lesson runs

The lesson is 1 to 4, 2 to 6, 5 to 8 and 7 to 10, which reaches two at once and is first that busy at 2, with a profile of 1, 2, 2, 1, 2, 1, 2, 1, 1 and 0. A touching pair 1 to 3 and 3 to 5 never runs together, so it never reaches two. Two events that are apart reach one and never two. Three copies of 2 to 4 reach three, first at 2. A long event 1 to 10 with 2 to 3 and 4 to 5 reaches two and is busy at 2. An empty list reaches nothing.

## The code

```java
    /** How many events run at once at the busiest moment. */
    public static int maxConcurrent(int[][] events) {
        int best = 0;
        int running = 0;
        for (int[] event : boundaryEvents(events)) {
            running += event[1];
            best = Math.max(best, running);
        }
        return best;
    }
```

## What it costs

One sort of two events per event and then one step per event, so the time is the sort plus the events.

## What the count does not answer

The count says how many run at once, never which ones or for how long. The profile answers the second, and the chapter's union row answers how much time is covered in total.

## Where to read next

- [Practice](../problem-sets/cnc-practice.md)
- [The ledger](../worked-examples/cnc-ledger.md)
- [The readings side by side](../comparisons/cnc-forms.md)
- [Endpoint sweep counting](../../patterns/endpoint-sweep-counting.md), the guide for the sweep
- [Chapter 22](../README.md)

![Diagram: Maximum Concurrent Events](../diagrams/11-maximum-concurrent-events.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Two boundary events per event] --> B[Sort with closings first]
    B[Sort with closings first] --> C[Keep the running count]
    C[Keep the running count] --> D[The largest count is the maximum]
```

</details>
