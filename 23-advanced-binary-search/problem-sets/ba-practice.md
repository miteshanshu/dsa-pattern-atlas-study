# The practice route

## The two problems

Both practice problems keep this row's search and change the test, which is the point of the pair: one shows the test as a bound on a prefix, the other as a count of disjoint pairs.

## 2439. Minimize Maximum of Array

An array of non-negative integers, and one operation that takes one unit from a position and gives it to the position before it. The question asks for the smallest possible maximum value of the array after any number of operations. No operation changes the sum of any prefix, so the average of every prefix is a floor on the answer: the maximum can never fall below the average of the first k values, for any k. That bound is also achievable, by pushing value leftwards, so the answer is the largest prefix average rounded up, and the same answer comes out of a search over caps whose test walks the prefixes.

The official examples answer five and ten. The second one is the case where the first value already is the answer and no operation helps.

## 2616. Minimize the Maximum Difference of Pairs

A list of values and a number of pairs. The pairs must be disjoint, the difference of a pair is the absolute difference of its two values, and the question asks for the smallest possible largest difference. Sorting first is free of loss, because a pair's difference depends only on its two values and the pairing can always be rewritten in sorted order. With the values sorted, a candidate gap is feasible when a greedy walk that takes a pair whenever two neighbours are within the gap counts enough pairs, and the count only rises as the gap widens, so the smallest feasible gap is a search.

The official examples answer one and zero. The second one is the case that makes a gap of zero real: two equal values differ by zero, so the range has to include zero.

## Why these two

The first problem is the row's own reading with a different test: the ceiling is tested against prefix averages rather than against a packing. The second keeps a counting test but moves the quantity to the difference inside a pair, and it allows the answer to be zero. Between them the two picks show the range of the reading: one bounds a prefix, the other bounds a pairing, and both answer with the smallest value that works.

![Diagram: the practice route](../diagrams/ba-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[2439 moves value left] --> B[Prefix average caps it]
    B --> C[2439 answers five and ten]
    C --> D[2616 pairs the sorted row]
    D --> E[Gap search counts pairs]
    E --> F[2616 answers one and zero]
```

</details>

## Where to read next

- [2439. Minimize Maximum of Array](../solutions/minimize-maximum-of-array-2439.md)
- [2616. Minimize the Maximum Difference of Pairs](../solutions/minimize-the-maximum-difference-of-pairs-2616.md)
- [The ledger of cases](../worked-examples/ba-ledger.md)
- [Book allocation](../notes/06-book-allocation.md)
- [Chapter 23](../README.md)
