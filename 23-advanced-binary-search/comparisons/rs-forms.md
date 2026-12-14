# Three questions on one array

The chapter now holds three searches that all read a sorted array that may repeat, and all halve something. What separates them is what the halving moves over and what one test has to read.

| Search | Moves over | One test reads | Answers |
| --- | --- | --- | --- |
| Rotated | index range | midpoint, ends | present or not |
| Boundaries | index range | midpoint | first and last |
| Parity | index range | midpoint, next | the single value |

## Rotated containment

This row's search halves an index range in an array that has been rotated and may repeat. The test compares the midpoint with both ends to learn which half is sorted, then uses that half's range to choose a side, and trims both ends when the three values are equal. The answer is whether the target is present, and the worst case with repeats is linear.

## Two boundaries

Find First and Last Position halves the same kind of index range, but the array is sorted rather than rotated, so the midpoint comparison is enough and the direction is always known. The work is done twice, once keeping the earliest match and once the latest, and the answer is a pair of positions.

That search is what the repeats cost the rotated version, removed: with the array sorted there is no seam to find and no equal-ends case to survive.

## Index parity

Single Element in a Sorted Array changes the test completely. Every value appears twice except one, so the pairs sit on even and odd positions before the single value and swap after it. The midpoint is kept on an even position and compared with the next value, and the parity of the pair tells the side. The answer is a value rather than a position.

## Which question a caller has

Ask whether something is present in a rotated array and the seam has to be reasoned about. Ask where a value sits in a sorted array and two boundary searches answer. Ask which value is unpaired and the parity of the positions is the whole of the search. All three are the same halving with a different proof behind the discard.

![Diagram: three questions on one array](../diagrams/rs-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[A sorted array that may repeat] --> B{What is asked?}
    B -->|is it present| C[Rotated containment, 81]
    B -->|where does it sit| D[Two boundaries, 34]
    B -->|which value is alone| E[Index parity, 540]
    C --> F[One halving, trimmed ends]
    D --> G[Two halvings, one each]
    E --> H[One halving on even positions]
```

</details>

## Where to read next

- [The row itself](../notes/18-search-rotated-sorted-array-with-duplicates.md)
- [The ledger of halves](../worked-examples/rs-ledger.md)
- [The practice route](../problem-sets/rs-practice.md)
- [Chapter 23](../README.md)
