# 2187. Minimum Time to Complete Trips

## The statement

A list of buses, each with the time it takes to complete one trip, and the number of trips that all of them together must make. A bus runs repeatedly, one trip after another, and the buses do not affect each other. Return the smallest time by which at least that many trips are finished. The official examples are one, two, three with five trips, which answers three, and a single bus of two with one trip, which answers two.

## Hints

In a fixed time, one bus completes the whole number of trips that fit, which is the time divided by that bus's trip time. Summing that over the buses decides a candidate, and the sum only rises with the time, so the smallest time that reaches the target is a search.

## The solution

Set the range from one unit of time up to the fastest bus's trip time multiplied by the number of trips required, which is a time that always works because that bus alone can finish them all. Halve the range, count the trips at the middle, and move down when the count reaches the target and up when it does not. The walk ends on the smallest time that reaches it.

The product at the top of the range is computed in a long, because both factors fit in an int and their product does not.

## What it costs

One count costs the number of buses, and the search runs a logarithmic number of counts over the time range, so the whole answer costs the number of buses times the logarithm of the largest time. The extra space is constant.

## Why the count is exact

Every bus finishes its trips at whole multiples of its own trip time, so the trips it has finished by a given moment are exactly the count of those multiples that fit, which is a division. The buses do not interact, so the total is the sum. That makes the count a decision rather than an estimate, and its monotonicity is what makes the halving walk valid.

![Diagram: the trips solution](../diagrams/pp-solution-2187.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The time to test] --> B[Divide by each bus]
    B --> C[Sum the trips]
    C --> D{Enough trips?}
    D -->|yes| E[Search below]
    D -->|no| F[Search above]
    E --> G[The smallest time]
    F --> G
```

</details>

## Where to read next

- [The practice route](../problem-sets/pp-practice.md)
- [1870. Minimum Speed to Arrive on Time](../solutions/minimum-speed-to-arrive-on-time-1870.md)
- [Painter's partition](../notes/07-painter-s-partition.md)
- [Chapter 23](../README.md)
