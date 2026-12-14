# Practice: one year and one route

## 1854. Maximum Population Year

Birth and death years are given for a set of people, and the question is the earliest year with the largest population. A person is alive from their birth year to the year before their death, so each person is a half-open interval and the answer is the slot covered by the most of them.

The slot totals read that off in one pass over the years, and the scan takes the first maximum rather than the last because the earliest year wins a tie. The official examples are the spans 1993 to 1999 and 2000 to 2010, which answer 1993, and 1950 to 1961 with 1960 to 1971, which answer 1960. Both are checked in the row's tests.

The boundary is the whole problem here: a person who dies in 1999 is not counted in 1999, so the death year has to be dropped before the totals are taken. The row's tests state that with a pair of spans that do not overlap once the death years are dropped.

## 1109. Corporate Flight Bookings

Bookings are given as first flight, last flight and seats, and the question is the seats booked on each flight. Each booking is an interval with a weight, and the answer is the weight covering each slot.

Adding the seats at the first flight and subtracting them past the last, then running a prefix sum, gives every total in one pass. The official examples are three bookings over five flights, which answer 10, 55, 45, 25 and 25, and two bookings over two flights, which answer 10 and 25. Both are checked, along with a booking on the last flight only and a booking that covers the whole route.

## Why these two

Both are free and both are new to the atlas. 252 Meeting Rooms and 253 Meeting Rooms II are the canonical problems for this row and are subscription-only, so the practice comes from the two problems that use the row's slot totals instead. Between them they show the sweep as additions on a small fixed range and on a route.

## What the checks add

Both answers are checked against the official examples and against a direct count of every slot, and the harness repeats the slot comparison on three hundred random collections.

![Diagram: practice](../diagrams/ovl-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Years are half-open slots] --> B[Drop the death year]
    B --> C[Bookings are weighted slots]
    C --> D[Add, subtract, prefix sum]
```

</details>
