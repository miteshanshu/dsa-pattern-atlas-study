# Four forms of the same search

## What is being compared

Every form in this chapter halves an interval on a monotone test. What changes between them is what the interval holds and what the test looks at. Laying the four side by side shows where a real-valued answer sits and why its stopping rule has to be different.

| Form | Interval holds | Test reads | Stops on |
| --- | --- | --- | --- |
| A value in an array | positions | the value at a position | equality |
| A whole answer | whole numbers | a count or a sum | equality |
| A real answer | real numbers | a count or an area | a fixed count of halvings |
| A point in a plane | two real ranges | two candidate points compared | a fixed count of halvings |

## The first form

The interval holds positions in an array that is already ordered, and the test reads the value at a position. Equality is possible, so the loop can return the moment it finds the target. Rows on searching a sorted array are this form, and nothing about the array is guessed.

## The second form

The interval holds the possible answers themselves, and the test asks whether a candidate answer is achievable. Equality is still possible, because the answer is a whole number that the interval can land on exactly. The answer range is derived from the data rather than given, which is the only new step.

## The third form

The interval holds real numbers, so no candidate is ever the answer and the loop stops on its own error instead. This is the row's form: the test is still a monotone count, the interval is still halved, and the difference is entirely in the stopping rule and in the fact that the reported end matters.

## The fourth form

The interval holds a point in a plane, so two ranges are narrowed at once, and the test compares two candidate points rather than counting anything. The test is not a yes or no question, so the proof is convexity rather than monotonicity. It is included here because the practice problem for this row uses it and because it is the form a reader is most likely to confuse with the third: both have real answers, and only the third has a monotone count.

## What the comparison is for

It keeps a reader from carrying a rule across forms where it does not hold. Equality stopping is correct in the first two forms and wrong in the last two. A width-based stop is correct in the third and fragile in the fourth, where two ranges have to converge together. The count rule is the one rule that works in both of the real forms, which is why this row teaches it.

![Diagram: the four forms](../diagrams/rv-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Halving a monotone test] --> B[Positions in a sorted array]
    A --> C[Whole answers]
    A --> D[Real answers]
    A --> E[A point in a plane]
    B --> F[Stops on equality]
    C --> F
    D --> G[Stops after a fixed count]
    E --> G
```

</details>

## Where to read next

- [The row itself](../notes/19-minimise-maximum-distance.md)
- [Stopping on precision](../explanations/rv-precision.md)
- [The practice route](../problem-sets/rv-practice.md)
- [Chapter 23](../README.md)
