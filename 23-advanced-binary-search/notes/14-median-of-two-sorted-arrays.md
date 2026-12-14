# Median of Two Sorted Arrays

## The idea

Two sorted arrays and one question: the median of everything they hold together. Merging them answers it in one pass, but the row asks for something better, so the merge is replaced by a cut.

The cut splits both arrays into a lower part and an upper part. If every element of the lower part is at most every element of the upper part, and the lower part holds exactly half of the elements, then the median is read straight off the two values that touch the cut: the largest lower value for an odd total, and the average of the largest lower and the smallest upper for an even one.

## Why a cut can be searched

Only one number describes a cut: how many elements are taken from the shorter array. Everything else follows, because the lower part has to hold a fixed count, so the number taken from the longer array is that count minus the number taken from the shorter one.

That single number is what the walk searches. A cut is good when the largest lower value is at most the smallest upper value on both sides. Moving the cut to the right raises the values taken from the shorter array and lowers the ones taken from the longer, so a cut that is too far left is corrected by moving right and one too far right is corrected by moving left. The walk therefore has a predicate that turns over once.

## The two ends of the range

The cut in the shorter array runs from zero, where nothing is taken from it, to its whole length, where all of it is taken. The cut in the longer array follows, and it is always inside its own array because the lower part holds half of the total and the shorter array cannot supply more than half of a total it is the smaller half of.

The two edges are read with sentinels. A cut of zero has no lower value on that side, so the sentinel is smaller than any element, and a cut at the full length has no upper value, so the sentinel is larger than any element. Without them the first and last cuts would need their own branches.

## The lesson

The demo takes the median of one and three with two, which is two, and of one and two with three and four, which is two and a half. The single-element case prints one. The two practice problems move the same walk to other shapes: one searches the peak of a mountain and then one side of it, and the other searches one argument of a function that rises in both.

## What it costs

Each test of a cut reads four values, so it costs a constant, and the walk runs a logarithmic number of tests over the shorter array, so the whole answer costs the logarithm of the shorter length. That is why the walk always runs over the shorter array: the count of tests follows the smaller of the two lengths, and the sentinels stay inside an int.

![Diagram: median of two sorted arrays](../diagrams/14-median-of-two-sorted-arrays.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Two sorted arrays] --> B[Cut the shorter one]
    B --> C[The longer cut follows]
    C --> D[Read four values at the cut]
    D --> E{Lower at most upper?}
    E -->|yes| F[Read the median]
    E -->|too far left| G[Move the cut right]
    E -->|too far right| H[Move the cut left]
```

</details>

## Where to read next

- [Why the halves hold](../explanations/pt-halves.md)
- [Where the cut can start and stop](../explanations/pt-bounds.md)
- [Three shapes of one cut](../comparisons/pt-forms.md)
- [The ledger of cuts](../worked-examples/pt-ledger.md)
- [The practice route](../problem-sets/pt-practice.md)
- [Binary search on a partition](../../patterns/partition-based-binary-search.md)
- [Chapter 23](../README.md)
