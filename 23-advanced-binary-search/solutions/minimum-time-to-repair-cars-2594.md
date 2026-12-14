# 2594. Minimum Time to Repair Cars

## The statement

A list of mechanics' ranks and the number of cars to repair. A mechanic of rank r repairs one car in r minutes, four cars in four times r minutes, and in general n cars in n squared times r minutes. Every mechanic works at the same time, and the question asks for the smallest number of minutes by which all the cars are repaired. The official examples are ranks four, two, three and one with ten cars, which answers sixteen, and ranks five, one and eight with six cars, which answers sixteen.

## Hints

In a fixed number of minutes, a mechanic of rank r finishes every car whose repair time fits, which is the largest whole number whose square times r is within the minutes. Summing that over the mechanics decides a candidate, and the sum only rises with the minutes, so the smallest time that repairs them all is a search.

## The solution

Search the minutes from one up to the fastest mechanic's rank multiplied by the number of cars squared, which is a time that always works because that mechanic alone can repair them all. Test a middle time by taking an integer square root of the time over each rank and adding the results, and move down when the count reaches the number of cars and up when it does not.

The product at the top of the range is computed in a long, because a rank of a hundred and a million cars squared is far past what an int holds, and the count is a whole number of cars, so the square root is truncated rather than rounded.

## What it costs

One count costs the number of mechanics, and the search runs a logarithmic number of counts over the time range, so the whole answer costs the number of mechanics times the logarithm of the largest time. The extra space is constant.

## Why the count is exact

A mechanic's cars are repaired one after another, and the n-th car finishes at n squared times the rank, so the cars done by a given moment are exactly the whole numbers whose square times the rank fits. That is an integer square root, and the mechanics do not interact, so the total is a sum. The count is therefore a decision rather than an estimate.

![Diagram: the repair solution](../diagrams/ke-solution-2594.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The time to test] --> B[Square root per rank]
    B --> C[Add the cars]
    C --> D{Enough cars?}
    D -->|yes| E[Search below]
    D -->|no| F[Search above]
    E --> G[The smallest time]
    F --> G
```

</details>

## Where to read next

- [The practice route](../problem-sets/ke-practice.md)
- [875. Koko Eating Bananas](../solutions/koko-eating-bananas-875.md)
- [Koko eating bananas](../notes/08-koko-eating-bananas.md)
- [Chapter 23](../README.md)
