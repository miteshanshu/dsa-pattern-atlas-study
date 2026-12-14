# Binary search with a prefix sum

## What the guide covers

A halving needs a candidate priced once per probe. When the price is the cost of a stretch of a sorted array, or the cost of bringing a whole array to a level, a naive price is a pass over the array and the walk multiplies the two. A prefix sum turns that price into two lookups and a subtraction, and a binary search over the sorted array turns the count of values below a candidate into a logarithm. This guide is the pattern for both, and it is the one this chapter's prefix-sum row teaches.

## Recognition clues

- The question asks for a level, a size or a target, and the cost of a candidate is a sum over the values on one side of it.
- The cost of a candidate is a total of a contiguous stretch, or the total of everything below a level less what is already there.
- A candidate is compared with a budget rather than with an element.
- The array can be sorted without changing the answer, because the question is about values and not about order.
- The cost rises with the candidate, so the passing candidates form a prefix of the range.

## The three parts

The first part is the table. Build a prefix array one longer than the sorted input, where entry i holds the total of the first i values. The total of any stretch is then two entries and one subtraction.

The second part is the count. The number of values below a candidate, or at or below it, is a boundary found by a binary search over the sorted array: a lower bound counts the values strictly below, an upper bound counts the values at or below. That logarithm replaces a pass.

The third part is the price. A level costs the level times the count below it, less the total below it. A run of packages costs the box size times how many it covers, less their total. A target costs the target times the count below, less their total, plus the total above, less the target times the count above. All three are the same identity read with different signs.

## Two facts the walk depends on

The price must be monotone in the candidate, so the passing side is a prefix and the halving can keep one side. It is, in each of the three questions, because every term that grows with the candidate grows by a non-negative amount.

The price must be computed in the same arithmetic as the answer. A cost built from values up to a hundred million and a count up to a hundred thousand reaches a hundred trillion, which overflows a 32 bit total, so the table and the price are kept in 64 bit arithmetic.

## Where it goes wrong

- A prefix table that is one entry short, so the total of a stretch that ends at the last value reads the wrong entry.
- A lower bound used where an upper bound is needed, which drops the values equal to the candidate from the run they belong to.
- A price computed in 32 bit arithmetic, which is right on the small examples and wrong on the large ones.
- A range that starts above the smallest value, so a candidate that cannot be reached is never tested.
- A convex cost searched as though it were monotone, which is the one case where the boundary is not the answer: the palindrome question is convex in the target and is answered by the two candidates around the median instead.

## Template implementation

The implementation is [RangeFit](../23-advanced-binary-search/src/main/java/atlas/rangefit/RangeFit.java). It sorts once, builds the prefix once, and prices each candidate with a lower bound and two entries.

This exact standalone template matches the compiled row source. It relies on the input being non-null and the budget being non-negative, both refused rather than assumed.

```java
    static long[] prefix(int[] sorted) {
        int n = sorted.length;
        long[] sums = new long[n + 1];
        for (int i = 0; i < n; i++) {
            sums[i + 1] = sums[i] + sorted[i];
        }
        return sums;
    }
```

![Diagram: a candidate priced from a prefix sum](diagrams/fast-range-feasibility.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Sort once, build the prefix once] --> B[Candidate from the halving]
    B --> C[Binary search for the count below]
    C --> D[Two prefix entries give the total]
    D --> E[Price the candidate]
    E --> F{Inside the budget?}
    F -->|yes| G[Raise the low end]
    F -->|no| G2[Lower the high end]
```

</details>

## In this chapter

Row 23.21 is the row this guide belongs to. Its practice problems are 1889, which prices a run of packages for each box size, and 2967, which prices the move of every value to a palindrome around the median. The row's own lesson is a level raised to the highest point the budget allows.

## Where to read next

- [The row itself](../23-advanced-binary-search/notes/21-binary-search-plus-prefix-sum.md)
- [Why the prefix makes the test constant time](../23-advanced-binary-search/explanations/rf-prefix.md)
- [Two bounds, two counts](../23-advanced-binary-search/explanations/rf-bounds.md)
- [Chapter 23](../23-advanced-binary-search/README.md)
