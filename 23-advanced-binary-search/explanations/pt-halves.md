# Why the halves hold

## The promise a good cut keeps

A cut is good when two inequalities hold: the largest value below the cut in the first array is at most the smallest value above it in the second, and the same the other way round. Those two comparisons are the whole test.

They are enough because each array is sorted on its own. Every element below the cut in the first array is at most the largest one there, and that is at most the smallest one above the cut in the second array, which is at most every element above it. So one pair of comparisons covers every pair of elements across the cut.

## Why the count is fixed

The lower part has to hold half of the elements, so its size is fixed before the walk starts: the total plus one, halved, which gives the middle element for an odd total and the lower of the two middle ones for an even total.

Fixing the count is what turns two cuts into one number. Take a count from the shorter array and the longer array's count is the fixed half minus it, so the walk searches a single index rather than a pair.

## What the median is once the cut is good

For an odd total the median is the largest value in the lower part, because that part holds one more element than the upper one. For an even total it is the average of the largest lower value and the smallest upper value, and the average is taken in floating point so that two odd numbers do not lose their half.

The lower part is never empty in a way that breaks the read: a cut of zero leaves the other side's lower value as the largest lower value, and the sentinel makes that comparison harmless.

![Diagram: why the halves hold](../diagrams/pt-halves.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[A cut in each array] --> B[Lower part holds half]
    B --> C[Every lower at most every upper]
    C --> D[Two comparisons decide]
    D --> E[Odd: the largest lower]
    D --> F[Even: average of the pair]
```

</details>

## Where to read next

- [Median of two sorted arrays](../notes/14-median-of-two-sorted-arrays.md)
- [Where the cut can start and stop](pt-bounds.md)
- [The ledger of cuts](../worked-examples/pt-ledger.md)
- [Chapter 23](../README.md)
