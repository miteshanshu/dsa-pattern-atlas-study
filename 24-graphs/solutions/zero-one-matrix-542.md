# 542 01 Matrix

[The row itself](../notes/09-rotting-oranges.md) · [The practice pair](../problem-sets/rotten-practice.md) · [Chapter 24](../README.md)

![Diagram: the distance matrix route](../diagrams/rotten-solution-542.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Queue every zero"] --> B["Write the distance on arrival"]
    B --> C["Spread one ring"]
    C --> D["Answer the matrix"]
```

</details>

## The problem

A grid of zeros and ones, and the question of the distance of every cell from the nearest zero, where a step goes to a cell that shares a side. The answer is a matrix of the same shape, and the input may not be written.

## The route

The compiled Q542 answers a new matrix from the seeded walk, which starts with every zero in the queue and spreads one ring at a time:

```java
        while (!queue.isEmpty()) {
            int[] cell = queue.pollFirst();
            for (int[] step : STEPS) {
```

A cell's number is written when it is first reached, and the walk reads a neighbour's entry to answer the next one. A one that is never reached keeps minus one, which is the case where no zero is beside it by any path.

## Why the first arrival is the nearest

The queue holds one ring at a time and the rings are one layer apart, so a cell reached in ring three is three steps from some zero and cannot be closer to another. That is the same argument the rotting board rests on, and it is why the matrix needs no comparing of several walks.

The table replaces the mark rather than joining it. A cell that has a number is a cell that has been reached, so the walk's visited set and its answer are the same array, which is why the space is one number per cell and not two arrays.

## The official examples

The first board is all zeros around a single one, so every cell is already zero steps from a zero and the answer is the board itself. The second board has a corner of ones, which answers one beside the zeros and two at the far corner.

Both are covered by the practice tests, with a single zero cell, a single row that counts two steps, and a row whose zero is at the other end.

## Costs

Each cell is queued once and taken once, so the time is the number of cells and the space is the answer matrix plus the queue. The queue holds one ring, which is bounded by the board's width.

The answer has to be a new matrix because the input may not be written, so the space is unavoidable. That is the one cost this problem adds to the rotting board, and it is the cost the statement's second example makes plain: the board has to come back as it was given apart from the numbers.
