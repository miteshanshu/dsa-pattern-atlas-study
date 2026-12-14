# The practice route

## The two problems

Both practice problems keep this row's search and change the count, which is the point of the pair: one divides a time by each bus's trip time and rounds down, the other takes an integer square root per mechanic's rank.

## 875. Koko Eating Bananas

A list of piles and the hours available. The eater picks one rate, works one pile at a time, and a pile costs the ceiling of its size over the rate. A candidate rate is feasible when the total of those ceilings is within the hours, and the total only falls as the rate rises, so the smallest feasible rate is a search.

This is the row's own problem, written with its official signature. The official examples answer four, thirty and twenty three; the second is the case where the hours equal the number of piles, so the answer is the largest pile, and the third takes two hours off that answer.

## 2594. Minimum Time to Repair Cars

A list of mechanics' ranks and a number of cars. A mechanic of rank r repairs one car in r minutes, four cars in four times r, and in general the cars a mechanic finishes in a candidate time is the largest whole number whose square, times r, fits in that time. A candidate time is feasible when the counts over all the mechanics reach the number of cars, and the count only rises with the time, so the smallest feasible time is a search.

The official examples both answer sixteen. The second one is the case where one mechanic does most of the work while another takes a single car.

## Why these two

The first problem is the row's own reading with the official signature, so it shows the same test in the shape a judge expects. The second keeps a counting test but moves the arithmetic to an integer square root, which is the part most easily got wrong: the count must be taken in whole numbers, and the product that sets the ceiling of the range has to be computed in a long. Between them the pair shows the range of the reading: one divides and rounds up, the other takes a root, and both answer with the first candidate that passes.

![Diagram: the practice route](../diagrams/ke-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[875 ceilings each pile] --> B[Answers four, thirty and 23]
    B --> C[2594 takes a root per rank]
    C --> D[Answers sixteen and sixteen]
    D --> E[Same search, two counts]
```

</details>

## Where to read next

- [875. Koko Eating Bananas](../solutions/koko-eating-bananas-875.md)
- [2594. Minimum Time to Repair Cars](../solutions/minimum-time-to-repair-cars-2594.md)
- [The ledger of cases](../worked-examples/ke-ledger.md)
- [Koko eating bananas](../notes/08-koko-eating-bananas.md)
- [Chapter 23](../README.md)
