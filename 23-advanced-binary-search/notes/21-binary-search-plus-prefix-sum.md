# Binary Search + Prefix Sum

## What the row asks

Every row in this chapter has priced a candidate with one pass. The pass was cheap because the input was a list and the count was a walk over it. This row prices a candidate with a range: the cost of a whole stretch of a sorted array, or the cost of moving every value to a common level.

Priced naively, that is a pass per candidate, and the walk multiplies the two. The row's tool is the prefix sum, which stores the total of every stretch that starts at the beginning, so the total of any stretch is one subtraction. With that table a candidate costs a lookup and an arithmetic step, and the halving stays cheap however wide the range is.

## Why the answer can be searched

Each of this row's questions moves in one direction as the candidate grows. A higher level costs more to reach. A larger box fits at least as many packages. A palindrome further from the median costs more. So the candidates split into a passing side and a failing side and the boundary is the answer, which is the same halving every row in this chapter uses.

## The prefix sum does two jobs

The first job is a total. The sum of the values from one index to another is the difference of two prefix entries, so a cost built from a stretch of the array is two lookups and a subtraction.

The second job is a count. The number of values below a candidate, or at or below it, is a boundary in the sorted array, found by a binary search of its own. The count and the total together give the cost of bringing a whole stretch to a level: the level times the count, less the total already there.

Those two together are why the candidate costs the logarithm of the array rather than a pass over it, and the outer halving therefore costs the logarithm of the range times the logarithm of the array.

## The three questions this buys

A level to raise to: the cost of lifting every value below a level up to it is the level times how many are below, less their total, and the largest level inside the budget is the answer.

A supplier of boxes: each box size covers a run of the sorted packages, so the waste of that run is the size times how many it covers, less their total, and the best supplier is the cheapest total.

A palindrome to move to: the cost of moving every value to a target is the target times how many are below it, less their total, plus the total above it, less the target times how many are above. The best palindrome is one of the two around the median, because the cost is convex in the target and a palindrome list is only sampled at its own values.

![Diagram: the prefix sum prices a candidate](../diagrams/21-binary-search-plus-prefix-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Candidate from the halving] --> B[Count below it by binary search]
    B --> C[Total below it from the prefix]
    C --> D[Cost is the candidate times the count less the total]
    D --> E{Inside the budget?}
    E -->|yes| F[Keep the upper half]
    E -->|no| G[Keep the lower half]
```

</details>

## What it costs

The sort and the prefix are one pass each, done once before the walk. A candidate costs the logarithm of the array for its boundary and a subtraction for its total, and the halving runs the logarithm of the range. The whole answer is therefore the sort plus the logarithm of the range times the logarithm of the array, which is small for a hundred thousand values.

## The two practice problems

1889 asks for the cheapest supplier of boxes: the packages are sorted once with a prefix, and for each box size the run it covers is found by an upper bound and priced from the prefix, so a supplier costs its boxes times a logarithm rather than its boxes times the packages.

2967 asks for the cheapest palindrome to move every value to: every palindrome is built once, the median is found, and the two palindromes around it are priced from the prefix, which is the range cost read in both directions.

The pair is one cost over a stretch of the array and one cost over the whole array to a target, so the row's tool is seen once as a packing and once as a move.

## Where to read next

- [Why the prefix makes the test constant time](../explanations/rf-prefix.md)
- [Two bounds, two counts](../explanations/rf-bounds.md)
- [Four ways to price a candidate](../comparisons/rf-forms.md)
- [The walk ledger](../worked-examples/rf-ledger.md)
- [The practice route](../problem-sets/rf-practice.md)
- [The guide](../../patterns/fast-range-feasibility.md)
- [Chapter 23](../README.md)
