# 1889. Minimum Space Wasted From Packaging

## The statement

Packages have sizes and suppliers offer boxes of several sizes with unlimited supply. A package fits a box when its size is at most the box's. One supplier is chosen and every package is placed, and the waste is the sum over packages of the box size less the package size. The answer is the smallest waste, or minus one when no supplier fits everything, taken modulo one billion and seven.

The official examples answer six for packages 2, 3 and 5 with suppliers 4 and 8 and 2 and 8; minus one when no box reaches 5; and nine for packages 3, 5, 8, 10, 11 and 12 with suppliers 12, 11 and 9, and 10, 5 and 14.

## Hints

Sort the packages once and build their prefix.

Sort one supplier's boxes and skip the supplier outright when its largest box is below the largest package.

Each box size covers a run of the sorted packages, found by an upper bound, and the waste of that run is the size times the run's length less the run's total.

## The solution

The packages are sorted once and their prefix is built once, and each supplier is priced from those two tables.

```java
int count = upperBound(sorted, size);
if (count == placed) {
    continue;
}
waste += (long) size * (count - placed);
waste -= prefix[count] - prefix[placed];
placed = count;
```

The upper bound is the count of packages at or below the box size, so the run is everything from the previous count to this one, and the supplier ends as soon as every package is placed.

```java
if (best == Long.MAX_VALUE) {
    return -1;
}
return (int) (best % MOD);
```

## Why the upper bound and not the lower

A box of size five holds a package of size five. The lower bound would count only the packages strictly below five and leave the ones equal to it for a later, larger box, which wastes more and can turn a possible supplier into an impossible one when no larger box exists.

## Why the modulo comes last

The waste is compared across suppliers in full, because the smallest waste is not the smallest remainder. Only the answer is reduced, and the comparison is done in longs because a supplier with a hundred thousand boxes of a hundred thousand over a hundred thousand packages reaches ten trillion.

## What it costs

The sort and the prefix are one pass each over the packages. A supplier costs the sort of its boxes plus one binary search per box, so the whole answer costs the packages' sort plus the boxes' sorts plus the boxes' logarithms.

![Diagram: one supplier priced from the prefix](../diagrams/rf-solution-1889.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Sort packages, build the prefix] --> B[Sort one supplier's boxes]
    B --> C{Largest box reaches the largest package?}
    C -->|no| D[Skip the supplier]
    C -->|yes| E[Upper bound per box size]
    E --> F[Price the run from the prefix]
    F --> G{Every package placed?}
    G -->|yes| H[Keep the cheapest total]
```

</details>

## Where to read next

- [The practice route](../problem-sets/rf-practice.md)
- [2967. Minimum Cost to Make Array Equalindromic](../solutions/minimum-cost-to-make-array-equalindromic-2967.md)
- [Two bounds, two counts](../explanations/rf-bounds.md)
- [The row itself](../notes/21-binary-search-plus-prefix-sum.md)
- [Chapter 23](../README.md)
