# Where the cut can start and stop

## The cut runs over the shorter array

The walk searches the cut in the shorter array, and that choice is not cosmetic. A cut in the longer array would need the shorter one to supply more than it holds for some cuts, so the range would contain cuts that cannot exist.

With the shorter array searched, the longer cut is the fixed half minus the shorter cut, and it stays inside its own array for every cut of the shorter one. That is the reason the method begins by swapping the arrays when the first is longer than the second.

## The sentinels at the edges

A cut of zero in an array means nothing is taken from it, so there is no lower value on that side. The code uses the smallest possible integer there, so the comparison against it passes without a branch.

A cut at the full length means everything is taken, so there is no upper value on that side, and the code uses the largest possible integer. Both sentinels are outside any value the arrays can hold, which is what makes them safe.

## The two failures and which way they move

A cut that is too far left has its lower value in the longer array larger than its upper value in the shorter one, and the correction is to move right, because taking more from the shorter array raises its upper value and lowers the longer array's lower value.

A cut that is too far right has the shorter array's lower value larger than the longer array's upper value, and the correction is to move left for the same reason in reverse. The two failures cannot both happen at once, which is what makes the search a single walk rather than a two-dimensional one.

## What the second problem does to the idea

The first practice problem splits at a peak rather than at a median: the cut there separates a rising side from a falling one, and the test compares neighbours rather than a lower value with an upper one. The second has no arrays at all and splits one argument of a function, searching the second argument for each first one.

![Diagram: where the cut can start and stop](../diagrams/pt-bounds.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Search the shorter array] --> B[Cut zero: no lower value]
    B --> C[Cut full: no upper value]
    C --> D[Sentinels cover both edges]
    D --> E[Too far left: move right]
    E --> F[Too far right: move left]
```

</details>

## Where to read next

- [Median of two sorted arrays](../notes/14-median-of-two-sorted-arrays.md)
- [Why the halves hold](pt-halves.md)
- [The practice route](../problem-sets/pt-practice.md)
- [Chapter 23](../README.md)
