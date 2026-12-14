# What the repeats cost

## The case that has no direction

The halving relies on knowing which half is sorted. Two comparisons decide it: the left end against the midpoint, and the right end against the midpoint. When all three hold the same value, neither comparison says anything, because the array looks flat at both ends whatever the seam is doing inside.

Two arrays show why. One, three, one, one, one has equal ends and a rising left half. One, one, one, three, one has equal ends and a rising right half. The same evidence supports both, so no rule can choose the side from it.

## The only safe move

Trim one value from each end and test again. Both trimmed values equal the midpoint value, which has already been compared with the target and did not match, so removing them cannot remove the answer. The interval keeps every candidate, and it shrinks by two.

That is the whole repair, and it is honest about its cost: two positions per test rather than half the array.

## What it does to the cost

On an array without repeats the interval halves every test, so the search costs a logarithm. On an array of one value repeated, every test trims two positions and the search costs the length of the array. The worst case with repeats is therefore linear, and the row says so rather than claiming the logarithm it does not have.

This is exactly the difference from the distinct version of the same problem. There, equal ends cannot happen unless the midpoint is the answer, so the halving always works and the logarithm holds.

## The walk on the hidden seam

Take one, three, one, one, one and the target three. The interval is the whole array. The midpoint is index two, holding one, and the left end and right end also hold one, so the search trims both ends and the interval becomes indices one to three.

The midpoint is index two again, holding one. The left end is index one, holding three, and the right end is index three, holding one. The left end is greater than the midpoint, so the right half of the interval is sorted: indices two to three, holding one and one. Three is outside that range, so the interval becomes index one alone, and the value there is three, which answers yes.

Four tests for five values, where a distinct array of the same size would have taken three.

![Diagram: what the repeats cost](../diagrams/rs-repeats.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Left end, midpoint and right end equal] --> B[Neither half is known sorted]
    B --> C[Trim one value from each end]
    C --> D[Interval still holds every candidate]
    D --> E{Worst case?}
    E -->|all equal| F[Linear, one trim per test]
    E -->|distinct| G[Logarithmic as before]
```

</details>

## Where to read next

- [The row itself](../notes/18-search-rotated-sorted-array-with-duplicates.md)
- [Which half is sorted](rs-halves.md)
- [Three questions on one array](../comparisons/rs-forms.md)
- [Chapter 23](../README.md)
