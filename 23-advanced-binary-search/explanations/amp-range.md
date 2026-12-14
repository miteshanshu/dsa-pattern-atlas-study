# Where the floor and ceiling come from

## Two ends fixed by the input

A search over capacities needs a range, and the range is not guessed. The floor is the largest single item, because a capacity below it cannot hold that item and no arrangement fixes that. The ceiling is the total of everything, because one group can always take the whole list. Both ends are read from the input in one pass, which is the only pass the search makes outside its own loop.

Starting the floor at zero or at one instead is the most common version of this mistake. It still returns the right answer on the examples, because the search walks up to the largest item anyway, but it makes the search ask about capacities that are impossible by construction, and every one of those calls has to be refused rather than counted. On a shelf with a single enormous book the wasted half of the search is most of the search.

## Why the ceiling is the total, in a wide type

The total is the answer for a single student, so it is always feasible and always an upper bound. Summing it in a 32-bit integer is the trap: a hundred thousand books of a million pages each is a hundred thousand million pages, which does not fit, and the wrapped negative total makes the search compare against a ceiling that is below its floor. The row sums in a long and compares in a long for exactly that reason.

## What the count of groups has to satisfy

The question is whether the books fit in at most the number of students allowed, not exactly that number. A capacity large enough for one student also fits two, because a student may take fewer pages than the limit and a student may take nothing beyond the last book. Testing for an exact count instead of an at-most count makes the predicate non-monotone: a larger capacity can reduce the count below the allowed number, the test then answers no, and the search loses its guarantee.

Two counts have no allocation at all. Fewer than one student cannot take the shelf, and more students than books leaves a student with nothing to take, which the statement does not allow. Both are refused before the search rather than handled inside it, so the loop only ever runs over ranges where an answer exists.

![Diagram: where the floor and ceiling come from](../diagrams/amp-range.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Books, students allowed] --> B[Floor: largest book]
    A --> C[Ceiling: total pages]
    B --> D[Search the middle]
    C --> D
    D --> E{Count at most allowed?}
    E -->|yes| F[Move the ceiling down]
    E -->|no| G[Move the floor up]
    F --> H[Floor meets ceiling]
    G --> H
```

</details>

## Where to read next

- [The greedy count inside the search](amp-greedy-test.md)
- [Allocate minimum pages](../notes/04-allocate-minimum-pages.md)
- [Binary search over a capacity with a greedy feasibility test](../../patterns/binary-search-greedy-feasibility.md)
- [Chapter 23](../README.md)
