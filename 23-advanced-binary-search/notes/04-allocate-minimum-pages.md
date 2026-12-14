# Allocate Minimum Pages

## The idea

A shelf of books has to be handed to a fixed number of students, each student takes a contiguous run of the shelf in its given order, and no student may take more pages than the limit. The question is the smallest limit that still lets every book be handed out. Nobody hands the books out to find that limit; the handing out is the test, and the limit is searched.

The search runs over capacities, not over positions. The smallest capacity worth testing is the largest single book, because no limit below it can hold that book at all. The largest is the total of the shelf, which one student can take whole. Between those two the test only ever improves: a limit that works still works when it is raised, because every group the greedy pass could fill at the smaller limit it can still fill at the larger one.

## Why the order matters

The greedy pass is exact here only because the students take the shelf in order. Walk the books once, add each to the current student while it fits, and open a new student when it does not. That pass uses the fewest students any allocation can use at that limit, since no book may be moved past a book that came before it and no student may be skipped. When the order is free instead of fixed, the same test is no longer exact, and the problem changes.

The demo hands the shelf twelve, thirty-four, sixty-seven, ninety to two students and then to three. Two students get a limit of one hundred and thirteen, and three students get ninety, which is the largest book and therefore the floor of the whole search.

## The range

Two ends of the range are fixed by the input rather than guessed. The floor is the largest book, because a limit below it cannot hold that book, and a limit equal to it is reachable only when each student takes one book. The ceiling is the total, which one student takes whole. When the number of students is smaller than one or larger than the number of books, no allocation exists and the answer is a refusal rather than a number, which is why the row's own class checks that case before it searches.

The count that the test returns is also the row's cheapest check on the search: at the answer, the count of students needed is at most the number allowed, and at one page less it is more. The demo prints that count at the answer, two students at a limit of one hundred and thirteen.

## The lesson

The shelf twelve, thirty-four, sixty-seven, ninety with two students answers one hundred and thirteen. With three students it answers ninety, and with one student it answers the total, two hundred and three. The same pass answers both practice problems: the bag of nine balls cut with two operations reaches a largest bag of three, and the shelf of houses two, three, five, nine with two houses to rob reaches a capability of five.

## What it costs

The test is one pass over the shelf, and the search runs it once per halving, so the whole answer costs the number of books times the logarithm of the total pages. The search holds two numbers and the test holds two, so memory is constant beyond the input. The total is summed in a long, because a shelf of a hundred thousand books at a million pages each overflows a 32-bit integer and a negative ceiling would make the search meaningless.

![Diagram: allocate minimum pages](../diagrams/04-allocate-minimum-pages.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Shelf of books, students allowed] --> B[Floor: largest book]
    B --> C[Ceiling: total pages]
    C --> D[Test the middle limit]
    D --> E[Greedy pass counts students]
    E --> F{Count at most allowed?}
    F -->|yes| G[Keep it, search below]
    F -->|no| H[Search above]
    G --> I[Smallest limit that works]
    H --> I
```

</details>

## Where to read next

- [The greedy count inside the search](../explanations/amp-greedy-test.md)
- [Where the floor and ceiling come from](../explanations/amp-range.md)
- [The two minimising readings side by side](../comparisons/amp-forms.md)
- [The ledger of cases](../worked-examples/amp-ledger.md)
- [The practice route](../problem-sets/amp-practice.md)
- [Binary search over a capacity with a greedy feasibility test](../../patterns/binary-search-greedy-feasibility.md)
- [Chapter 23](../README.md)
