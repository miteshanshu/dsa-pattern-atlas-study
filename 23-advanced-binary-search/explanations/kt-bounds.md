# Where the cut can start and stop

## The range of the searched cut

The searched cut runs over the shorter array, but not always from its first element to its last. Two bounds narrow it.

The lower bound is k minus the length of the other array, or zero when that is negative: if the cut of the shorter array is too small, the other array would have to give more elements than it holds. The upper bound is k, or the shorter array's length when k is larger: the cut can never take more than k elements, because the lower part only holds k.

Without those two bounds the walk still works, but it tests cuts that cannot exist and reads a second cut outside its array. The bounds are what make the sentinels the only special case left.

## The sentinels at the edges

A cut of zero takes nothing from an array, so there is no lower value on that side. The code uses the smallest possible integer there, so the comparison against it passes without a branch.

A cut at the full length leaves no upper value on that side, so the largest possible integer stands in. Both sentinels are outside any value the arrays can hold, which is what makes them safe, and together they let the range reach both of its ends without a special case.

## When k is outside the arrays

A k below one, or above the total length, has no answer. The method refuses it before the walk rather than returning a value that would look like a result.

That refusal matters in practice: a caller who asks for the k-th of two arrays of total length n with k above n has made an arithmetic mistake, and an exception names it where a wrong number would hide it.

## What the second problem does to the idea

The first practice problem keeps the search over a value rather than a cut: a candidate number is tested by counting how many cells of a multiplication table are at or below it, and the count is monotone in the candidate.

The second keeps the counting test but the counted objects are products, some negative, so the count needs two pointers per element and the candidate range runs from minus ten to the tenth to plus ten to the tenth.

![Diagram: where the cut can start and stop](../diagrams/kt-bounds.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Cut from the shorter] --> B[Starts at k minus m]
    B --> C[Ends at k]
    C --> D[Zero takes nothing]
    D --> E[Full takes everything]
    E --> F[Sentinels cover both edges]
    F --> G[k outside is refused]
```

</details>

## Where to read next

- [Kth element of two sorted arrays](../notes/15-kth-element-of-two-sorted-arrays.md)
- [The cut that decides the other cut](../explanations/kt-halves.md)
- [The practice route](../problem-sets/kt-practice.md)
- [Chapter 23](../README.md)
