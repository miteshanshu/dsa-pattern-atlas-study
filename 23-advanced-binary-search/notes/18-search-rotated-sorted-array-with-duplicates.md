# Search Rotated Sorted Array With Duplicates

## What the row asks

An array that was sorted and then cut in two places and rejoined the other way round is given, along with a target. The question asks whether the target is present, and the row allows the array to hold repeats.

A rotation keeps the values but destroys the one premise every plain binary search rests on: that the whole array rises. After a rotation the array holds two rising runs with a single seam, and the value at the seam is smaller than the value before it.

## A rotation breaks the premise, not the idea

The idea that survives is the halving. What has to be rebuilt is the reason a half can be discarded, and that reason is now local: at any midpoint, one of the two halves around it is a genuinely sorted run.

Compare the left end with the midpoint. If the left end is no greater than the midpoint, then everything from the left end to the midpoint rises, so the left half is sorted. If it is greater, then the seam is inside the left half, so the right half is the sorted one. There is only one seam, so exactly one of these holds.

## What the sorted half buys

Once a half is known to be sorted, its two ends give a range. If the target lies inside that range, the target can only be in that half, and the other half is discarded. If it lies outside, the sorted half cannot hold it, so the other half is kept. Either way one half goes and the interval strictly shrinks, which is the whole proof.

The comparison is against the sorted half's ends rather than the whole array's, and that is the only change from the plain search.

## What the repeats break

Duplicates cost the search its direction in one case. When the left end, the midpoint and the right end all hold the same value, neither comparison tells you which half is sorted: an array like one, three, one, one, one has equal ends and a rising left half, and an array like one, one, one, three, one has equal ends and a rising right half.

The only safe move is to trim one value from each end and test again. The interval still holds every candidate, because the trimmed values are equal to the midpoint value that has already been compared, but the interval may shrink by only two. On an array where every value is equal, the search becomes a scan and costs the length of the array.

So the row states its cost honestly: logarithmic on an array without repeats, linear in the worst case with them. That is the difference between this row and the distinct version of the same problem, which keeps the logarithm because its ends can never be equal without the midpoint being the answer.

## The answer

The row answers a yes or a no, and a position when the caller asks for one. Both readings keep the same halving; only what is returned changes.

## What the demo prints

The demo searches a rotation of four, five, six, seven, zero, one, two for zero, which answers yes, and for three, which answers no. It then searches one, three, one, one, one for three, which answers yes because the repeats hide the seam. It prints the answers of both practice problems as well, and the ledger walks each search step by step.

![Diagram: search a rotated sorted array with duplicates](../diagrams/18-search-rotated-sorted-array-with-duplicates.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Rotated sorted array] --> B[Two sorted runs, one seam]
    B --> C[Compare the midpoint with the left end]
    C --> D{Left half sorted?}
    D -->|yes| E[Use its range to decide]
    D -->|no| F[The right half is sorted]
    G[Repeats at both ends] --> H[Trim one from each end]
    H --> C
```

</details>

## Where to read next

- [Which half is sorted](../explanations/rs-halves.md)
- [What the repeats cost](../explanations/rs-repeats.md)
- [Three questions on one array](../comparisons/rs-forms.md)
- [The ledger of halves](../worked-examples/rs-ledger.md)
- [The practice route](../problem-sets/rs-practice.md)
- [Modify the discard proof, not just the pointer updates](../../patterns/modified-binary-search-first-last.md)
- [Chapter 23](../README.md)
