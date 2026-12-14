# The ledger of cuts

## Walking the k-th of one and three with two

The first array is one and three, the second is two, and k is two. The walk searches the shorter array, which is two, so the first array is one and three after the swap and the second is two before it.

| Cut | Other cut | Move |
| --- | --- | --- |
| 0 | 2 | right |
| 1 | 1 | answer |

The first cut takes nothing from the shorter array and both elements from the longer one, so the lower part is one and three and the upper part is empty. Three is above two, so the cut is too far left and moves right.

The second cut takes the one element of the shorter array and one element of the longer one, so the lower part is two and one and the upper part is three. The lower value of the longer array is one, which is at most three, and the lower value of the shorter array is two, which is at most the largest possible integer. The cut is right, and the answer is the larger lower value, which is two.

## The two other k

At k of one the first cut is already right: the lower part is one alone, the upper part is two and three, and the answer is one.

At k of three the range narrows to a single cut, because the lower bound and the upper bound meet: the lower part is two and one and three, the upper part is empty, and the answer is three.

## The sentinel at the edge

The first cut asks for the lower value of the shorter array at a cut of zero. There is none, so the smallest possible integer stands in for it, and the comparison passes without a branch. That is why the walk reaches the ends of the range without a special case.

## The numbers the demo prints

The demo prints the k-th of one and three with two at two, one and three, the k-th of an empty array with one at one, the two table answers, and the three product answers. Every number in the table above is one of them.

![Diagram: the ledger of cuts](../diagrams/kt-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Shorter is one value] --> B[Cut zero from it]
    B --> C[Three above two]
    C --> D[Take one instead]
    D --> E[Answer two]
```

</details>

## Where to read next

- [Kth element of two sorted arrays](../notes/15-kth-element-of-two-sorted-arrays.md)
- [Where the cut can start and stop](../explanations/kt-bounds.md)
- [The practice route](../problem-sets/kt-practice.md)
- [Chapter 23](../README.md)
