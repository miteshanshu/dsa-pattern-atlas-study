# A gap, a matching element and an inserted array are different results

[Searching chapter](../06-searching-algorithms/README.md) · [Repository](../README.md)

Several operations share binary-search syntax while answering different questions. I want the result contract before deciding which loop to use. An index alone does not tell me whether it points to a match, a gap, or a position in a newly sorted sequence.

![Diagram: A gap, a matching element and an inserted array are different results](diagrams/search-insert-gap-versus-mutation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["What does the caller need?"] --> B["Exact match: index or missing encoding"]
 B --> C["Before equals: first not-smaller gap"]
 C --> D["After equals: first greater gap"]
 D --> E["Checked ordering adds a linear scan"]
 E --> F["New inserted array adds linear copying"]
 F --> G["Do not hide coordinate or mutation changes"]
```

</details>

## Compare the work actually requested

| Operation | Output and cost |
| --- | --- |
| Exact binary search | A matching index or a missing marker/encoding. Duplicate choice may be unspecified. Logarithmic search. |
| Before-equals gap | First index with value at least target, including past-end. Logarithmic search. |
| After-equals gap | First index with value greater than target. Logarithmic search, different duplicate policy. |
| Checked gap | Verify selected ordering, then search. Linear overall. |
| Copy insertion | New array with one extra value. Linear copying and linear output storage. |
| Scan baseline | First not-smaller selected value. Constant auxiliary storage, linear worst-case reads. |

All search costs here assume a stable ordered int array with constant-time indexed access. The same source-level loop over a linked structure would need a separate access-cost analysis. Sortedness alone does not promise cheap middle access.

## Java binarySearch is not a general lower bound

The Java 17 Arrays documentation requires sorted input. A miss returns `-(insertionPoint) - 1`; decoding it with `-(result + 1)` produces the missing key's gap. The plus-one-before-negation form also handles the most negative int encoding arithmetically. A nonnegative result is a matching element, and the API does not promise which duplicate is found.

For distinct inputs, a hit or decoded miss can answer official 35. With duplicates, a hit in the middle of an equal block is not a before-equals gap. Walking left to repair it can take linear time. A dedicated lower-bound loop keeps logarithmic behavior even on an all-equal array.

The negative encoding separates an unsuccessful gap 0 from a successful element 0. Simply negating gap 0 would yield zero for both. The community example in the source ledger illustrates this, while the official Java API is the authority for the contract.

## Equality policy changes the promise

On `[2,4,4,8]`, lower bound of 4 is 1 and upper bound is 3. Either gap permits inserting another 4 without breaking numeric sortedness. Our API deliberately promises 1. A task with distinguishable records may care whether a new equal-key record goes before or after existing records. Do not erase that policy because an int-only output looks the same.

For absent 5, both policies return 3. That agreement on misses can hide a duplicate bug if tests only use missing targets. Test an all-equal range and an equal block at each edge too.

## Sorting is not an invisible repair

If the input is `[8,1,4]`, counting values smaller than 5 yields 2. That is the position of 5 in the sorted order `[1,4,8]`, not a gap that turns the original array into a sorted one. Sorting a copy changes coordinates and costs time and storage. Sorting in place also changes the caller's input. Neither is a silent part of Search Insert Position.

Likewise a locally sorted selected range does not certify the surrounding array. The fast range API trusts exactly its documented range. The checked range API validates exactly that range. The copy insertion helper assumes the whole array is ordered because it returns a whole-array ordered result.

## Flat arrays have a movement cost

A logarithmic position query does not make an insertion logarithmic. Copying creates an owned result and copies all original values. In-place insertion into a capacity-bearing array would shift a suffix and would need a logical-size/capacity contract that this helper does not have. Repeatedly building arrays can dominate the searches. Choose a different data structure only after checking whether the workload needs rank, order, duplicates, random access or a stable traversal.

The Python bisect reference makes the same distinction between logarithmic search and linear insertion. It is used as an independent API comparison, not as evidence that Java arrays grow automatically.

## A callback is not an array access

First Bad Version uses a one-based known-answer interval. The callback must be stable and monotone, and at least one bad version exists. Its cost is the number of calls times the cost of each call. Our adapter does not probe all versions to validate that premise. If each API call takes `C`, total search cost is `O(C log n)`, with constant local state. If the service changes during the query, a correct boundary loop cannot restore the missing premise.

Use the [gap trace](../worked-examples/search-insert-gap-trace.md) to check coordinates and [practice](../problem-sets/search-insert-practice.md) to test both concrete arrays and virtual versions. The distinction is worth stating before a code review, not after a duplicate-only failure.
