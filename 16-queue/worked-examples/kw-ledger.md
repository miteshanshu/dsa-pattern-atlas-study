[Queue](../README.md) | [Repository root](../../README.md)

# Worked Example: Four Runs, Eleven Values

## The runs

Four sorted runs, with the head of each one marked.

```
run  values
0    1  4  7
1    2  5  8
2    3  6  9
3    0  10
```

Every poll is written down with the run it took and the value it produced, and a sort of the same values runs beside the merge as a check.

## The merge, poll by poll

- Every run is offered at the start, so the heap holds `0 1 2 3` with heads `1 2 3 0`.
- The smallest head is run `3` at `0`, so the answer starts with `0` and run `3` is offered again with its `10`.
- The smallest head is now run `0` at `1`, so the answer takes `1` and run `0` is offered again with its `4`.
- Then run `1` at `2`, then run `2` at `3`, each offered again with the next value behind it.
- The heads are then `4`, `5`, `6` and `10`, so the answer takes `4`, `5` and `6` in that order.
- Then `7`, `8` and `9`, each run offered again or dropped as it is spent.
- Run `3` is the only one left, and its `10` is the last value of the answer.

The merged run is `0 1 2 3 4 5 6 7 8 9 10`.

## What the counters say

- Eleven offers: four at the start and seven more for the values that left a run with something behind it.
- Eleven polls, one per value.
- Twenty-nine comparisons across the sifts up and down.
- A peak of four, which is one entry per run.

## The sort beside it

Collecting the eleven values and sorting them gives the same eleven values, and the merge agrees with it. That agreement is what the tests check on five hundred random sets of runs.

## A set with an empty run

Adding a run with no values to the lesson changes nothing: a run with no head is never offered, so the heap still peaks at four and the answer is the same eleven values. That is the difference between a run that is spent and a run that is absent, and the merge treats them the same way.

## The two problems, traced

The first problem asks for the kth largest number in an array of strings, which can be longer than any machine integer.

- On `3 6 7 10` with `k` of four the answer is `3`, the smallest of them.
- On `2 21 12 1` with `k` of three the answer is `2`, because `21` and `12` are larger as numbers and `12` is larger than `2` despite being longer than it.
- On two zeros with `k` of two the answer is `0`, because duplicates are counted separately.

The second problem eats one apple a day from a heap keyed by the day each batch rots.

- On the first official tree seven apples are eaten, because the batch that grows on the fourth day lasts long enough to be eaten four times.
- On the second tree five are eaten, because the first batch rots before the last day's batch grows.

![Diagram: four runs, eleven values, twenty-nine comparisons](../diagrams/kw-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Runs of three, three, three, two"]
 A --> B["Eleven values come out"]
 B --> C["Twenty nine comparisons"]
```

</details>
