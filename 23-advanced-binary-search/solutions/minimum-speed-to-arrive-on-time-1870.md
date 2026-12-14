# 1870. Minimum Speed to Arrive on Time

## The statement

A list of ride distances, taken in order, and the number of hours available. A train can only leave at a whole hour, so every ride but the last waits for the next hour to begin, and the last ride is counted exactly. Return the smallest whole speed, in kilometres per hour, at which all the trains can be taken and the office reached within the hours, or minus one when no speed is enough. The official examples are distances one, three, two with six hours, which answers one, the same distances with two point seven hours, which answers three, and the same distances with one point nine hours, which answers minus one.

## Hints

At a fixed speed, each ride takes its distance divided by the speed, and every ride but the last is rounded up to a whole hour because of the departure rule. Adding the last ride exactly gives the time spent, and that total only falls as the speed rises, so the smallest speed that arrives in time is a search.

## The solution

Refuse the case where the number of rides minus one is already at or past the hours available, because the trains cannot leave early enough however fast they travel. Then search the speeds from one up to the largest answer the statement allows, testing each middle speed by ceiling every ride but the last and adding the final ride exactly, and keep the smallest speed whose total is within the hours.

The test uses floating point deliberately, because the last ride is a fraction of an hour and the comparison is against a fraction. The rides before it are ceilings, so they are whole numbers and contribute no rounding error of their own.

## What it costs

One test costs the number of rides, and the search runs a logarithmic number of tests over the speed range, so the whole answer costs the number of rides times the logarithm of the largest speed. The extra space is constant.

## Why the impossible case is decided first

The trains leave at whole hours, so the first n minus one rides take at least one hour each and the last takes some positive time. If the hours available are no larger than n minus one, no speed can fit, and the search would otherwise run to its ceiling and return a speed that does not work. Deciding it first keeps the answer honest.

![Diagram: the speed solution](../diagrams/pp-solution-1870.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The speed to test] --> B[Ceiling each ride]
    B --> C[Add the last ride exactly]
    C --> D{Within the hours?}
    D -->|yes| E[Search below]
    D -->|no| F[Search above]
    E --> G[The smallest speed]
    F --> G
```

</details>

## Where to read next

- [The practice route](../problem-sets/pp-practice.md)
- [2187. Minimum Time to Complete Trips](../solutions/minimum-time-to-complete-trips-2187.md)
- [Painter's partition](../notes/07-painter-s-partition.md)
- [Chapter 23](../README.md)
