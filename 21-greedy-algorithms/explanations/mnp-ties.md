[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# A departure at the arrival instant

## The question

A train leaves at 910 and another arrives at 910. Does the arriving train need a platform of its own, or does it take the one being vacated?

Both answers are defensible, and a statement has to say which it wants. The row prints both, because the whole difference between them is one comparison.

## The two readings

| Reading | A train leaving at the instant | The pair at 910 |
| --- | --- | --- |
| closed at both ends | is still standing there | 2 |
| the handover | frees its platform first | 1 |

The closed reading treats a train as present from its arrival up to and including its departure, so the two trains overlap for that one instant. The handover reading treats the platform as free the moment the train leaves, so the arriving train takes it.

## One character apart

Both readings are the same loop. The only difference is the comparison that decides which endpoint comes first:

```java
            if (leaving < sortedDepartures.length && sortedDepartures[leaving] < sortedArrivals[next]) {
```

The closed reading asks whether the departure is strictly before the arrival, and everything else, including a tie, is an arrival. The handover reading asks whether the departure is at or before the arrival, so a tie is a departure. Written the other way round, the two are `arrival <= departure` and `arrival < departure`, which is the same distinction seen from the arrivals.

## How a statement tells you which

Three things give it away. The first is the word the statement uses for the interval: a segment that is half-closed at its end frees its place at that end, and one that is closed at both ends does not. The second is a worked example in which a pair touches, because the printed answer settles the convention for you. The third is the phrase the statement uses for a person's arrival, which sometimes says the end of a bloom is included.

This row's two practice problems sit on either side of it. 1943 paints half-closed segments, so a piece ends where the next begins, and two pieces that share an endpoint stay two pieces because the colours mixed in them differ even when their sums are equal. 2251 says a flower is in bloom from its first day to its last, both included, so a flower whose last day is the day a person arrives is still in bloom and has to be counted.

## A chain shows the difference plainly

Four trains that follow one another, arriving at 1, 2, 3 and 4 and leaving at 2, 3, 4 and 5, need 2 platforms under the closed reading and 1 under the handover. Nothing else changes: the same four trains, the same four windows, one comparison.

## What goes wrong

The commonest mistake is copying the comparison from a neighbouring problem. Two rows in this atlas now turn on the same character: this one and the interval row that keeps touching intervals and bursts touching balloons. The safe habit is to write the convention down in a sentence before writing the loop, and then to test the pair that touches.

![Diagram: The convention decides the answer](../diagrams/mnp-ties.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read how the statement treats the instant] --> B[Arrival first needs two platforms]
  B[Arrival first needs two platforms] --> C[Departure first hands the platform over]
  C[Departure first hands the platform over] --> D[One comparison is strict]
  D[One comparison is strict] --> E[The other is not]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/06-minimum-platforms.md)
- [Why a count of the trains present is enough](mnp-sweep.md)
- [Describe the Painting](../solutions/describe-the-painting-1943.md)
- [Number of Flowers in Full Bloom](../solutions/number-of-flowers-in-full-bloom-2251.md)
- [Sorting + Two Pointers / Sweep Line](../../patterns/endpoint-sweep-counting.md)
