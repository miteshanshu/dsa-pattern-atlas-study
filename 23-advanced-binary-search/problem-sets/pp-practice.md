# The practice route

## The two problems

Both practice problems keep this row's search and change the test, which is the point of the pair: one counts whole trips inside a fixed time, the other adds up the hours of a ride at a fixed speed, and one of them has an answer that is impossible.

## 2187. Minimum Time to Complete Trips

A list of buses, each with the time it takes for one trip, and a number of trips that all of them together must make. Every bus runs repeatedly and independently, so in a fixed time a bus completes the whole number of trips that fit. A candidate time is feasible when the trips counted over all the buses reach the number required, and the count only rises with the time, so the smallest feasible time is a search.

The official examples answer three and two. The second one is the case where one bus needs its full trip time before the first trip counts at all.

## 1870. Minimum Speed to Arrive on Time

A list of ride distances, taken in order, and the hours available. Every ride but the last waits for the next whole hour before the next train leaves, so a candidate speed costs the ceiling of each ride's hours except the final one, which is counted exactly. A candidate is feasible when the total is within the hours available, and the total only falls as the speed rises, so the smallest feasible speed is a search.

The official examples answer one, three and minus one. The last one is the impossible case: the trains cannot leave early enough however fast they travel, and no speed makes it work.

## Why these two

The first problem is a counting test with whole numbers and no order to respect, which makes it the simplest shape of the row's question. The second keeps a search but makes the test fractional, and the ceiling on all but the last ride is exactly where a hand-written test goes wrong. Between them the pair shows the range of the reading: one counts units, the other measures time, and both answer with the first candidate that passes.

![Diagram: the practice route](../diagrams/pp-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[2187 counts trips] --> B[Divide by each bus]
    B --> C[Answers three and two]
    C --> D[1870 ceilings the hours]
    D --> E[Last ride counted exactly]
    E --> F[Answers one, three, minus one]
```

</details>

## Where to read next

- [2187. Minimum Time to Complete Trips](../solutions/minimum-time-to-complete-trips-2187.md)
- [1870. Minimum Speed to Arrive on Time](../solutions/minimum-speed-to-arrive-on-time-1870.md)
- [The ledger of cases](../worked-examples/pp-ledger.md)
- [Painter's partition](../notes/07-painter-s-partition.md)
- [Chapter 23](../README.md)
