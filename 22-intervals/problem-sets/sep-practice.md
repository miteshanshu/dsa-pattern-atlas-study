# Practice: two problems that read an interval as a pair

## 3169. Count Days Without Meetings

An employee is available for a number of days, and meetings are given as inclusive start and end days. Return how many days have no meeting. Meetings may overlap.

This is the row's union reading with a subtraction at the end: the covered days are the union of the meeting intervals, and the free days are the total minus that union. The pairing reading gets the union in two sorts and one pass, which is what makes it usable when the number of days is large and the number of meetings is not.

The official examples are ten days with meetings 5 to 7, 1 to 3 and 9 to 10, which leaves 2, and five days with meetings 2 to 4 and 1 to 3, which leaves 1. A third official case puts one meeting on every day and leaves 0. All three are checked in the row's tests against a day-by-day count.

## 2446. Determine if Two Events Have Conflict

Two events are given as start and end times on the same day, in HH:MM form. They conflict when some moment is common to both.

This is the overlap rule, with one extra step: the times are strings, so each is turned into minutes since midnight before the comparison. The official first example is 01:15 to 02:00 against 02:00 to 03:00, which conflict at exactly 02:00, and that is the closed-convention boundary case in disguise.

## Why these two

Both are free, neither is used anywhere else in the atlas, and between them they cover the two things this row's representation decides: how much a collection covers, and whether two intervals meet. The one problem I wanted for the second slot, 252 Meeting Rooms, is subscription-only, and 836 Rectangle Overlap is free and unused if the open-interval contrast is ever wanted.

## What the checks add

Each solution is checked against a reading that shares nothing with it: a day-by-day marking for the free days, and a minute-by-minute walk for the conflict. The independent harness repeats both on random cases.

![Diagram: practice](../diagrams/sep-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[A meeting is a start day and an end day] --> B[Pair the starts with the ends]
    B --> C[Subtract the union from the days]
    C --> D[Two events are a pair of times]
    D --> E[Overlap is the same comparison]
```

</details>
