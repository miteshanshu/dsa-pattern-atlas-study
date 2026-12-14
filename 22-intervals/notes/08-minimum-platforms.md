# 8. Minimum Platforms

## The problem in one line

A timetable gives each train an arrival and a departure, and the station wants the fewest platforms that hold every train at once. The answer is the largest number of trains standing at the same instant, and the row reads it two ways: as boundary events and as two sorted lists walked with one pointer each.

## The events reading

Two events per train, one adding a train at its arrival and one taking it away at its departure, sorted by time. One pass keeps a running count and the answer is the largest count it reaches. The tie rule is the whole question at a shared instant, and the row reads both rules so the difference is visible: a departure frees its platform first, so a train leaving as another arrives needs no second platform.

## The two pointers reading

Sort the arrivals and the departures apart and walk them with one pointer each: the next arrival takes a platform, and every departure that falls at or before it frees one first. The two readings are the same walk written differently, and the tests check that they agree on two hundred random timetables.

## What this row adds to chapter 21

Chapter 21 already counts platforms with the two-pointer sweep. This row writes the same count as an event list, keeps the arrival-first variant beside it, and shows the closed-interval reading as a difference array, so the tie rule is something the reader sees rather than assumes.

## On the lesson runs

The lesson is six trains arriving from 900 to 1800, and it needs three platforms, with the station busiest at 1100. A train arriving at 1030 as another leaves needs one platform under the handover rule and two under the arrival-first rule. Two trains that never meet need one platform and the station is busiest at 900, three trains at 800 need three platforms and the station is busiest at 800, and an empty timetable needs none.

## The code

```java
    /** The platforms needed, with a departure freeing its platform before an arrival at the same instant. */
    public static int minPlatformsByEvents(int[] arrivals, int[] departures) {
        int platforms = 0;
        int standing = 0;
        for (int[] event : events(arrivals, departures, true)) {
            standing += event[1];
            platforms = Math.max(platforms, standing);
        }
        return platforms;
    }
```

## What it costs

The event reading sorts two events per train and then makes one step per event. The pointer reading sorts two arrays and walks them once. The closed reading is one pass over the span between the first arrival and the last departure.

## What the count does not answer

The count says how many platforms are enough, never which platform a train takes. Assignment needs a different reading, and the row keeps the count alone.

## Where to read next

- [Practice](../problem-sets/plt-practice.md)
- [The ledger](../worked-examples/plt-ledger.md)
- [The two readings side by side](../comparisons/plt-forms.md)
- [Endpoint sweep counting](../../patterns/endpoint-sweep-counting.md), the guide for both readings
- [Chapter 22](../README.md)

![Diagram: Minimum Platforms](../diagrams/08-minimum-platforms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Two events per train] --> B[Sort the events]
    B[Sort the events] --> C[A departure frees first]
    C[A departure frees first] --> D[The largest count is the platforms]
```

</details>
