# First True / Last False

![Diagram: one boundary read from both sides](../diagrams/02-first-true-last-false.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One boundary in a range"] --> B["Test one candidate"]
 B --> C["False on one side, true on the other"]
 C --> D["First true reads the boundary from above"]
 D --> E["Last false reads it from below"]
 E --> F["They differ by one"]
 F --> G["Each side has its own sentinel"]
```

</details>

## The idea

A sorted array has one place where a test flips. Ask whether a value is at least some target and every entry before that place answers no while every entry from that place on answers yes. The place itself has two names: the first index that answers yes, and the last index that answers no. They are neighbours, so finding either one finds both, and the pair is the whole boundary.

The walk is the halving walk from the previous row with one addition: it keeps the best answer it has seen instead of only narrowing. When the middle answers yes, that middle is a candidate for the first true, so it is remembered and the range moves below it. When the middle answers no, the answer must be above, so the range moves above. The remembered value is the boundary when the range is empty, because every candidate it skipped was on the wrong side of it.

## Why the pair is one boundary

Write the two readings next to each other and the symmetry is visible. The first true moves down after a yes and keeps the middle as its answer. The last false moves up after a no and keeps the middle as its answer. Both discard the half that cannot hold the boundary, both remember the last candidate that could, and both stop when the range is empty.

Because they are neighbours, `first true` is always `last false + 1` on the same predicate. That identity is the cheapest test of an implementation: run both walks over the same range and check that they agree. A program that gets one of them wrong usually disagrees with the other, which is why the row's own tests check the identity across every possible cut of a small range instead of only at one place.

## The two sentinels

The readings differ in the case where the boundary is outside the range. If nothing answers yes, the first true has no candidate to report, and the row reports one past the top of the range, which is the number of candidates. If everything answers yes, the last false has no candidate either, and the row reports one below the bottom, which is minus one. Those two values are not accidents: they are what an empty boundary means when it is read as an index, and they are what makes the empty case fall out of the same arithmetic as the ordinary case.

Reporting the sentinel rather than the nearest candidate is what keeps a missing answer from looking like a real one. A first true that returned the top of the range when nothing passed would be claiming a candidate that was tested and failed, and a caller that used it as an index would read the wrong entry without any error.

## The lesson

The demo runs one predicate, whether a candidate is at least three, over the range zero to seven. The first true is three and the last false is two, which is the pair the identity predicts.

The array part of the demo runs the same boundary on a sorted array of five values, one, two, two, two, five, with the target two. The first index whose value reaches two is one, the last index whose value is below two is zero, and the distance between the two boundaries is three, which is how many entries equal the target.

## What it costs

The work is the logarithm of the number of candidates, so a range of a billion costs thirty tests, and each test is one comparison. The space is a handful of numbers, because the range is never built.

## Where to read next

- [The two readings and their invariant](../explanations/bsb-readings.md)
- [Strict and non-strict comparisons](../explanations/bsb-strictness.md)
- [The three searches side by side](../comparisons/bsb-forms.md)
- [Search the false-to-true transition](../../patterns/lower-bound-first-true-partition.md)
- [Chapter 23](../README.md)
