# The greedy count inside the search

## The test is a packing, not a comparison

Every row before this one tested a candidate with a comparison: is this entry at least the target, is this pile at most the limit. This row tests a candidate by doing the work. Given a page limit, the test walks the shelf and hands the books out, and the answer to the test is whether the number of students it needed fits inside the number allowed.

That difference is the whole technique. The search is the same halving walk as before, but the predicate it calls is a loop with a state, and every mistake in the state shows up as a capacity that is wrong by one item.

## The three cases the pass must handle

The first case is a book larger than the limit. No number of students can hold it, so the pass must report that the limit is impossible rather than count it. A pass that counts it opens a group, puts the book in, and returns a count that looks ordinary, and the search then accepts a limit that cannot work.

The second case is the first book. The count of students starts at one, because the first book opens the first student. Starting at zero makes every count one short, and the search then answers one book too small.

The third case is the book that opens a new student. The load of the new student is that book, not zero and not the old load. Resetting to zero forgets the book that caused the split; keeping the old load charges the same pages to two students.

## Why the greedy pass is the minimum

The students take the shelf in order, so an allocation is a set of cut points. The greedy pass cuts only where the next book would overflow the current student. Any allocation with fewer students would have to keep some book that the greedy pass moved to a new student inside its current student, and that book does not fit: the pass had already filled that student as far as it could go. So the greedy count is the smallest count any allocation can reach at that limit, and testing it is exact rather than a heuristic.

That argument depends on the order being fixed. If the books could be rearranged, the same greedy pass would still produce a valid allocation but no longer a minimal one, and the search over limits would return a number that no rearrangement can reach.

## The count at the answer and one below

The pass is also the row's cheapest check on the search itself. At the capacity the search returns, the count of students needed is at most the number allowed. At one page less it is more. Printing both is enough to see whether the search and the test agree, and it catches the off-by-one that the state cases above produce.

![Diagram: the greedy count inside the search](../diagrams/amp-greedy-test.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One capacity] --> B[Walk the books in order]
    B --> C[Add while it fits]
    C --> D[Open a student when it does not]
    D --> E[Count of students]
    E --> F{At most allowed?}
    F -->|yes| G[Capacity is feasible]
    F -->|no| H[Capacity is too small]
```

</details>

## Where to read next

- [Allocate minimum pages](../notes/04-allocate-minimum-pages.md)
- [Where the floor and ceiling come from](amp-range.md)
- [Binary search over a capacity with a greedy feasibility test](../../patterns/binary-search-greedy-feasibility.md)
- [Chapter 23](../README.md)
