# The practice route

## The two problems

Both practice problems keep this row's search and change the test, which is the point of the pair: one is the row's own problem with its official signature, the other drops the order and sums capped minutes against a running time.

## 1011. Capacity To Ship Packages Within D Days

A list of package weights and a number of days. The ship loads packages in the order given and never carries more than its capacity, so a candidate capacity is feasible when a single left-to-right fill of the belt takes no more than the days available, and the day count only falls as the capacity rises, so the smallest feasible capacity is a search.

This is the row's own problem, written with its official signature. The official examples answer fifteen, six and three; the third is the case where every day carries a single package except the last, so the answer is the heaviest package.

## 2141. Maximum Running Time of N Computers

A number of machines and a list of batteries, each lasting a given number of minutes. Batteries can be moved between machines at any whole minute, so a candidate running time is feasible when the batteries together supply the machines times the time, counting each battery at no more than the time. That total only rises with the time, so the largest feasible time is a search, and the walk moves the other way from this row's own problem.

The official examples answer four and two. The second is the case where every battery is shorter than the answer, so all of them are counted whole.

## Why these two

The first problem is the row's own reading with the official signature, so it shows the same test in the shape a judge expects. The second keeps the search but replaces the ordered fill with a capped sum, which is where the reading is easiest to over-copy: there is no order to respect, the candidate is a time rather than a capacity, and the search looks for the largest passing value instead of the smallest. Between them the pair shows both directions of the same walk.

![Diagram: the practice route](../diagrams/cap-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[1011 fills the days] --> B[Answers 15, 6 and 3]
    B --> C[2141 caps and sums]
    C --> D[Answers four and two]
    D --> E[Same walk, both directions]
```

</details>

## Where to read next

- [1011. Capacity To Ship Packages Within D Days](../solutions/capacity-to-ship-packages-1011.md)
- [2141. Maximum Running Time of N Computers](../solutions/maximum-running-time-of-n-computers-2141.md)
- [The ledger of cases](../worked-examples/cap-ledger.md)
- [Capacity to ship packages](../notes/09-capacity-to-ship-packages.md)
- [Chapter 23](../README.md)
