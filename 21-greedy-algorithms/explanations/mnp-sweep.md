[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Why a count of the trains present is enough

## The question

The station has to give every train a platform, and no platform can hold two trains at once. The question is how many platforms that takes, which sounds like a question about pairing trains with platforms. It is not: it is a question about how many trains are standing at the station at the worst instant.

## The count decides the platforms

If the number of trains present never exceeds some number, that many platforms are enough, and the proof is a single line. Give each arriving train any platform that is free at the moment it arrives. When it arrives, the number present after it is at most the largest count, so the trains present, including the new one, fit in that many platforms, and every one of them already holds a distinct platform. A free one therefore exists. No other arrangement can do better than the largest count, because at the worst instant that many trains are all present and each needs a platform of its own.

So the answer is the largest count, and the only thing left is to find it without watching every second of the day.

## Only the endpoints change the count

Between two consecutive arrivals and departures nothing happens: no train comes, none leaves, and the count stays the same. So the largest count is reached at an arrival instant, and only the endpoints are worth reading.

That is what the two sorts do. One list holds the arrival times in order and the other the departure times in order, and the two pointers walk them together. The next thing that happens is either the earliest arrival still unplaced or the earliest departure still unread, and whichever comes first moves the count by one.

## Why the two lists need no pairing

Nothing in the reading ever asks which departure belongs to which train. That is the part worth noticing: a departure time only has to say when a platform frees, and every platform is the same as every other. Sorting the two lists apart is enough because the answer counts platforms, not assignments. When the question changes and the platform a train takes matters, this reading stops being enough, which is where a heap comes in.

## Why the sweep is one pass

Every step of the loop moves exactly one pointer, and the loop stops when the last arrival has been placed. So the sweep takes at most twice the trains, and in practice a little less: on a thousand trains it took 1967 steps, because the last departures are never read once every train has arrived. The sorts before it cost the trains times the logarithm of the trains and are the whole cost.

## What the reading does not do

It does not tell you which platform a train takes, and it does not tell you when a particular platform frees. Both are questions about assignment, and a heap answers them. This row's reading answers only the count, which is why it can be a sweep over two sorted lists instead of a queue of busy platforms.

![Diagram: Only the endpoints change the count](../diagrams/mnp-sweep.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The answer is the most trains present at once] --> B[Between endpoints the count does not change]
  B[Between endpoints the count does not change] --> C[So only the endpoints matter]
  C[So only the endpoints matter] --> D[Each step moves one pointer]
  D[Each step moves one pointer] --> E[The largest count is the answer]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/06-minimum-platforms.md)
- [A departure at the arrival instant](mnp-ties.md)
- [Sorting + Two Pointers / Sweep Line](../../patterns/endpoint-sweep-counting.md)
- [Min Heap Interval Sorting](../../patterns/min-heap-interval-sorting.md)
- [The ledger of this row](../worked-examples/mnp-ledger.md)
