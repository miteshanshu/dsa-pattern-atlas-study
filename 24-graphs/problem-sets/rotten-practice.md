# The row's practice pair

[The row itself](../notes/09-rotting-oranges.md) · [Chapter 24](../README.md)

![Diagram: the practice pair](../diagrams/rotten-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Many rotten oranges"] --> B["Minutes until none fresh?"]
    A --> C["Distance to the nearest zero?"]
    B --> D["994: the minutes"]
    C --> E["542: the matrix"]
```

</details>

## 994 Rotting Oranges

A grid of zeros, ones and twos, and the question of how many minutes pass before no fresh orange is left, or minus one when one can never be turned. The answer is a number, and the board may be written as it is read.

The route is the row's own walk: queue every rotten orange, count the rings, and answer minus one when a fresh cell is left. Its official examples answer four, minus one and zero, and the second of them is the case the negative answer exists for.

## 542 01 Matrix

A grid of zeros and ones, and the question of the distance of every cell from the nearest zero. The answer is a matrix of the same shape, and the input may not be written.

The route is the same walk with the sources being the zeros and with the level written down instead of counted. Its official examples answer the board itself for a board of zeros around one one, and a corner of ones that answers one and two.

## Why the pair is these two

Both problems are the seeded walk, and they differ in what they do with the level, which is the distinction the row teaches. One counts it and answers a number; the other writes it and answers a matrix, and a reader who can do both has the technique rather than one problem.

The two answers also differ in what may be written. The rotting board may be turned as it is read, because the statement says so, while the matrix must come back as a new grid, which is the difference the row's two methods make visible.

## What to check before submitting

The seeds must all be in the queue before the first cell is read, and each must be marked as it is queued. A walk that seeds late answers a distance that is too large, and a walk that marks on the way out queues cells twice.

The ring count must be read at the top of a pass, and the loop must stop when nothing fresh is left, or the count is one too high for a board that clears in its last pass. The matrix form has no such choice, because every cell's number is written when it is first reached.

The negative answer must be decided from the count of fresh cells rather than from a second scan, and it must be decided before the answer is returned. A board that cannot be cleared and answers a number instead is the fault the second official example catches.
