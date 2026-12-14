# The practice route

## What the pair is for

The row's price is a range read from a prefix. A range can be a stretch of the array, or the whole array measured from a target, and the pair takes one of each so the same table is seen in both directions.

## 1889. Minimum Space Wasted From Packaging

Packages have sizes, a supplier offers boxes of several sizes with unlimited supply, and one package goes in one box of at least its size. The waste of a box is its size less the package. One supplier must be chosen, and the answer is that supplier's smallest total waste, or minus one when no supplier fits every package.

The price of a box size is the run of sorted packages it covers, found by an upper bound, times the size less the total of that run. The supplier is priced box by box, and the cheapest supplier wins.

## 2967. Minimum Cost to Make Array Equalindromic

Every value must become the same positive palindrome, and an operation moves a value by one. The answer is the smallest number of operations.

The cost of a target is the total below it less the target times the count below, plus the target times the count above less the total above. The cost is convex in the target, so the best palindrome is one of the two around the median, and the palindromes themselves are built once rather than searched for.

## Why these two and not the obvious pair

The obvious pair is two packing problems with prefix sums, which this chapter already carries in rows 23.04, 23.06, 23.07, 23.10 and 23.20. A second packing would teach the row's table and repeat the price.

1889 and 2967 are the two free problems whose price is genuinely a range read from a table: one prices a stretch per box, the other prices the whole array from a target in both directions. 2234, which raises a prefix of a garden to a common height and takes the beauty of the rest, and 2009, which makes an array continuous by a window, were both read, both free and both new, and both were held back: 2234 is the row's own lesson with a second term, and 2009 prices a window rather than a range from a prefix.

![Diagram: One table, two directions](../diagrams/rf-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The prefix over sorted values] --> B[1889: a run per box size]
    A --> C[2967: the whole array from a target]
    B --> D[Upper bound, price the run]
    C --> E[Lower bound, price both sides]
    D --> F[The cheapest supplier]
    E --> G[The cheapest palindrome near the median]
```

</details>

## Where to read next

- [The row itself](../notes/21-binary-search-plus-prefix-sum.md)
- [1889. Minimum Space Wasted From Packaging](../solutions/minimum-space-wasted-from-packaging-1889.md)
- [2967. Minimum Cost to Make Array Equalindromic](../solutions/minimum-cost-to-make-array-equalindromic-2967.md)
- [Four ways to price a candidate](../comparisons/rf-forms.md)
- [Chapter 23](../README.md)
