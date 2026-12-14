# Three readings of one monotone test

## One search, three tests

All three readings below run the same halving walk over a range of candidates. What changes is how one candidate is decided, and each reading is a different shape of the same monotone question: does this candidate leave enough room.

| Reading | The test | Answers |
|---|---|---|
| Packing | One scan counts runs | A time |
| Counting | Divide, then add | A time |
| Clock | Ceiling each ride | A speed |

## Packing

This row's own problem packs the boards into runs and compares the number of runs with the number of painters. The test is exact because the row's order is fixed, so the earliest cut is never worse than a later one. The answer is a finishing time, and the split behind it can be rebuilt with the same scan.

## Counting

The first practice problem asks how many trips a set of buses can make in a fixed time. Each bus contributes the whole number of trips that fit, so the test is a division per bus and a sum, and the answer is a time. Nothing is packed, and there is no order to respect: the buses are independent, which is why this reading needs no exchange argument.

## Clock

The second practice problem asks for a speed rather than a time, and the hours a ride takes are not whole. Every ride but the last waits for the next integer hour, so the test ceilings all but the last leg and adds the last one exactly. The answer is a speed, and the case where even an enormous speed cannot arrive in time is refused before the search.

## What the three share

Each test is monotone in its candidate: more time, more speed, more room. Each answer is the first candidate that passes. The differences are where the monotonicity comes from and what the candidate means, and reading the three side by side is the point of the row.

![Diagram: three readings](../diagrams/pp-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One halving walk] --> B[Packing counts runs]
    B --> C[Counting divides and adds]
    C --> D[Clock ceilings each ride]
    D --> E[Last ride counted exactly]
    E --> F[Same search, three tests]
```

</details>

## Where to read next

- [Where the two ends of the range come from](../explanations/pp-bounds.md)
- [2187. Minimum Time to Complete Trips](../solutions/minimum-time-to-complete-trips-2187.md)
- [1870. Minimum Speed to Arrive on Time](../solutions/minimum-speed-to-arrive-on-time-1870.md)
- [Chapter 23](../README.md)
