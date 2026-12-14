# 875. Koko Eating Bananas

## The statement

A list of piles and the number of hours available. The eater chooses one rate, in bananas per hour, and works one pile at a time; a pile of a given size costs the ceiling of its size over the rate. Return the smallest rate at which every pile is finished within the hours. The official examples are the piles three, six, seven and eleven with eight hours, which answers four; the piles thirty, eleven, twenty three, four and twenty with five hours, which answers thirty; and the same piles with six hours, which answers twenty three.

## Hints

At a fixed rate, the hours a pile needs are its size divided by the rate, rounded up, because a partly eaten pile still costs a whole hour. The total over all piles decides a candidate, and the total only falls as the rate rises, so the smallest rate that fits is a search.

## The solution

Search the rates from one up to the largest pile. Test a middle rate by adding the ceiling of each pile over it, move down when the total is within the hours and up when it is not, and stop on the smallest rate that fits.

The range ends at the largest pile because at that rate every pile costs exactly one hour, which finishes everything in as many hours as there are piles. The total is kept in a long, because many large piles at a small rate exceed what an int holds.

## What it costs

One test costs the number of piles, and the search runs a logarithmic number of tests over the range of rates, so the whole answer costs the number of piles times the logarithm of the largest pile. The extra space is constant.

## Why a small rate is still a candidate

A rate below the largest pile is slow but not impossible, because a pile can be eaten over several hours. That is why the range starts at one rather than at the largest pile, and it is the difference between this row and the packing rows, where an item that could not be split set the floor.

![Diagram: the koko solution](../diagrams/ke-solution-875.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The rate to test] --> B[Ceiling each pile]
    B --> C[Add the hours]
    C --> D{Within the hours?}
    D -->|yes| E[Search below]
    D -->|no| F[Search above]
    E --> G[The smallest rate]
    F --> G
```

</details>

## Where to read next

- [The practice route](../problem-sets/ke-practice.md)
- [2594. Minimum Time to Repair Cars](../solutions/minimum-time-to-repair-cars-2594.md)
- [Koko eating bananas](../notes/08-koko-eating-bananas.md)
- [Chapter 23](../README.md)
