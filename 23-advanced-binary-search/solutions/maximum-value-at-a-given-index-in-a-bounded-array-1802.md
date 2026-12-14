# 1802. Maximum Value at a Given Index in a Bounded Array

## The statement

A length, an index and a bound on the total. Build an array of that length from positive whole numbers whose neighbours never differ by more than one, keep its total within the bound, and make the value at the index as large as possible. Return that value. The official examples are a length of four with the middle index and a bound of six, which answers two, and a length of six with the second index and a bound of ten, which answers three.

## Hints

For a fixed value at the index, the cheapest array that obeys the rules falls away by one on each side and stops at one, so the smallest total the value allows is a formula rather than a walk. That total only rises with the value, so the largest value whose total fits is a search.

## The solution

Search the values from one up to the bound. Test a middle value by adding the value itself to two side sums, each a descending run that stops at one, move up when the total is within the bound and down when it is not, and stop on the largest value that fits.

A side sum is a full descending series when the side is short enough to run all the way down to one, and otherwise it is a partial series plus a run of ones. Both are computed in a long, because a bound near a thousand million and a side of a thousand million cells pass what an int holds.

## What it costs

One test costs constant time, because both side sums are closed forms, and the search runs a logarithmic number of tests over the range of values, so the whole answer costs the logarithm of the bound. The extra space is constant.

## Why the sides are independent

The neighbours differ by at most one, so the cheapest array around a fixed middle is forced: each side falls by exactly one until it reaches one and then stays there. The two sides never interact, because each is bounded by the same middle and by the edge of the array, so the smallest total is the middle plus two independent sums.

![Diagram: the bounded-array search](../diagrams/sp-solution-1802.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The value to test] --> B[Sum the left side]
    B --> C[Sum the right side]
    C --> D{Total within the bound?}
    D -->|yes| E[Search above]
    D -->|no| F[Search below]
    E --> G[The largest value]
    F --> G
```

</details>

## Where to read next

- [The practice route](../problem-sets/sp-practice.md)
- [410. Split Array Largest Sum](split-array-largest-sum-410.md)
- [Split array largest sum](../notes/10-split-array-largest-sum.md)
- [Chapter 23](../README.md)
