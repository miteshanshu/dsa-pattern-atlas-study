# 994 Rotting Oranges

[The row itself](../notes/09-rotting-oranges.md) · [The practice pair](../problem-sets/rotten-practice.md) · [Chapter 24](../README.md)

![Diagram: the rotting oranges route](../diagrams/rotten-solution-994.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Queue every rotten orange"] --> B["One ring per minute"]
    B --> C["Fresh left: answer -1"]
    C --> D["Else the minutes"]
```

</details>

## The problem

A grid of zeros, ones and twos, where zero is empty, one is fresh and two is rotten. Every minute, a fresh orange beside a rotten one turns rotten, and the question is how many minutes pass before none is fresh, or minus one when that never happens.

## The route

The compiled Q994 hands the grid to the seeded walk, which reads the ring width and takes exactly that many cells per pass:

```java
            minutes++;
            int ring = queue.size();
            for (int at = 0; at < ring; at++) {
                int[] cell = queue.pollFirst();
                for (int[] step : STEPS) {
```

The ring is what makes the count a count of minutes. The fresh cells are counted before the walk starts and decremented as each is turned, so the answer is minus one exactly when that count is not zero at the end.

## Why the count is exact

A pass is entered only while a fresh cell is left, so every pass counted is a pass that turned something. The last minute of the board is therefore the last pass, and no pass that turned nothing is counted.

The other half is the seeding. Every rotten orange is in the queue before the first cell is read, so the first pass is minute one for all of them at once rather than minute one for one of them. That is why the answer for a board with several rotten oranges is the nearest one's distance and not the first one's.

## The official examples

The first board is the row's lesson and answers four. The second has an orange in the bottom left corner that no path of fresh oranges joins to the rotten one, so it answers minus one. The third is a single row with an empty cell and a rotten one, which answers zero because nothing is fresh.

Both cases are covered by the practice tests, with a single fresh cell that no rotten orange can reach and a board that is empty from the start.

## Costs

Each cell is queued once and taken once, and each take looks at four sides, so the time is the number of cells and the space is the queue plus the grid. The queue holds one ring, and the ring is bounded by the board's width for a single source and by the number of rotten oranges for a seeded walk.

Nothing is allocated beyond the queue, because the rotten cells are the mark: a cell that has been turned is a two, so the board carries both the input and the visited set, and no second grid is needed.
