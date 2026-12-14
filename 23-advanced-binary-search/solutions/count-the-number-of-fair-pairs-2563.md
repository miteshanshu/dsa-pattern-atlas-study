# 2563. Count the Number of Fair Pairs

## The statement

An array of values, a lower bound and an upper bound. A pair of positions with the first before the second is fair when the sum of the two values lies between the bounds inclusive, and the question asks how many fair pairs there are.

The official examples answer six for the values nought, one, seven, four, four and five with a window from three to six; one for the values one, seven, nine, two and five with both bounds at eleven; and fifteen for six zeros with both bounds at nought.

## Hints

Sort a copy of the values once.

For each element, the partners after it must make the sum at least the floor, so the first partner that is big enough is a lower bound.

They must also keep the sum at most the ceiling, so the first partner that is too big is an upper bound.

The count for one element is the difference of the two bounds, and the total is the sum of those differences.

## The solution

The values are sorted once, and each element is counted against the part of the array after it.

```java
long low = (long) lower - sorted[i];
long high = (long) upper - sorted[i];
int from = firstAtLeast(sorted, i + 1, low);
int to = firstAbove(sorted, i + 1, high);
if (to > from) {
    total += to - from;
}
```

The two bounds start at the index after the element, so a pair is counted once and never with itself. The difference of two bounds is the number of partners that fit both ends of the window at once.

## Why the bounds are computed in longs

A value near a billion subtracted from a bound near minus a billion leaves an int, and the subtraction of two such values overflows before the comparison. Both ends of the window are widened to a long first, and the comparison then reads a value that cannot wrap.

## What it costs

The sort is one pass of comparisons over the array, and each element costs two halvings of the remaining array, so the whole count is the sort plus the array's logarithm times its length. A nested scan would cost the square of the length, which is the answer the walk replaces.

![Diagram: two bounds per element](../diagrams/ex-solution-2563.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Values] --> B[Sorted copy]
    B --> C[For each element: floor less the value]
    B --> D[Ceiling less the value]
    C --> E[First partner at or above the floor]
    D --> F[First partner above the ceiling]
    E --> G[Partners that fit]
    F --> G
    G --> H[Add the difference to the total]
```

</details>

## Where to read next

- [The practice route](../problem-sets/ex-practice.md)
- [2070. Most Beautiful Item for Each Query](../solutions/most-beautiful-item-for-each-query-2070.md)
- [Two bounds inside the bracket](../explanations/ex-bounds.md)
- [The row itself](../notes/22-exponential-search.md)
- [Chapter 23](../README.md)
