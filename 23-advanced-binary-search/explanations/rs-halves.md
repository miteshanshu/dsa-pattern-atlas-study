# Which half is sorted

## The invariant

Every candidate position is inside the closed interval the search keeps. The midpoint is tested first, and a match answers at once. Every other test must keep the invariant and strictly shrink the interval.

## The two cases

Compare the value at the left end with the value at the midpoint. If the left end is no greater, the run from the left end to the midpoint rises, so the left half is sorted and its range is the two ends of that half. If the left end is greater, the seam sits inside the left half, so the right half, from the midpoint to the right end, is the sorted one.

Only one seam exists in a rotation, and the midpoint splits the array into two pieces, so at most one of them can contain it. That is why exactly one half is always sorted.

## The discard

With a sorted half in hand, the range test decides. If the target is inside that half's range, the target cannot be in the other half, because the other half is the rotated piece and the sorted piece's range covers the values it can hold only if the target is between its ends. If the target is outside that range, the sorted half cannot hold it at all. So one half is discarded and the interval shrinks.

## The walk on a distinct rotation

Take four, five, six, seven, zero, one, two and the target zero. The interval is the whole array, so the midpoint is index three, holding seven. The left end is four, which is no greater than seven, so the left half is sorted and its range is four to seven. Zero is outside that range, so the left half goes and the interval becomes indices four to six.

The midpoint is index five, holding one. The left end is zero, no greater than one, so the left half of this interval is sorted with the range zero to one. Zero is inside it, so the search keeps that side, and the next midpoint is index four, holding zero, which answers.

## The walk on an absent target

The same array with the target three. The first test keeps the right half as before, because three is outside four to seven. The midpoint is one, the left end of the interval is zero, and the range zero to one does not hold three, so the interval becomes the empty piece between and the search answers that three is not there.

![Diagram: which half is sorted](../diagrams/rs-halves.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Every candidate inside the interval] --> B[Midpoint equals the target?]
    B -->|yes| C[Answer]
    B -->|no| D[Compare the left end with the midpoint]
    D --> E{Left end no greater?}
    E -->|yes| F[Left half sorted, test its range]
    E -->|no| G[Right half sorted, test its range]
    F --> H[Keep the half that can hold it]
    G --> H
```

</details>

## Where to read next

- [The row itself](../notes/18-search-rotated-sorted-array-with-duplicates.md)
- [What the repeats cost](rs-repeats.md)
- [The ledger of halves](../worked-examples/rs-ledger.md)
- [Chapter 23](../README.md)
