# Split Array Largest Sum

## The idea

An array has to be cut into a fixed number of contiguous pieces, in its given order, and each piece costs its own sum. The question asks for the cut whose largest piece is as small as possible.

Nothing is cut to find that largest sum. A candidate limit is tested by walking the array once and counting the pieces a cut needs so that no piece sums past the limit, and the limit is what gets searched. A bigger limit never needs more pieces, so the limits that fit within the number of pieces form a suffix of the range, and the answer is its first element.

## Why the count is exact

The array keeps its order, so a piece can only be a run of consecutive elements. Filling each piece as far as the limit allows pushes every later element as early as it can go, so no other cut into the same number of pieces has a smaller largest sum: any cut that respects the limit can be rewritten from the left into the greedy one without opening an extra piece.

That is why one pass can be compared with the number of pieces and the comparison is exact. It is the fewest pieces any cut needs at that limit, not an estimate that happens to be close.

## At most, and exactly

The pass counts the pieces a cut needs and compares that with the number of pieces allowed, so the test answers for at most that many pieces. That is enough for the exact question as well: if a cut uses fewer pieces than allowed, splitting any piece further cannot raise the largest sum, and there are enough elements to reach the number asked for. So a limit that passes with fewer pieces also has a cut with exactly the number required.

## The two ends of the range

The floor is the largest single element. An element cannot be split between two pieces, so no limit below it can place that element at all. The ceiling is the total sum, which one piece can always take.

More pieces than elements has no cut at all, and the row refuses that case before the search starts.

## The lesson

The demo cuts the array seven, two, five, ten and eight. At a limit of eighteen the pieces carry fourteen and eighteen, which is two pieces, and eighteen is the answer for two pieces. For three pieces the answer falls to fourteen. The two practice problems keep the search and change the test: one is the row's own problem with its official signature, the other builds an array whose total is bounded and asks how large its middle can be.

## What it costs

One pass costs the length of the array, and the search runs a logarithmic number of passes over the range from the largest element to the total, so the whole answer costs the length times the logarithm of the total sum. The running total is kept in a long, because a thousand elements near a million each pass what an int holds.

![Diagram: split array largest sum](../diagrams/10-split-array-largest-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Array, pieces] --> B[Floor: largest element]
    B --> C[Ceiling: total sum]
    C --> D[Test the middle limit]
    D --> E[Count the pieces in order]
    E --> F{Pieces within budget?}
    F -->|yes| G[Keep it, search below]
    F -->|no| H[Search above]
    G --> I[Smallest largest sum]
    H --> I
```

</details>

## Where to read next

- [Why the piece count is exact](../explanations/sp-pieces.md)
- [Where the two ends of the range come from](../explanations/sp-bounds.md)
- [Three readings of one monotone test](../comparisons/sp-forms.md)
- [The ledger of cases](../worked-examples/sp-ledger.md)
- [The practice route](../problem-sets/sp-practice.md)
- [Binary search with a greedy feasibility test](../../patterns/binary-search-greedy-feasibility.md)
- [Chapter 23](../README.md)
