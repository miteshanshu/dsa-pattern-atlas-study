[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Three readings of the same total

## One total, three readings

| Reading | Holds | Work |
| --- | --- | --- |
| two passes | two bounds per child | the children, twice |
| the second pass in place | one array | the children, twice |
| a search | a state per sweet count | the children, cubed |

All three give the same total on every array small enough for the search, and the row's tests compare them. They differ in what they keep and in what they can prove.

## The two passes

Two arrays, one from each side, then a maximum at every child. It is the reading to write when the answer has to explain itself, because the two bounds are the proof: each is a lower bound and the larger is achievable.

## The second pass in place

The same reading with one array. The right pass raises a child only when it is rated higher than its right neighbour and is not already larger, so the array ends up holding the maximum without a second array. It saves the space and loses the printed bounds.

## The search

It carries, for every child, the cheapest total ending with each possible sweet count, and it never assumes that two passes suffice. It costs the children cubed, so it is the check rather than the answer, and it is the only one of the three that would still be right if the rule changed.

## Where the practice problems sit

The two practice problems are one-sided versions of the same shape. A mountain array rises to a peak and falls again, so it needs a pass up and a pass down, and the failure of either alone is the failure the row's lesson shows. A wiggle subsequence counts the changes of direction in one pass, which is the row's idea of reading the run structure rather than the values.

Neither is a candy problem, and the row says so: the candy reading is here because its own problem already belongs to an earlier chapter, and the two practice problems are the same two-sided neighbour rule on other arrays.

![Diagram: Three readings and what each keeps](../diagrams/cdy-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Two passes with an array] --> B[The second pass in place]
  B[The second pass in place] --> C[A search over every assignment]
  C[A search over every assignment] --> D[All of them give the same total]
  D[All of them give the same total] --> E[They differ in space and in work]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/10-candy-distribution.md)
- [Why one pass cannot do it](../explanations/cdy-left-right.md)
- [Why the larger bound is the fewest](../explanations/cdy-bounds.md)
- [The ledger of this row](../worked-examples/cdy-ledger.md)
- [Two-Pass Greedy](../../patterns/two-pass-greedy.md)
