# The three minimising tests side by side

## One search, three packings

The search in this row is always the same: find the smallest capacity whose test accepts it. What changes between the row's own problem and its two practice problems is what the test counts, and that count is where each problem's difficulty lives.

| Variant | The test counts | Order matters |
| --- | --- | --- |
| Pages | students needed | yes, runs |
| Bags | splits needed | no |
| Houses | houses reachable | neighbours |

## Pages: a count of runs

The books keep their order, so the test is a walk that fills each student until the next book overflows. The count it returns is the fewest students any allocation can use at that capacity, and the argument for that is the argument about cut points: the greedy pass cuts only where it must.

## Bags: a count of splits, item by item

The bags are independent. A bag of nine balls limited to three needs two cuts, and no other bag is affected, so the test sums the cuts over the bags and compares the total with the operations allowed. Nothing about order enters, and the test is a sum rather than a walk. The row's first practice problem answers three for a bag of nine with two operations, and two for the shelf two, four, eight, two with four operations.

## Houses: a count with a neighbour rule

The houses are in a row and the robber may not take two adjacent ones, so the test carries a state: take the first house within the capacity and skip the next. The greedy count is exact because taking the earlier of two adjacent eligible houses never costs a later one. The row's second practice problem answers five for the houses two, three, five, nine with two houses to rob, and two for two, seven, nine, three, one with two.

## What the three share

All three tests are monotone in the capacity, all three are linear in the input, and all three are written once and called by the search rather than restated at the answer. That is the transferable part: the packing is the problem, the halving walk is the same walk every time.

![Diagram: the three minimising tests side by side](../diagrams/amp-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Smallest capacity that passes] --> B[Pages: students needed]
    A --> C[Bags: splits needed]
    A --> D[Houses: reachable count]
    B --> E[Walk the runs]
    C --> F[Sum the cuts]
    D --> G[Skip the neighbour]
    E --> H[One search, three tests]
    F --> H
    G --> H
```

</details>

## Where to read next

- [The greedy count inside the search](../explanations/amp-greedy-test.md)
- [The ledger of cases](../worked-examples/amp-ledger.md)
- [The practice route](../problem-sets/amp-practice.md)
- [Binary search over a capacity with a greedy feasibility test](../../patterns/binary-search-greedy-feasibility.md)
- [Chapter 23](../README.md)
