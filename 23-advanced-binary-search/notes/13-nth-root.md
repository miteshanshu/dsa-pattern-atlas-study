# Nth Root

## The idea

A number and a degree. The question asks for the nth root of the number: the value that, multiplied by itself n times, gives the number back. This row reads that as a search over candidates, because the test of a candidate is cheap and it never flips back.

For the integer form the answer is the floor of the root: the largest whole number whose nth power stays at or below the number. For the real form the answer is a value to a stated precision. Both are the same walk over a range, and the only thing that changes is where the range stops and how the loop knows it is done.

## Why the power test is monotone

A candidate is tested by raising it to the degree and comparing with the number. Raising the candidate never lowers its power, so once a candidate is too big every larger candidate is too big as well. The candidates that pass therefore form a prefix of the range, and the integer answer is the last one of them.

That is the whole reason the halving walk is exact here. It is also why the walk keeps the last passing candidate rather than the first failing one: the answer is a floor, and a floor belongs to the passing side.

## The two ends of the range

For the integer form the floor of the range is one and the ceiling is the number itself. One is the smallest positive candidate, and the number is always a passing candidate when the degree is at least two, because a number raised to the first power is itself and the root of a number above one is at most the number.

For the real form the range starts at zero and ends at the larger of one and the number, because a root of a fraction is larger than the fraction and a root of a number above one is smaller than it. That single end covers both cases without a second branch.

## The lesson

The demo takes the cube root of twenty-seven and of twenty-eight. Both answer three, because three cubed is twenty-seven and twenty-eight has not yet reached four cubed. The square root of a quintillion is a thousand million exactly, which is the largest candidate whose square stays inside the number. The real form prints the cube root of twenty-seven as three to six decimals and the square root of two as one point four one four two one four.

## What it costs

One integer test costs the degree multiplications of the power, and the walk runs a logarithmic number of tests over the range, so the answer costs the degree times the logarithm of the number. The real form costs one power per halving and a fixed number of halvings, so its cost is the halvings times the degree, and its accuracy is the width of the range divided by two to the number of halvings.

![Diagram: the nth root](../diagrams/13-nth-root.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[A number and a degree] --> B[Floor: one]
    B --> C[Ceiling: the number]
    C --> D[Test a middle candidate]
    D --> E[Raise it to the degree]
    E --> F{Power within the number?}
    F -->|yes| G[Keep it and move up]
    F -->|no| H[Move down]
    G --> I[The last passing candidate]
    H --> I
```

</details>

## Where to read next

- [The integer half](../explanations/nr-integer.md)
- [The real half](../explanations/nr-real.md)
- [Two forms of one walk](../comparisons/nr-forms.md)
- [The ledger of candidates](../worked-examples/nr-ledger.md)
- [The practice route](../problem-sets/nr-practice.md)
- [Binary search on a monotone predicate](../../patterns/monotonic-feasibility-predicate.md)
- [Chapter 23](../README.md)
