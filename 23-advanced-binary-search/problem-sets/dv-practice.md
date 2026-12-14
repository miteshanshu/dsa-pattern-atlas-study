# The practice route

## The two problems

Both practice problems keep this row's search and change the test, which is the point of the pair: one is the row's own problem with its official signature, the other keeps a one-formula test but replaces the sum of ceilings with a count of multiples that has to remove its overlaps.

## 1283. Find the Smallest Divisor Given a Threshold

A list of numbers and a budget. A divisor is feasible when every element divided by it and rounded up adds to at most the budget, and that sum only falls as the divisor rises, so the smallest feasible divisor is a search.

This is the row's own problem, written with its official signature. The official examples answer five and forty-four. The first is the list one, two, five and nine with a budget of six, where a divisor of four sums to seven and five sums to five; the second is the list forty-four, twenty-two, thirty-three, eleven and one with a budget of five, where only the largest element brings the sum down to the length of the list.

## 1201. Ugly Number III

Three numbers and a rank. A number is called ugly when it is divisible by one of the three, and the question asks for the number of that rank in increasing order. For a candidate value the test counts how many numbers up to it are divisible by one of the three, which is a union: the three separate counts are added, the multiples of each pair are subtracted and the multiples of all three are added back, using the least common multiples. That count never falls as the candidate rises, so the smallest value whose count reaches the rank is a search.

The official examples answer four, six and ten. The first is the numbers two, three and five with rank three, where the ugly numbers begin two, three, four; the second is two, three and four with rank four, where four is itself ugly and the order begins two, three, four, six; the third is two, eleven and thirteen with rank five, where the odd numbers in between are not ugly at all.

## Why these two

The first problem is the row's own reading with the official signature, so it shows the same test in the shape a judge expects. The second keeps a single formula and the smallest-passing direction, but the formula is a union rather than a sum, so the overlaps have to be argued: a value divisible by two of the three numbers must be counted once, which is exactly what a naive sum of three counts gets wrong.

This pair is a variation rather than two different shapes, and the row says so plainly: the chapter's genuinely different test for this row's walk, a matching under a limited number of boosts, is held for the row whose subject is greedy feasibility.

![Diagram: the practice route](../diagrams/dv-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[1283 sums ceilings] --> B[Answers five and forty-four]
    B --> C[1201 counts multiples]
    C --> D[Answers four, six, ten]
    D --> E[Both a variation of one count]
```

</details>

## Where to read next

- [1283. Find the Smallest Divisor Given a Threshold](../solutions/find-the-smallest-divisor-given-a-threshold-1283.md)
- [1201. Ugly Number III](../solutions/ugly-number-iii-1201.md)
- [The ledger of divisors](../worked-examples/dv-ledger.md)
- [Smallest divisor given a threshold](../notes/12-smallest-divisor-given-threshold.md)
- [Chapter 23](../README.md)
