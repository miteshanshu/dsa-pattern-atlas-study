[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Worked example: three, zero, one

## The array

Three values over four slots: zero, one, two, three should be there, and the array holds three, zero and one.

## The fold

- Fold zero, one, two, three: zero, one, three, zero.
- Fold three, zero, one into that: three, three, two.
- Two is left, so two is absent.

Seven steps, and the running number at the end is the answer.

## The sum route

- The sum of zero up to three is six.
- The array's sum is four.
- Six minus four is two.

The two routes agree, and the written-out oracle marks the three values it reads and finds two unmarked.

## The same route on other arrays

- One slot holding zero: the fold of zero and one is one, and the array folds to zero, so one is absent.
- One slot holding one: the fold of zero and one is one, and the array folds to one, so zero is absent.
- Four slots holding zero, one, two, three: the fold is four, so the highest value is the one absent.

![Diagram: seven steps, missing two](../diagrams/ms-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Three values, four slots] --> B[Fold indices: zero]
  B --> C[Fold array: two]
  C --> D[Steps seven]
  D --> E[Missing two]
```

</details>
