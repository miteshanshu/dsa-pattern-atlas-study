# Three readings of one monotone test

## One test, three readings

Every row of this chapter searches a range of numbers and decides each candidate with a monotone test. What changes is which side of the boundary the answer sits on and what the test has to do. This row is the minimise-the-maximum reading: the candidate is a ceiling on the worst load, the test asks whether the ceiling can be met, and the answer is the smallest ceiling that can.

The table puts the three readings side by side. Each row names the reading, the test that decides one candidate, and the side of the boundary the answer sits on.

| Reading | The test | The answer |
| --- | --- | --- |
| Minimise the maximum | Can the work be packed inside the limit? | Smallest limit that packs |
| Maximise the minimum | Can the gap be kept for every pair? | Largest gap that fits |
| Boundary search | Does this position satisfy the condition? | The first or last position |

## What the first two share

Both are searches over a quantity that is not an index into the input. A distance is not a position and a load is not a book, so the range comes from the data: from the spread of the positions in one case, from the heaviest item and the total in the other. Both tests are greedy passes over the sorted or given order, and both are exact only because an exchange argument shows the greedy choice never costs anything later.

## Where they part

The feasible candidates sit on opposite sides. A distance that can be guaranteed stays guaranteed when it is made smaller, so the feasible distances form a prefix and the answer is the largest of them. A load limit that can be met stays meetable when it is made larger, so the feasible limits form a suffix and the answer is the smallest of them. Getting that direction backwards gives a search that converges on a number near the right one and fails the boundary check, which is why every row in this chapter prints the count at the answer as its own check.

## Where the third one fits

A boundary search is the same machinery with the candidate being a position in the array rather than a quantity derived from it. The test there is a comparison, so the range is the array's indices and the answer is an index. The three readings are one technique with three different tests, and a row that mixes them up usually has the direction of monotonicity wrong rather than the halving wrong.

![Diagram: three readings](../diagrams/ba-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One monotone test] --> B[Which way is easier?]
    B --> C[Easier when smaller]
    C --> D[Keep the smallest that works]
    B --> E[Easier when larger]
    E --> F[Keep the largest that works]
    F --> G[Same halving walk]
```

</details>

## Where to read next

- [Book allocation](../notes/06-book-allocation.md)
- [Maximise the smallest gap between chosen items](../../patterns/maximise-minimum-gap.md)
- [Binary search with a greedy feasibility test](../../patterns/binary-search-greedy-feasibility.md)
- [The practice route](../problem-sets/ba-practice.md)
- [Chapter 23](../README.md)
