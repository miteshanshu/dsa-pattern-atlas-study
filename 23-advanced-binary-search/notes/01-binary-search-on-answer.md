# Binary Search on Answer

![Diagram: the answer is a boundary](../diagrams/01-binary-search-on-answer.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The answer is a number in a range] --> B[Ask a yes or no test of a candidate]
    B[Ask a yes or no test of a candidate] --> C[The test answers the same way above the answer]
    C[The test answers the same way above the answer] --> D[Halve the range and keep the true side]
    D[Halve the range and keep the true side] --> E[The boundary is the answer]
```

</details>

## The idea

Some questions do not hand you a sorted array. They ask for a number: the largest pile each child can get, the smallest load a store must carry, the fewest days that finish the work. The numbers between the smallest and largest possible answer form a range, and the question usually comes with a test that says of one candidate whether it is enough.

When that test answers the same way for every candidate above the answer, the range is sorted by the test rather than by a value, and the same halving walk that searches an array finds the boundary. That boundary is the answer. Nothing else about the problem is used: the search never looks at the piles or the stores, only at what the test says about a candidate.

## Why monotone is the whole requirement

The walk keeps one side of the range and throws the other away at every step, and that is only sound if the discarded side cannot contain the answer. A test that is true at a candidate and false at a larger one breaks that promise: the walk can throw away the side that held the answer, and it will return a number without any argument behind it. So the predicate is stated first, and the proof that it never flips back is part of the answer rather than a remark after it.

## The two directions

The same predicate answers two different questions. Asking for the smallest candidate that passes gives a minimum, which is what a cost or a capacity wants. Asking for the largest candidate that passes gives a maximum, which is what a pile size or a distance wants. The two walks are the same loop with the sides swapped, and each needs its own sentinel for the case where no candidate passes: one more than the top of the range for the minimum, and one less than the bottom for the maximum.

## The lesson

The test here is a square: is the square of a candidate at least twenty, over the candidates nought to ten. It passes first at five, and the opposite test, is the square at most twenty, passes last at four. The demo prints both, five and four, and it also prints the probes a search needs: four over a range of eleven candidates, thirty over a range of a billion, and one over a range of one.

## What it costs

The work is the probes times the cost of one test. A range of n candidates costs about the logarithm of n probes, so a billion candidates cost thirty, and the test decides the rest: a test that walks a list of piles costs the length of the list, so the whole reading is that length times thirty rather than the length times the range. The range itself is never built, and the only space used is the few variables of the walk.

## Where to read next

- [The predicate is the answer](../explanations/bsa-predicate.md)
- [The two directions and their sentinels](../explanations/bsa-directions.md)
- [Three searches side by side](../comparisons/bsa-forms.md)
- [The ledger of cases](../worked-examples/bsa-ledger.md)
- [The practice route](../problem-sets/bsa-practice.md)
- [Monotonic feasibility predicate](../../patterns/monotonic-feasibility-predicate.md)
