# Minimise Maximum Distance

## What the row asks

Stations sit on a straight road at given positions. A budget of new stations has to be spent between them, and the question asks for the smallest possible largest gap between neighbouring stations once the budget is spent. The answer is a distance, so it is a real number, and it is usually a fraction nobody typed.

Nothing in the input is the answer. No position in the array equals it, and no position can be moved. That is the change this row makes: the search runs over the possible answers, not over the array.

## Why the answer can be searched

Fix a candidate width w and ask one question: can every gap be brought to w or less using the budget? That question has a yes or no answer, and it is easy to compute. Each existing gap of size d needs enough new stations to cut it into pieces no wider than w, and the number of pieces is d over w rounded up, so the stations that gap needs is that number minus one.

The test is monotone in w. A wider w never needs more stations than a narrower one, because every piece that satisfied the narrow width also satisfies the wide one. So the answers split into a failing run of widths that are too tight and a passing run of widths that are wide enough, with a single boundary between them, and the boundary is the answer.

That is the whole technique: a monotone yes or no test over a real range, plus the halving from the searching chapter.

## The search

The range is from zero to the span between the first and last station, because no answer can be wider than the whole road and none can be negative. The midpoint is tested, and the failing side is kept when the midpoint fails, so the interval always holds the boundary and always shrinks.

```java
for (int i = 1; i < stations.length; i++) {
    double gap = stations[i] - stations[i - 1];
    needed += (int) Math.ceil(gap / width) - 1;
    if (needed > 1_000_000) {
        return Integer.MAX_VALUE;
    }
}
return needed;
```

The count is the part that goes wrong if it is written carelessly. A gap of six split by a width of three needs one station, because two pieces of three are enough, and a count that divides and rounds down reports two. The rounded-up piece count is what the question asks for, so the rounded-up piece count is what the code computes.

## Stopping

A real answer is never hit exactly, so the loop cannot stop on a match. This row stops after a fixed hundred halvings, which takes any road length this problem allows below one part in a billion of itself, and reports the passing end of the interval. Reporting the failing end would hand back a width the test has already rejected.

## What it costs

Each test walks the stations once, so the search costs one pass per halving, a hundred passes, and constant extra space. The count is independent of how small the answer is: a road of a billion units and a road of one unit both take a hundred tests, which is why the fixed count is the rule used here rather than a loop that waits for the interval to fall below an error bound.

## The two practice problems

[1515 Best Position for a Service Centre](../solutions/best-position-for-a-service-centre-1515.md) keeps the real answer and drops the monotone count: the centre is a point in a plane and the test compares two candidate points, so the interval is narrowed from both ends.

[3453 Separate Squares I](../solutions/separate-squares-i-3453.md) keeps the real answer and the monotone test, and changes what is counted: the test measures how much area sits below a horizontal line, which rises as the line rises.

![Diagram: the width is the answer](../diagrams/19-minimise-maximum-distance.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Stations on a line and a budget] --> B[Candidate width in the middle of the range]
    B --> C[Stations each gap needs at that width]
    C --> D{Total within budget?}
    D -->|no| E[Keep the wider half]
    D -->|yes| F[Keep the narrower half]
    E --> G{Range narrow enough?}
    F --> G
    G -->|no| B
    G -->|yes| H[Report the passing width]
```

</details>

## Where to read next

- [The guide: binary search on a real-valued answer](../../patterns/binary-search-on-real-valued-answer.md)
- [Halving a width, not an index](../explanations/rv-halving.md)
- [Stopping on precision](../explanations/rv-precision.md)
- [The walk ledger](../worked-examples/rv-ledger.md)
- [Chapter 23](../README.md)
