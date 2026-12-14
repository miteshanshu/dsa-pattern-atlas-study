# Four ways to find a bound

## What is being compared

Every row in this chapter finds a boundary by halving. What differs is where the range comes from and what a probe costs. This page sets the four ways to find a bound side by side, because the row's way is the only one that starts without a range.

| Form | Range | Cost | Row |
| --- | --- | --- | --- |
| Scan | Whole array | One read per item | 23.02 |
| Halving with a known range | Given ends | One read per halving | 23.04 |
| Doubling, then halving | Found by the walk | Twice a logarithm | 23.22 |
| Table built once, then a bound | Given ends | A logarithm per query | 23.21 |

## The scan

A scan reads every item once and keeps the first one that fits. It needs nothing but order, and it costs the length of the array. It is the baseline the other three are measured against, and it is the right choice when the array is short or read once.

## The halving with a known range

A halving needs both ends before it starts. When the question hands them over, which is what a budget, a capacity or a value does, the walk costs one read per halving and nothing has to be found first. Most of this chapter is this form.

## The doubling, then halving

When no ceiling is given, the ceiling is found by doubling a probe until it passes, and the halving then works inside that bracket. The cost is twice a logarithm: one logarithm to find the bracket and one to close it.

The form is what makes an array of unknown length searchable at all. It also pays when the answer sits near the front: a target at index eight is found in a handful of probes where a halving over a guessed ceiling of a million would cost twenty.

## The table built once

A prefix sum, a running maximum or a sorted copy turns a repeated question into a lookup, and the lookup is a bound search on the table. The table costs one pass, and each query then costs a logarithm, so a thousand queries on one array pay for the table once.

This is the form the previous row taught, and the two practice problems of this row use it: 2563 builds the sorted copy and then counts with two bounds per element, and 2070 builds the running maximum and then answers each query with one bound.

![Diagram: four ways to find a bound](../diagrams/ex-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[A boundary to find] --> B{Range given?}
    B -->|no, and the source is indexed| C[Double a probe, then halve the bracket]
    B -->|yes| D{Asked once or many times?}
    D -->|once| E[Halve inside the given range]
    D -->|many times| F[Build a table, then halve per query]
    B -->|no, and the source is read once| G[Scan and keep the first that fits]
    C --> H[Twice a logarithm]
    E --> I[One logarithm]
    F --> J[A pass and a logarithm per query]
    G --> K[The length of the array]
```

</details>

## What the comparison is for

The four forms are the same idea with different starting points, and the choice between them is made by what the question supplies. A given range rules the doubling out; an unknown length rules the plain halving out; a single query rules the table out; and a source that cannot be indexed twice rules all but the scan out.

## Where to read next

- [The row itself](../notes/22-exponential-search.md)
- [Why doubling finds the bound](../explanations/ex-bracket.md)
- [The practice route](../problem-sets/ex-practice.md)
- [Chapter 23](../README.md)
