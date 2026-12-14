# Two bounds inside the bracket

## The two bounds

A sorted array has two boundaries at any value. The first index whose value is at least the value is the lower bound; the first index whose value is above it is the upper bound. The gap between them is how many copies of the value the array holds.

The bracket does not change either of them. It only supplies the range the search starts from, so a lower bound inside a bracket is the same walk as a lower bound over a whole array, with the first end already known to fail.

## Where the lower bound belongs

A count of values that are too small is a lower bound. In 2563 the pair partner must make the sum at least the window's floor, so the first partner that is big enough is a lower bound, and every partner from there on is too big to fail the floor.

The same bound answers the row's own lesson: the first value at or above a target is a lower bound, and the equality check turns it into a search.

## Where the upper bound belongs

A count of values that are too big is an upper bound. In 2563 the partner must also keep the sum at or below the window's ceiling, so the first partner that is too big is an upper bound, and the partners between the two bounds are exactly the ones that fit.

The pair count for one element is then one subtraction, and the count for the whole array is the sum of those subtractions. Using the lower bound on both sides would count the partners that make the sum exactly the ceiling as fitting when they are one past it, or drop them when they fit, depending on which side the mistake is made.

## A last-at-most is an upper bound shifted by one

2070 asks for the best beauty at a price the customer can afford, which is the last price at or below the query. That is the upper bound for the query minus one: the upper bound is the first price above it, and one step back is the last price that fits.

The subtraction is safe because the upper bound can be zero, and then no price fits and the answer is nothing. That case is the empty prefix of the table, and it has to be handled by hand because index minus one is not a position.

![Diagram: the lower bound, the upper bound and the last-at-most](../diagrams/ex-bounds.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[A value and a sorted array] --> B[Lower bound: first index at or above]
    A --> C[Upper bound: first index above]
    C --> D[One step back is the last at or below]
    B --> E[Count of values too small]
    D --> F[Best entry that fits the query]
    C --> G[Count of values too big]
    E --> H[Partners between the two bounds]
    G --> H
```

</details>

## What it costs

Each bound is a halving of the bracket, so a pair count per element costs two halvings rather than one. Over the whole array that is the logarithm of the array per element, which is the same cost as one sort and cheaper than a nested scan.

## Where to read next

- [The row itself](../notes/22-exponential-search.md)
- [Why doubling finds the bound](../explanations/ex-bracket.md)
- [The practice route](../problem-sets/ex-practice.md)
- [Chapter 23](../README.md)
