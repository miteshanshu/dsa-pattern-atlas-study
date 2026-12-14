# Why the ceilings only fall

## The term

One element divided by the divisor and rounded up is written as the element plus the divisor minus one, all divided by the divisor with the remainder dropped. That is the cheapest integer form of a ceiling: it needs no branch, and it cannot overflow when the element and the divisor are both within an int, as long as the sum is formed in a long.

The rounding matters in both directions. Dropping the remainder instead would under-count, and dividing the total once at the end would let the leftovers of one element pay for another. Neither is the sum the statement asks for.

## The sum is non-increasing

Every term is a ceiling of a fixed number over a larger divisor, so every term can only fall or stay as the divisor rises. A sum of non-increasing terms is non-increasing, so the divisors that fit the budget form a suffix of the range from one to the largest element.

That is all the monotonicity the walk needs. It does not need the sum to fall at every step: plateaus are fine, and the answer is the first divisor of the suffix, which the walk finds by keeping the last passing divisor and moving down.

## The sum at the two ends

At a divisor of one every quotient is the element itself, so the sum is the total of the list, which is the largest the sum can be. At a divisor equal to the largest element every quotient is one, so the sum is the length of the list, which is the smallest the sum can ever be.

Those two values bound the answer from both sides, and they also show when no answer exists: a budget below the length is below every possible sum.

## What the second problem does to the idea

The second practice problem also asks for a number that makes a test pass, but its test is not a sum of ceilings. It asks how many numbers up to a candidate are divisible by one of three given numbers, and that count is a union: the three separate counts overlap wherever a number is divisible by two of them, so the pairwise multiples are subtracted and the multiples of all three are added back.

The walk is the same and the count is still one formula, but the formula has to be argued rather than read off the statement, and every overlap is a place to get the answer silently wrong. That is the variation this row offers: same walk, same one-pass test, arithmetic that needs inclusion-exclusion instead of a ceiling.

![Diagram: the ceilings](../diagrams/dv-ceilings.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One element, one divisor] --> B[Add divisor minus one]
    B --> C[Drop the remainder]
    C --> D[Add the terms]
    D --> E[A larger divisor lowers each term]
    E --> F[So the sum never rises]
```

</details>

## Where to read next

- [Smallest divisor given a threshold](../notes/12-smallest-divisor-given-threshold.md)
- [Where the two ends of the range come from](dv-bounds.md)
- [The ledger of divisors](../worked-examples/dv-ledger.md)
- [Chapter 23](../README.md)
