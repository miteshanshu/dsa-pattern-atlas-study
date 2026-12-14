# The sweep

## The rule

Every event opens at its start and closes at its end. Sorted by time with the closings first at a shared moment, one pass adds one at an opening and takes one at a closing, and the largest count is how many run at once.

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

## Why the count is the answer

After the pass has handled every event up to a moment, the running count is exactly the number of events whose start has passed and whose end has not. So the largest count over the pass is the largest number running at once, and no smaller number of places would do.

## The tie rule

An event that ends at a moment is over before another begins then, so the closing comes first in the sort and the touching pair never adds up. Reading the other way would count both and overstate every touching timetable.

## The profile

Writing the same pass out instant by instant gives the count at every moment, which is what the ledger prints.

```java
    /** The number of events running at each instant from the first start up to the last end. */
    public static int[] countsPerInstant(int[][] events) {
        if (events.length == 0) {
            return new int[0];
        }
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        for (int[] event : events) {
            low = Math.min(low, event[0]);
            high = Math.max(high, event[1]);
        }
        int[] counts = new int[high - low + 1];
        int running = 0;
        int at = low;
        for (int[] event : boundaryEvents(events)) {
            while (at < event[0]) {
                counts[at - low] = running;
                at++;
            }
            running += event[1];
        }
        while (at <= high) {
            counts[at - low] = running;
            at++;
        }
        return counts;
    }
```

## What it costs

One sort of two events per event, then one step per event; the profile adds one step per instant between the first start and the last end.

![Diagram: the sweep](../diagrams/cnc-sweep.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Open at the start] --> B[Close at the end]
    B[Close at the end] --> C[Closings come first]
    C[Closings come first] --> D[The running count is the answer]
```

</details>
