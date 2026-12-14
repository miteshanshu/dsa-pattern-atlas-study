[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Four ways to count the same instant

## One question, four readings

| Reading | Space | Steps on a thousand trains |
| --- | --- | --- |
| two pointers | one slot per list | 1967 |
| an event list | two slots per train | 2000 |
| a bucket per instant | one slot per instant | 1061 |
| a search over the instants | none | not run at this size |

All four answer the same question and agree: 46 platforms for the thousand-train timetable, and the search confirms it on the smaller inputs where it can be run at all.

## The two pointers

Sort the arrivals, sort the departures, and walk the two lists. Nothing is stored beyond the two sorted copies, and the loop stops when the last train has arrived, which is why it takes 1967 steps rather than the full two thousand. This is the reading to write when only the largest count matters.

## The event list

Build one event per endpoint, an arrival raising the count and a departure lowering it, sort the events by time, and keep the largest running count. It costs twice the space of the two lists and takes one step per event. What it buys is a shape that generalises: when the events carry more than a count, a colour or a delta or a segment, this is the reading that survives, and 1943 is exactly that.

## The bucket per instant

Mark every arrival and the instant after every departure, then read the prefix sums and keep the largest. The cost is the width of the clock, not the number of trains, and the two runs show both sides of it: 2001 steps for the lesson's six trains because the clock runs from zero to 2000, and 1061 for a thousand trains because the clock stops at 1060. Choose it when the times are small integers and the same clock answers many questions, not when the clock is wide.

## Where the heap belongs

Chapter 20's Meeting Rooms II asks a different question: which room a meeting takes, and when one frees. A heap of busy end times answers it in a logarithm per event, and it is the right reading when the answer is an assignment rather than a count. Here the answer is only a number, and the sorted departure list already says when the next platform frees, so a heap would add a logarithm and buy nothing.

## What the four have in common

They all turn the timetable into an ordered list of endpoints and read it once. The difference is what the list holds: two lists of times, one list of events, or one bucket per instant. Once the question is "how many at once", any of them works, and the choice is about space, clock width and what else the answer has to carry.

![Diagram: Four readings, one count](../diagrams/mnp-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Two sorted lists and two pointers] --> B[One event per endpoint]
  B[One event per endpoint] --> C[A bucket for every instant]
  C[A bucket for every instant] --> D[All of them give the same count]
  D[All of them give the same count] --> E[They differ in steps and in space]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/06-minimum-platforms.md)
- [Why a count of the trains present is enough](../explanations/mnp-sweep.md)
- [A departure at the arrival instant](../explanations/mnp-ties.md)
- [The ledger of this row](../worked-examples/mnp-ledger.md)
- [Sorting + Two Pointers / Sweep Line](../../patterns/endpoint-sweep-counting.md)
