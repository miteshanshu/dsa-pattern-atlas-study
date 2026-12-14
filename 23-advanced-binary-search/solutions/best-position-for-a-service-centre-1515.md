# 1515. Best Position for a Service Centre

## The statement

Customer positions are given in a plane, and the question asks for the position of a service centre that minimises the sum of the Euclidean distances from the centre to every customer. Any answer within ten to the minus five of the true one is accepted.

The official examples are four customers at the corners of a unit square, which answer four, and two customers at one, one and three, three, which answer two point eight two eight four three.

## Hints

There is no array and no list of candidate positions. The answer is a pair of real numbers, so the search has to run over a rectangle of positions.

The sum of distances to a set of points is convex: it has one lowest point and no other local low. That is what allows a search that compares two candidates instead of testing a count.

Ask how to search one coordinate when the other is fixed. The answer is a search over a single real range, which the row already has.

## The solution

The outer search narrows x, and each candidate x is scored by narrowing y for that column and taking the best sum there.

```java
double lowX = 0.0;
double highX = 100.0;
for (int step = 0; step < HALVINGS; step++) {
    double leftX = lowX + (highX - lowX) / 3.0;
    double rightX = highX - (highX - lowX) / 3.0;
    double leftSum = columnSum(positions, leftX);
    double rightSum = columnSum(positions, rightX);
    if (leftSum < rightSum) {
        highX = rightX;
    } else {
        lowX = leftX;
    }
}
double middle = (lowX + highX) / 2.0;
return columnSum(positions, middle);
```

The inner search is the same shape on y, with the same hundred halvings, and the sum is the total of the Euclidean distances from one candidate point.

## Why comparing two candidates is the right discard

The sum of distances to fixed points is convex in the centre, so the value at two interior points tells you which side of them the lowest point must lie on: if the left candidate is better, the lowest point cannot be to the right of the right candidate. That is the discard, and it does not need a yes or no test at all. It is the reason this problem is a sibling of the row's technique and not the technique itself, and the row's practice page says so.

## Why the answer is accurate enough

Two hundred halvings in total, a hundred in each coordinate, take the rectangle far below the ten to the minus five the statement accepts. The first official example lands on four and the second on two point eight two eight four two seven, which is the square root of eight to seven digits.

## What it costs

Each test of the outer search costs a full inner search, so the work is a hundred times a hundred candidate sums, each walking every customer. That is ten thousand passes over the customer list, which is small for the fifty customers the statement allows, and constant extra space.

![Diagram: narrowing two ranges](../diagrams/rv-solution-1515.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Two candidates on the x range] --> B[Score each by narrowing y]
    B --> C{Which sum is smaller?}
    C -->|left| D[Keep the left part of x]
    C -->|right| E[Keep the right part of x]
    D --> F{Halvings left?}
    E --> F
    F -->|yes| A
    F -->|no| G[Report the best sum]
```

</details>

## Where to read next

- [The practice route](../problem-sets/rv-practice.md)
- [3453. Separate Squares I](separate-squares-i-3453.md)
- [Four forms of the same search](../comparisons/rv-forms.md)
- [Chapter 23](../README.md)
