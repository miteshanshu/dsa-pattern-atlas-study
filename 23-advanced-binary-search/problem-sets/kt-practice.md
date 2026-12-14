# The practice route

## The two problems

Both practice problems keep the row's search over a candidate and change what is counted, which is the point of the pair: one counts the cells of a table at or below a candidate, and the other counts the products of two arrays at or below a candidate.

## 668. Kth Smallest Number in Multiplication Table

A table with m rows and n columns holds the product of its row and column numbers. The question asks for the k-th smallest value in that table, counting repeats.

A candidate value is tested by counting the cells at or below it: row i holds the multiples of i, so it contributes the smaller of n and the candidate divided by i. That count never falls as the candidate rises, so the walk keeps the smallest candidate whose count reaches k.

The official examples answer three for a three by three table at k of five, and six for a two by three table at k of six.

## 2040. Kth Smallest Product of Two Sorted Arrays

Two sorted arrays are given, and the question asks for the k-th smallest product of one value from each, counting repeats and allowing negatives.

A candidate product is tested by counting the pairs at or below it. For each value of the first array, the second is searched: when the value is positive the products rise along it, when the value is negative they fall, and when it is zero every product is zero, so the count is all of them or none. The count never falls as the candidate rises, so the walk works, and the range runs from minus ten to the tenth to plus ten to the tenth because that is the widest a product can be.

The official examples answer eight, zero and minus six.

## Why these two

The first keeps the counting test and changes the object to a table, where one division per row is enough. The second keeps the counting test and changes the object to products, where the signs force two pointers per element. Neither is a cut of two arrays, and that is deliberate: the cut is what the row teaches, and both problems show the same search surviving a change of object.

The pair is a variation rather than two new shapes, and the row says so plainly.

![Diagram: the practice route](../diagrams/kt-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[668: a table] --> B[Count each row]
    B --> C[Search the value]
    C --> D[2040: products]
    D --> E[Count with signs]
    E --> F[Search the value]
```

</details>

## Where to read next

- [668. Kth Smallest Number in Multiplication Table](../solutions/kth-smallest-number-in-multiplication-table-668.md)
- [2040. Kth Smallest Product of Two Sorted Arrays](../solutions/kth-smallest-product-of-two-sorted-arrays-2040.md)
- [The ledger of cuts](../worked-examples/kt-ledger.md)
- [Kth element of two sorted arrays](../notes/15-kth-element-of-two-sorted-arrays.md)
- [Chapter 23](../README.md)
