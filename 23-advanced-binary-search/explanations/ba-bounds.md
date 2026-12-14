# Where the two ends of the range come from

## The floor is the heaviest book

The search needs a range, and the range has to hold the answer. A book cannot be split, so any limit below the heaviest book leaves that book with no reader that can hold it, and no allocation exists. The heaviest book is therefore the smallest limit worth testing, and it is found in the same pass that sums the shelf.

This is the one place where the load reading differs from a search over distances. A distance can be zero and still mean something, because a distance of zero only asks that positions can hold items. A limit of zero asks a reader to hold a book of positive weight, which is impossible, so the range starts at the heaviest book rather than at zero. Starting lower is not wrong, only wasteful: the search would spend halvings proving what the floor already says.

## The ceiling is the total

One reader can always take the whole shelf, so the total is feasible and no limit above it needs testing. The total is summed in a long, because a shelf of a hundred thousand books of a million pages each overflows a 32-bit integer, and a negative ceiling would sit below the floor and break the search before it starts.

## Why the test is "at most"

The question is whether the shelf fits into the readers available, not whether it fills them exactly. A limit large enough for one reader also fits two, three or any larger number, so the feasible limits form a suffix with no gaps in it. That is what makes the halving walk valid, and it is also why an exact-count test would be wrong: it would reject limits that are perfectly usable and the suffix would break into pieces.

## Impossible requests

Fewer than one reader, or more readers than books, has no allocation at all, because a reader with no book is not an allocation of the shelf and a reader cannot be split. The row's class refuses those requests before the search rather than handling them inside it, so the search only ever runs on a range where an answer exists.

![Diagram: the bounds of the range](../diagrams/ba-bounds.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Where the range starts] --> B[Floor: the heaviest book]
    A --> C[Ceiling: the total]
    B --> D[Below the floor nothing fits]
    C --> E[One reader takes everything]
    D --> F[Search the space between]
    E --> F
    F --> G[Smallest feasible limit]
```

</details>

## Where to read next

- [Book allocation](../notes/06-book-allocation.md)
- [Why the load scan is exact](../explanations/ba-load-pass.md)
- [The ledger of cases](../worked-examples/ba-ledger.md)
- [Binary search with a greedy feasibility test](../../patterns/binary-search-greedy-feasibility.md)
- [Chapter 23](../README.md)
