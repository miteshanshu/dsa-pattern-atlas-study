# Three shapes of one cut

## What stays and what changes

All three shapes cut something in two and search where the cut belongs. What separates them is what the cut is made in and what decides that the cut is right.

## The three differences

| Shape | Cut in | Test |
| --- | --- | --- |
| Median | two arrays | lower at most upper |
| Mountain | one array | slope turns |
| Pairs | one argument | value equals z |

The median row cuts both arrays at once and its test compares the values that touch the cut. The mountain row cuts one array at the peak, and its test compares neighbours, so the cut is right when the slope turns over. The pairs row cuts a function's second argument, and its test compares the value with the target. The answer each shape returns follows from its cut: the middle pair for the median, the peak and then a side for the mountain, and the pairs found for the function.



## What each cut costs

The median walk searches the shorter array, so its cost follows the smaller length. The mountain walk searches the peak and then one side, so its cost follows the whole length. The pairs walk repeats a search for each first argument, so its cost is the first range times the logarithm of the second.

None of the three reads every element, which is the point of the row: a sorted array or a monotone function tells you which half a cut belongs to without being walked.

![Diagram: three shapes of one cut](../diagrams/pt-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One cut, one test] --> B[Two arrays: the middle pair]
    B --> C[One array: the peak]
    C --> D[A function: the pairs]
    D --> E[Each test must be proved]
```

</details>

## Where to read next

- [Median of two sorted arrays](../notes/14-median-of-two-sorted-arrays.md)
- [Why the halves hold](../explanations/pt-halves.md)
- [The practice route](../problem-sets/pt-practice.md)
- [Chapter 23](../README.md)
