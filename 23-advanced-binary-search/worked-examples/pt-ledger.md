# The ledger of cuts

## Walking the median of one, two and three, four

The first array is one and two, the second is three and four, and the lower part has to hold two elements. The walk searches the cut in the first array, which is the shorter one, from zero to two.

| Cut first | Cut second | Move |
| --- | --- | --- |
| 1 | 1 | right |
| 2 | 0 | answer |

The first cut takes one element from the first array and one from the second, so the lower part is one and three while the upper part is two and four. Three is above two, so the cut is too far left and moves right.

The second cut takes both elements from the first array and none from the second, so the lower part is one and two and the upper part is three and four. Every lower value is at most every upper value, and the total is even, so the median is the average of two and three, which is two and a half.

## The sentinel at the edge

The second cut asks for the lower value of the second array at a cut of zero. There is none, so the sentinel stands in for it, and the comparison passes without a branch. That is why the walk can reach the ends of the range without a special case.

## The numbers the demo prints

The demo prints the median of one and three with two, the median of one and two with three and four, the median of an empty array with one, the three official answers of the mountain problem and the pair count and first pair of the pairs problem. Every number in the table above is one of them.

![Diagram: the ledger of cuts](../diagrams/pt-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Cut one and one] --> B[Lower one and three]
    B --> C[Three above two: move right]
    C --> D[Cut two and zero]
    D --> E[Lower one and two]
    E --> F[Answer two and a half]
```

</details>

## Where to read next

- [Median of two sorted arrays](../notes/14-median-of-two-sorted-arrays.md)
- [Where the cut can start and stop](../explanations/pt-bounds.md)
- [The practice route](../problem-sets/pt-practice.md)
- [Chapter 23](../README.md)
