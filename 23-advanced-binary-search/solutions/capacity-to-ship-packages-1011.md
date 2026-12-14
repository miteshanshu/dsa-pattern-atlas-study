# 1011. Capacity To Ship Packages Within D Days

## The statement

A list of package weights and a number of days. The ship loads packages from the belt in the order given, never carries more than its capacity, and has to ship everything within the days available. Return the smallest capacity that does it. The official examples are the weights one to ten with five days, which answers fifteen; the weights three, two, two, four, one and four with three days, which answers six; and the weights one, two, three, one and one with four days, which answers three.

## Hints

At a fixed capacity the days a belt needs are counted by filling each day as far as the capacity allows, and a package heavier than the capacity cannot be shipped at all. The total days only falls as the capacity rises, so the smallest capacity that fits is a search.

## The solution

Search the capacities from the heaviest package up to the total weight. Test a middle capacity by filling one day at a time and counting the days, move down when the count is within the days available and up when it is not, and stop on the smallest capacity that fits.

The range starts at the heaviest package because a package cannot be split across two days, and ends at the total weight, which one day can always take. The middle is the low end plus half the difference, so the sum of the ends never has to be computed.

## What it costs

One test costs the number of packages, and the search runs a logarithmic number of tests over the range of capacities, so the whole answer costs the number of packages times the logarithm of the total weight. The extra space is constant.

## Why the order matters

The fill has no choice in it because the belt fixes the order: a day can only take a prefix of what is left. That is what makes the day count exact, and it is also what a reader can get wrong by sorting the packages, which would ship them in an order the belt does not allow.

![Diagram: the capacity search](../diagrams/cap-solution-1011.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The capacity to test] --> B[Fill the days in order]
    B --> C[Count the days]
    C --> D{Within the days?}
    D -->|yes| E[Search below]
    D -->|no| F[Search above]
    E --> G[The smallest capacity]
    F --> G
```

</details>

## Where to read next

- [The practice route](../problem-sets/cap-practice.md)
- [2141. Maximum Running Time of N Computers](maximum-running-time-of-n-computers-2141.md)
- [Capacity to ship packages](../notes/09-capacity-to-ship-packages.md)
- [Chapter 23](../README.md)
