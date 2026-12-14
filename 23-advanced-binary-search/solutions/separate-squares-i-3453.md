# 3453. Separate Squares I

## The statement

Squares are given by the bottom-left corner and the side length, they may overlap, and overlaps count once per square. The question asks for the lowest horizontal line at which the area below the line equals the area above it, and any answer within ten to the minus five of the true one is accepted.

The official examples are two unit squares, one at the origin and one at two, two, which answer one, and a square of side two at the origin with a square of side one at one, one, which answers one point one six six six seven.

## Hints

The line only has to be found, not proved, and the area below it rises as the line rises. That is a monotone test over a real range.

Work out what the total area is before searching, because the test compares the area below the line with half of that total.

Ask what happens at a line that sits below every square, and at a line above all of them. Those two answers are the ends of the range.

## The solution

The total area is computed once. The range runs from zero to the top of the highest square, and every test asks how much area sits below a candidate line.

```java
double total = 0.0;
for (int[] square : squares) {
    double top = square[1] + square[2];
    double height = Math.min(top, line) - square[1];
    if (height > 0.0) {
        total += height * square[2];
    }
}
return total;
```

Each square contributes the part of its height that lies under the line, and a square entirely above the line contributes nothing, which is why the height is clipped at zero.

```java
double half = total / 2.0;
double low = 0.0;
double high = top;
for (int step = 0; step < HALVINGS; step++) {
    double middle = (low + high) / 2.0;
    if (areaBelow(squares, middle) < half) {
        low = middle;
    } else {
        high = middle;
    }
}
return high;
```

The search keeps the failing side below and the passing side above, so the upper end is the lowest line that has at least half the area below it.

## Why the reported end is the lowest line

Two different lines can satisfy the balance when a stretch of the picture has no area in it, which is exactly what the first official example shows: every line between one and two balances. The question asks for the lowest of them, and the search finds the boundary rather than any balanced line, so the answer is the bottom of that stretch.

## Why a fixed count and not a tolerance

The tolerance is in the statement, and it would be natural to stop when the range is narrower than it. The areas here reach a trillion square units, so the range is wide and the arithmetic runs out of digits before a very small tolerance is met. A hundred halvings takes the range below a billionth of its starting width, which is far past what the answer needs and cannot fail to terminate.

## What it costs

Each test walks every square once, so the search costs one pass per halving and constant extra space beyond the input. The cost does not depend on how small the answer is, only on the width of the range and the number of halvings.

![Diagram: the area test](../diagrams/rv-solution-3453.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Total area of every square] --> B[Half of the total]
    B --> C[Candidate line in the middle of the range]
    C --> D[Area below the line]
    D --> E{At least half?}
    E -->|no| F[Line rises]
    E -->|yes| G[Line falls]
    F --> H{Halvings left?}
    G --> H
    H -->|yes| C
    H -->|no| I[Report the lowest balanced line]
```

</details>

## Where to read next

- [The practice route](../problem-sets/rv-practice.md)
- [1515. Best Position for a Service Centre](best-position-for-a-service-centre-1515.md)
- [The row itself](../notes/19-minimise-maximum-distance.md)
- [Chapter 23](../README.md)
