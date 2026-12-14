# The practice route

## The two problems

Both practice problems keep this row's search and change the test, which is the point of the pair: one is the row's own problem with its official signature, the other replaces the ordered fill with a pair of descending series and asks for the largest passing value.

## 410. Split Array Largest Sum

A list of numbers and a number of pieces. A piece is a run of consecutive elements, so a candidate limit is feasible when a single left-to-right count of pieces at that limit needs no more pieces than allowed, and that count only falls as the limit rises, so the smallest feasible limit is a search.

This is the row's own problem, written with its official signature. The official examples answer eighteen and nine; the second is the case where the best cut is a run of three and a run of two, and the answer is the larger of the two sums.

## 1802. Maximum Value at a Given Index in a Bounded Array

A length, an index and a bound on the total. The array has to be made of positive whole numbers that never change by more than one between neighbours, its total may not exceed the bound, and the value at the index is to be as large as possible. For a candidate value, the smallest total it allows is the value itself plus two descending runs that fall by one per step and stop at one, so the test is two series rather than a walk. A larger value needs a larger total, so the largest value whose total fits is a search, and the walk moves the other way from this row's own problem.

The official examples answer two and three. The first is the case where both sides are cut short by the bound, and the second is the case where one side has more room than the other.

## Why these two

The first problem is the row's own reading with the official signature, so it shows the same test in the shape a judge expects. The second keeps the search but replaces the count with a formula, which is where the reading is easiest to over-copy: there is nothing to walk, the arithmetic has to stay in a long, and the search looks for the largest passing value instead of the smallest. Between them the pair shows both directions of the same walk.

![Diagram: the practice route](../diagrams/sp-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[410 counts the pieces] --> B[Answers eighteen and nine]
    B --> C[1802 sums two series]
    C --> D[Answers two and three]
    D --> E[Same walk, both directions]
```

</details>

## Where to read next

- [410. Split Array Largest Sum](../solutions/split-array-largest-sum-410.md)
- [1802. Maximum Value at a Given Index in a Bounded Array](../solutions/maximum-value-at-a-given-index-in-a-bounded-array-1802.md)
- [The ledger of cases](../worked-examples/sp-ledger.md)
- [Split array largest sum](../notes/10-split-array-largest-sum.md)
- [Chapter 23](../README.md)
