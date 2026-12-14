# Two bounds, two counts

## The two counts

A sorted array has two boundaries at any value: the first index whose value is at least the value, and the first index whose value is above it. The first counts the values strictly below, the second counts the values at or below. The gap between them is how many copies of the value the array holds.

The row uses both, and the choice is not a matter of taste.

## Where the lower bound belongs

A cost that lifts values up to a level should not charge for the values already at the level. The count below the level is the lower bound, and the cost is the level times that count less their total. Values equal to the level contribute nothing either way, so a lower bound is the honest count.

## Where the upper bound belongs

A box of a given size covers every package at or below that size, including the ones exactly equal to it. The count of covered packages is therefore the upper bound, and the run covered by that box is the stretch from the previous count to this one. Using the lower bound here would drop the packages equal to the box size and leave them unplaced, which shows up as a supplier that cannot fit everything rather than as a wrong total.

## The walk on the third official example

Packages 3, 5, 8, 10, 11 and 12, and three suppliers. The third offers boxes of 10, 5 and 14, sorted to 5, 10 and 14.

| Box | Covers | Run priced | Waste |
| --- | --- | --- | --- |
| 5 | 2 | 3 and 5 | 2 |
| 10 | 4 | 8 and 10 | 2 |
| 14 | 6 | 11 and 12 | 5 |

The total is nine, which is the official output and the best of the three suppliers. The demo prints `q1889 third: 9`.

## Why the run and not each package

Pricing each package separately would need a lookup per package, and the walk would cost the logarithm of the range times the packages. Pricing a run at a time costs one subtraction per box size, so a supplier costs its boxes rather than its boxes times the packages. The prefix is what makes the run a subtraction.

## Where it goes wrong

- A lower bound where an upper bound belongs, which drops the packages equal to a box size and can turn a possible supplier into an impossible one.
- A run computed from the start of the array each time rather than from the previous count, which counts the same packages twice.
- A supplier skipped only when its largest box is too small, but not when the boxes together fail to cover the packages, which is the same check read once more at the end.
- A total kept in 32 bit arithmetic, which is right on the small examples and wrong when the waste passes two billion.

![Diagram: Two boundaries, two counts](../diagrams/rf-bounds.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[A value in the sorted array] --> B[Lower bound: first index at or above]
    A --> C[Upper bound: first index above]
    B --> D[Count of values strictly below]
    C --> E[Count of values at or below]
    D --> F[Price a level raised to]
    E --> G[Price a run of packages a box covers]
```

</details>

## Where to read next

- [The row itself](../notes/21-binary-search-plus-prefix-sum.md)
- [Why the prefix makes the test constant time](../explanations/rf-prefix.md)
- [Four ways to price a candidate](../comparisons/rf-forms.md)
- [The practice route](../problem-sets/rf-practice.md)
- [Chapter 23](../README.md)
