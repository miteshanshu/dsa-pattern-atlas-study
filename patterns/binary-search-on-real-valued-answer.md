# Binary search on a real-valued answer

## When the answer is not an index

Every earlier search in this atlas looked for a position inside an array or for a whole number that satisfies a test. This guide covers the case where the answer is a real number: a gap, an average, a distance, a position on a line. Nothing in the input is the answer, and the answer is almost never a value the input contains.

The shape is still the same three pieces. A candidate answer exists in a range. A test says whether a candidate is good enough. The test is monotone, so the candidates split into a failing run and a passing run with one boundary. The search walks to that boundary by halving.

## What changes when the domain is continuous

Two things change, and both of them are about stopping.

The first is that a match never happens. An integer search can hit the target exactly and return; a real search compares and narrows, and every candidate it ever tests is wrong except in the limit. So the loop cannot stop on equality and must stop on the width of the interval.

The second is that the boundary is now a limit rather than a value in the range. The answer is the real number the failing side approaches. Reporting a candidate from the failing side is reporting something the test has already rejected, so the reported answer comes from the passing side.

## Two stopping rules

The width rule keeps halving while the interval is wider than an error bound: `while (high - low > error)`. It is the honest rule when the caller states an error bound, and it is what the problem statements usually mean by "answers within 1e-5 will be accepted".

The count rule halves a fixed number of times and does not look at the width at all. It is the rule to prefer when the range is wide, when the test is expensive, or when the answer has to be reproducible. Halving takes a range of width W below W over two to the k, so a range of one hundred million is below one part in a billion after about thirty-seven halvings; a hundred halvings is comfortably past that for any range a double can hold.

The two rules are not interchangeable in one respect: the width rule's final answer depends on the error bound, and a caller who asks for a tighter bound than the arithmetic can represent will loop forever. The count rule cannot loop forever.

## The test has to be exact at the boundary

On a real domain the test usually counts something, and the count has to match the real arithmetic rather than a rounded version of it. The classic mistake is to count `gap / width` as a whole number when the division is exact: a gap of six split by a width of three needs one station, not two, and an integer division that rounds down reports two.

Count what the test asks for, in the arithmetic that answers it. If the question is how many stations a gap of size d needs so that no piece exceeds w, the answer is the number of pieces minus one, and the number of pieces is d over w rounded up.

## Where it goes wrong

- Too few halvings: the reported answer is above the true one by more than the tolerance.
- The answer taken from the wrong side: the reported value is one the test rejects.
- A rounded feasibility count: the search converges to a slightly wrong boundary, and the error is invisible because the loop still terminates.
- An error bound below the arithmetic's resolution: the loop stops making progress and never ends.

## In this chapter

Row 23.19 is the row this guide belongs to: it adds stations to a line to minimise the largest gap, which is the count rule with a real answer. Its two practice problems move the same idea to a centre that minimises a sum of distances, where the test is a comparison of two candidate points rather than a monotone count, and to a horizontal line that splits a set of squares into equal areas, which keeps the real answer and replaces the count with an area.

![Diagram: search a real answer](diagrams/binary-search-on-real-valued-answer.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Answer is a real number in a known range] --> B[Candidate in the middle of the range]
    B --> C{Test passes at the candidate?}
    C -->|yes| D[Keep the passing side]
    C -->|no| E[Keep the failing side]
    D --> F{Interval narrow enough?}
    E --> F
    F -->|no| B
    F -->|yes| G[Report the passing side]
```

</details>

## Template implementation

The implementation is [RealAnswerSearch](../23-advanced-binary-search/src/main/java/atlas/real/RealAnswerSearch.java). It keeps a low and a high candidate, halves them a fixed number of times, and moves the low end up only when the stations the middle width needs is more than the budget, so the reported high end is the smallest width that fits.

This exact standalone template matches the compiled row source. It relies on the input being sorted and the budget being non-negative, both refused rather than assumed.

```java
    public static double minMaxGap(int[] stations, int k) {
        if (stations == null || stations.length < 2) {
            throw new IllegalArgumentException("at least two stations are needed");
        }
        if (k < 0) {
            throw new IllegalArgumentException("the station budget must not be negative");
        }
        for (int i = 1; i < stations.length; i++) {
            if (stations[i] < stations[i - 1]) {
                throw new IllegalArgumentException("the stations must be sorted");
            }
        }
        double low = 0.0;
        double high = stations[stations.length - 1] - stations[0];
        for (int step = 0; step < HALVINGS; step++) {
            double middle = (low + high) / 2.0;
            if (stationsNeeded(stations, middle) > k) {
                low = middle;
            } else {
                high = middle;
            }
        }
        return high;
    }
```

## Where to read next

- [The row itself](../23-advanced-binary-search/notes/19-minimise-maximum-distance.md)
- [Halving a width, not an index](../23-advanced-binary-search/explanations/rv-halving.md)
- [Stopping on precision](../23-advanced-binary-search/explanations/rv-precision.md)
- [Chapter 23](../23-advanced-binary-search/README.md)
