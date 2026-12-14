# Smallest Divisor Given a Threshold

## The idea

A list of numbers and a budget. One positive divisor is chosen, every number is divided by it and rounded up, and the rounded quotients have to add to at most the budget. The question asks for the smallest divisor that stays inside it.

The sum is not searched by trying divisors one at a time. A candidate divisor is tested by one pass that adds the ceilings, and the divisor is what gets searched. Raising the divisor never raises a single ceiling, so the divisors that fit form a suffix of the range, and the answer is the first of them.

## Why the ceilings are monotone

Each term of the sum is one number divided by the divisor and rounded up, and that term can only fall or stay as the divisor grows: a larger divisor cannot push a quotient up. So the whole sum is non-increasing in the divisor, which is the promise the halving walk needs.

The rounding is the part that has to be read carefully. The sum is not the floor of each quotient, and it is not the total divided once at the end: every element is rounded up on its own, and the leftovers are not allowed to cancel.

## The two ends of the range

The floor is one, because the divisor has to be positive and one is the smallest. The ceiling is the largest element, where every quotient becomes one and the sum is the length of the list, which is the smallest sum any divisor can reach.

That ceiling is why the refusal comes before the search. If the budget is smaller than the number of elements, even the largest divisor overshoots, and no divisor works at all.

## The lesson

The demo list is one, two, five and nine. At a divisor of one the sum is the total, seventeen; at four it is seven; at five it is five, which is the budget, so five is the answer. The second official example is the list forty-four, twenty-two, thirty-three, eleven and one with a budget of five, where only the largest element brings the sum down to five, so the answer is forty-four. The two practice problems keep the search and change the test: one is the row's own problem with its official signature, the other counts multiples of three numbers and searches the first value whose count reaches the number asked for.

## What it costs

One test costs the length of the list, and the search runs a logarithmic number of tests over the range from one to the largest element, so the whole answer costs the length times the logarithm of the largest element. The sum is kept in a long, because fifty thousand elements near a million each pass what an int holds once the divisor is small.

![Diagram: smallest divisor given a threshold](../diagrams/12-smallest-divisor-given-threshold.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[List and a budget] --> B[Floor: divisor one]
    B --> C[Ceiling: largest element]
    C --> D[Test a middle divisor]
    D --> E[Add the ceilings]
    E --> F{Sum within budget?}
    F -->|yes| G[Search lower]
    F -->|no| H[Search higher]
    G --> I[The smallest divisor]
    H --> I
```

</details>

## Where to read next

- [Why the ceilings only fall](../explanations/dv-ceilings.md)
- [Where the two ends of the range come from](../explanations/dv-bounds.md)
- [Three tests for one walk](../comparisons/dv-forms.md)
- [The ledger of divisors](../worked-examples/dv-ledger.md)
- [The practice route](../problem-sets/dv-practice.md)
- [Binary search on a monotone predicate](../../patterns/monotonic-feasibility-predicate.md)
- [Chapter 23](../README.md)
