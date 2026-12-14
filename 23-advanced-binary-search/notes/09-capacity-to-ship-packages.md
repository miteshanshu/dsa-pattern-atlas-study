# Capacity to Ship Packages

## The idea

A conveyor belt carries packages that have to be shipped within a number of days, in the order they arrive. The ship has one fixed capacity, and each day it takes packages from the front of the belt until the next one would go over that capacity. The question asks for the smallest capacity that ships everything within the days available.

Nothing is shipped to find that capacity. A candidate capacity is tested by filling one day at a time and counting the days, and the capacity is what gets searched. A bigger capacity never needs more days, so the capacities that finish in time form a suffix of the range, and the answer is its first element.

## Why the count is exact

The fill has no choice in it. The order is fixed by the belt, and each day takes as much as it can from the front, so a single left-to-right pass produces the day count for a candidate capacity, and that count is a decision rather than an estimate.

Cutting as late as the capacity allows never needs more days than any other split. If some split ships everything in the days available, then rewriting it from the left into the greedy one moves packages earlier, never later, so it cannot need more days. That is why one pass can be compared with the days available and the comparison is exact.

## The two ends of the range

The floor is the heaviest single package. A package cannot be split across two days, so no capacity below the heaviest package can ship it at all. This is the same floor the packing rows use, and it is where this row differs from the rate row before it, where the floor was one because a pile could be eaten over several hours.

The ceiling is the total weight, which one day can always take. Days greater than the number of packages has no capacity at all, since every day must carry at least one package, and the row refuses that case before the search starts.

## The lesson

The demo ships the weights one to ten. At a capacity of fifteen the days carry fifteen, thirteen, eight, nine and ten, which is five days, and fifteen is the answer for five days. For four days the answer rises to seventeen. The two practice problems keep the search and change the test: one is the row's own problem with its official signature, the other sums capped battery minutes against a running time.

## What it costs

One fill costs the number of packages, and the search runs a logarithmic number of fills over the range from the heaviest package to the total, so the whole answer costs the number of packages times the logarithm of the total weight. The running total fits in an int at the sizes this problem allows, and the practice problem that counts minutes needs a long.

![Diagram: capacity to ship packages](../diagrams/09-capacity-to-ship-packages.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Weights, days] --> B[Floor: heaviest package]
    B --> C[Ceiling: total weight]
    C --> D[Test the middle capacity]
    D --> E[Fill the days in order]
    E --> F{Days within budget?}
    F -->|yes| G[Keep it, search below]
    F -->|no| H[Search above]
    G --> I[Smallest capacity that fits]
    H --> I
```

</details>

## Where to read next

- [Why the greedy fill is exact](../explanations/cap-days.md)
- [Where the two ends of the range come from](../explanations/cap-bounds.md)
- [Three readings of one monotone test](../comparisons/cap-forms.md)
- [The ledger of cases](../worked-examples/cap-ledger.md)
- [The practice route](../problem-sets/cap-practice.md)
- [Binary search with a greedy feasibility test](../../patterns/binary-search-greedy-feasibility.md)
- [Chapter 23](../README.md)
