# Three shapes of one count

## One search, three objects

This row's search is the same in all three of its problems: a candidate is tested by a count, the count never falls as the candidate rises, and the smallest candidate whose count reaches a number is the answer. What changes is the object the count runs over, and that change is the whole of each problem.

| Shape | Counted | Test |
| --- | --- | --- |
| Matrix | values at most x | staircase |
| Subarrays | window sums at most x | one window pass |
| Grid | cells safe enough | walk to corner |

## The matrix count

The matrix counts values, and the staircase makes one comparison discard a whole column or a whole row, so the test costs the height plus the width. The answer is the smallest candidate whose count reaches k, and because the count only moves at a value, that candidate is a value of the matrix.

## The subarray count

The subarray problem counts window sums rather than values, and there the values are all positive, so a window that is too large can be shrunk from its left end and never grows back. The count is the number of windows at or below the candidate, and the same window pass also sums them, which is what lets the problem ask for a sum of a range of the sorted sums rather than one value.

Two searches are needed, not one: the sum of the smallest right sums minus the sum of the smallest left minus one sums is the range the problem asks for, and the arithmetic is done modulo the statement's own modulus.

## The reachability count

The grid problem does not count at all: its test asks whether the far corner can be reached through cells that are safe enough, and the answer is the largest candidate that still reaches. The count has become a walk, and the walk is the test.

That shape is a contrast rather than a new count, and it is the same contrast the chapter used at row 23.11 with 1631, where the test was a walk to the far corner within a candidate effort. Repeating it across rows is deliberate: two counting problems inside one row would be a near-duplicate, while one count and one walk give the reader both readings of the same search.

![Diagram: Three shapes of one count](../diagrams/km-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One search] --> B[Matrix: count values]
    A --> C[Subarrays: count windows]
    A --> D[Grid: walk to the corner]
    B --> E[Staircase]
    C --> F[Window over sums]
    D --> G[Reachability]
```

</details>

## Where to read next

- [Kth smallest in a sorted matrix](../notes/16-kth-smallest-in-sorted-matrix.md)
- [The staircase count](../explanations/km-walk.md)
- [1508. Range Sum of Sorted Subarray Sums](../solutions/range-sum-of-sorted-subarray-sums-1508.md)
- [2812. Find the Safest Path in a Grid](../solutions/find-the-safest-path-in-a-grid-2812.md)
- [Chapter 23](../README.md)
