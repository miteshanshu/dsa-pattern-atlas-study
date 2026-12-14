# Where the two ends of the range come from

## The floor is one

The statement asks for a positive divisor, so one is the smallest candidate there is, and it is also the candidate with the largest sum: every quotient is the element itself. Starting above one would skip divisors that can be the answer, and starting at zero would divide by zero.

## The ceiling is the largest element

At a divisor equal to the largest element every element gives a quotient of one, so the sum is exactly the length of the list and cannot fall further. That makes the ceiling the cheapest candidate in the range, and it makes the ceiling a candidate that always exists.

The ceiling is not the total of the list. A divisor larger than the largest element gives the same sum as the largest element itself, so the range above it holds nothing new.

## The refusal that comes before the range

If the budget is smaller than the length of the list, even the ceiling overshoots, and the search would return a divisor that does not fit. So the row compares the budget with the length first and answers minus one when the budget is smaller.

The statement of the row's own problem promises that an answer exists, so the refusal is a guard rather than a case a judge will exercise. The second practice problem has no such guard, because zero tasks can always be completed.

## The same shape in the second problem

The second practice problem searches a value rather than a divisor, and its range runs from one up to the largest number the statement allows, because the rank it asks for is guaranteed to be reached there. One is the floor for the same reason as the row's own problem: a positive number is the smallest candidate that could be the answer.

Its walk keeps the smallest passing value, exactly as this row's does, and its ceiling is the only place the two differ: the row's own problem can name a ceiling that is always feasible, because the largest element always fits, while the multiple problem takes the statement's bound and trusts it, which is what the guarantee in the constraints is for.

![Diagram: the two ends of the range](../diagrams/dv-bounds.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Floor: divisor one] --> B[Ceiling: largest element]
    B --> C{Budget below the count?}
    C -->|yes| D[Answer minus one]
    C -->|no| E[Search the divisors]
    E --> F[The smallest that fits]
```

</details>

## Where to read next

- [Why the ceilings only fall](dv-ceilings.md)
- [Three tests for one walk](../comparisons/dv-forms.md)
- [Smallest divisor given a threshold](../notes/12-smallest-divisor-given-threshold.md)
- [Chapter 23](../README.md)
