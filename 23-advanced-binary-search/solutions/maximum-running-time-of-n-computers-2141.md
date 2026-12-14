# 2141. Maximum Running Time of N Computers

## The statement

A number of machines and a list of batteries, each lasting a given number of minutes. Every machine runs at the same time, a battery can be moved from one machine to another at any whole minute, and a battery cannot be recharged. Return the largest number of minutes all the machines can run together. The official examples are two machines with three batteries of three minutes each, which answers four, and two machines with four batteries of one minute each, which answers two.

## Hints

In a fixed running time, a battery can give at most that many minutes, so the total the batteries can supply is the sum of each battery capped at the time. The machines need the number of machines times the time, and that supply only rises with the time, so the largest time that covers the demand is a search.

## The solution

Search the times from one up to the total battery minutes divided by the number of machines, which is the most the whole supply could ever cover. Test a middle time by adding each battery capped at that time, move up when the total reaches the machines times the time and down when it does not, and stop on the largest time that does.

The product of the machines and the time is computed in a long, because a hundred thousand machines and a large time pass what an int holds, and the capped sum is a long for the same reason.

## What it costs

One test costs the number of batteries, and the search runs a logarithmic number of tests over the range of times, so the whole answer costs the number of batteries times the logarithm of the average supply. The extra space is constant.

## Why a capped sum is enough

The machines do not care which battery runs which machine, only that the total supply covers the demand, because a battery can be swapped at any whole minute. That is what makes the sum exact, and it is the difference from the row's own problem, where the order of the packages decides the days and a sum would say nothing.

![Diagram: the running-time search](../diagrams/cap-solution-2141.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The time to test] --> B[Cap each battery]
    B --> C[Add the minutes]
    C --> D{Enough supply?}
    D -->|yes| E[Search above]
    D -->|no| F[Search below]
    E --> G[The largest time]
    F --> G
```

</details>

## Where to read next

- [The practice route](../problem-sets/cap-practice.md)
- [1011. Capacity To Ship Packages Within D Days](capacity-to-ship-packages-1011.md)
- [Capacity to ship packages](../notes/09-capacity-to-ship-packages.md)
- [Chapter 23](../README.md)
