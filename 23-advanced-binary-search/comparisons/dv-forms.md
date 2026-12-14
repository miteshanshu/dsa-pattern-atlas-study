# Three tests for one walk

## One walk, three tests

Three rows of this chapter run the same halving walk over a number and differ in what one candidate costs. Read together they show where the technique really lives: the walk is fixed, and the test is the part that has to be re-derived for every problem.

| Row | Test | Answer |
| --- | --- | --- |
| 23.11 | count a run | smallest day |
| 23.12 | sum ceilings | smallest divisor |
| 23.12 | count multiples | smallest value |

## What stays the same

In all three the candidate is a number between a floor and a ceiling, one test answers yes or no about a candidate, and the answer is a boundary candidate the test accepts. All three refuse an impossible instance before the search, all three keep a sentinel for the case where nothing passes, and all three take the midpoint as the floor plus half the difference.

## What changes

The run count and the sum of ceilings are both one pass over the data with no memory, and both are monotone for the same reason: a larger candidate can only make the count or the sum fall. The count of multiples is one pass too, but over the divisors rather than over the data: the candidate is a value, and the test asks how many numbers up to it are divisible by one of three given numbers, which is a union and needs the overlaps removed by inclusion-exclusion.

That is a variation on the arithmetic test rather than a new shape, and the row says so: the chapter's genuinely different test, a matching under a limited number of boosts, is held for the row whose subject is greedy feasibility, so this row offers two arithmetic counts side by side instead.

The direction also changes. The divisor row wants the smallest candidate that fits, the multiple row wants the smallest value whose count reaches the number asked for, and both keep the last passing candidate while moving down.

## What the reader should carry forward

Recognise the walk from the shape of the question, then read the test from the objects the question names: a run that divides, a quotient that rounds up, a union of multiples that has to remove its overlaps. The walk can be copied from row to row; the test cannot.

![Diagram: three tests for one walk](../diagrams/dv-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One halving walk] --> B[Count a run: 23.11]
    B --> C[Sum ceilings: 23.12]
    C --> D[Count multiples: 23.12]
    D --> E[Each test must be proved]
```

</details>

## Where to read next

- [Smallest divisor given a threshold](../notes/12-smallest-divisor-given-threshold.md)
- [Why the ceilings only fall](../explanations/dv-ceilings.md)
- [Binary search on a monotone predicate](../../patterns/monotonic-feasibility-predicate.md)
- [Chapter 23](../README.md)
