# Kth Element of Two Sorted Arrays

## What the row asks

Two sorted arrays are given, and a number k, and the question asks for the k-th smallest value of both arrays together, counting from one. Neither array is long enough to hold the answer on its own, and the answer is not a position in either array: it is one value of the merged order.

The row's answer is a cut. Instead of searching for a value, the walk chooses how many elements to take from one array and lets that choice decide the other.

## The cut

The lower part of the merged order has to hold exactly k elements. So if the first array gives i of them, the second gives k minus i, and the two numbers are not independent: one choice writes both.

That is why the walk runs over the shorter array. A cut of the longer array can ask the shorter one for more elements than it holds, so the search would carry candidates that cannot exist; with the shorter array searched, the other cut always lands inside its own array.

## The test

The cut is right when the largest of the lower part is at most the smallest of the upper part, on both sides. The four values at a cut are the last taken and the first left behind in each array.

Only one of the two failures can happen at a cut, which is what makes the search a single walk rather than a two-dimensional one. If the lower value of the longer array is above the upper value of the shorter one, too few elements are taken from the shorter array and the cut moves right; the opposite failure moves it left.

## The answer and the edges

When the cut is right the answer is the larger of the two lower values, because that is the last element of the lower part and the k-th value of the merged order.

The ends of the range need no branch, because of two sentinels: a cut of zero takes nothing from an array, so the smallest possible integer stands in for the missing lower value, and a cut at the full length leaves no upper value, so the largest possible integer stands in for it. Both are outside anything the arrays can hold.

## What it costs

Each test reads four values, so it costs a constant, and the walk takes a logarithmic number of tests over the shorter array. The whole answer therefore costs the logarithm of the shorter length, and the walk never touches the rest of either array.

## What the demo prints

The demo takes the k-th of one and three with two at two, which answers two, and at one and at three, which answer one and three, and the k-th of an empty array with one at one, which answers one. It then prints the two practice answers. The ledger walks the same cases cut by cut.

![Diagram: kth element of two sorted arrays](../diagrams/15-kth-element-of-two-sorted-arrays.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Two sorted arrays] --> B[Take a cut of k]
    B --> C[The other cut follows]
    C --> D[Read four values]
    D --> E{Cut right?}
    E -->|yes| F[Answer the larger left]
    E -->|too few| G[Take more]
    E -->|too many| H[Take fewer]
```

</details>

## Where to read next

- [The cut that decides the other cut](../explanations/kt-halves.md)
- [Where the cut can start and stop](../explanations/kt-bounds.md)
- [Four shapes of one cut](../comparisons/kt-forms.md)
- [The ledger of cuts](../worked-examples/kt-ledger.md)
- [The practice route](../problem-sets/kt-practice.md)
- [Binary search on a partition](../../patterns/partition-based-binary-search.md)
- [Chapter 23](../README.md)
