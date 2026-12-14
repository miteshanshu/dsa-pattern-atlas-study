# Book Allocation

## The idea

A shelf of books has to be spread over a fixed number of readers. Each reader takes a contiguous run of the shelf, no reader can be skipped, and the question asks for the smallest possible weight carried by the heaviest reader. Nothing is allocated to find that weight; a candidate limit is tested by handing books out in order, and the limit is what gets searched.

The test is a single scan. Start a reader, add books while the running total stays inside the limit, and open a new reader the moment the next book would overflow. The number of readers the scan needs is the least any allocation can use at that limit, because the order is fixed and the scan cuts only where it must. A limit is feasible when the scan needs no more readers than are available, and a smaller limit can never need fewer, so the feasible limits form a suffix and the answer is its first element.

## Why the scan is exact

An allocation is a set of cut points in the shelf. The scan cuts only where the next book would break the limit, so every other allocation that respects the limit cuts no earlier than the scan does at each step. Working from the left, replace the first allocation's cuts by the scan's cuts one at a time: each replacement moves a cut right, which can only shorten the run after it, so the allocation stays valid. After as many steps as there are cuts the allocation is the scan's, which means the scan needs no more readers than any valid allocation. The count it produces is therefore a decision and not an estimate.

## The two ends of the range

The floor is the heaviest single book, because no limit below it can hold that book at all, and the ceiling is the total of the shelf, because one reader can always take everything. Both come from one pass over the input. The floor is not zero here, unlike a search over distances: a book is indivisible, so a limit of zero has no allocation, and starting the range at zero would spend halvings on limits that cannot work.

The count the scan returns is also the row's cheapest check on the search: at the limit the search returns, the scan must need no more readers than are available, and one step below that limit it must need more. A limit that satisfies both is the boundary and nothing else is.

## The lesson

The demo spreads the books ten, twenty, thirty, forty, fifty over three readers and then over two. Three readers answer sixty, two readers answer ninety, and the scan at a limit of sixty needs three readers, which the demo prints. The two practice problems keep the same search and change the test. The first one caps the average of every prefix rather than packing runs, and the second one counts disjoint neighbouring pairs inside a gap; both answer the same question about the worst case.

## What it costs

One scan costs the length of the shelf, and the search runs a logarithmic number of scans, so the whole answer costs the length times the logarithm of the total. The scan holds two numbers, the running total and the reader count, and the totals are kept in a long because a shelf of a hundred thousand books of a million pages each overflows an int.

![Diagram: book allocation](../diagrams/06-book-allocation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Books, readers] --> B[Floor: heaviest book]
    B --> C[Ceiling: total pages]
    C --> D[Test the middle limit]
    D --> E[Scan counts readers]
    E --> F{Readers within budget?}
    F -->|yes| G[Keep it, search below]
    F -->|no| H[Search above]
    G --> I[Smallest limit that fits]
    H --> I
```

</details>

## Where to read next

- [Why the load scan is exact](../explanations/ba-load-pass.md)
- [Where the two ends of the range come from](../explanations/ba-bounds.md)
- [Three readings of one monotone test](../comparisons/ba-forms.md)
- [The ledger of cases](../worked-examples/ba-ledger.md)
- [The practice route](../problem-sets/ba-practice.md)
- [Binary search with a greedy feasibility test](../../patterns/binary-search-greedy-feasibility.md)
- [Chapter 23](../README.md)
