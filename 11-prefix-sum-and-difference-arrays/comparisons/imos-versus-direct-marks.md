# The Imos sweep against direct marks

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Two shapes for the same updates

The direct way applies one update by visiting every point of its range: cost O(length), no setup. The Imos method writes two marks per update and rebuilds everything with one running sum: cost O(1) per update plus O(axis length) once, with O(axis length) space for the marks. The break-even is the painted length: q updates of average length a cost O(q * a) directly against O(q + m) with the batch, so the batch wins as soon as the ranges together would repaint the axis more than once.

## Where each side wins

- One short range on a long axis: the direct walk touches only the painted points. Direct wins.
- Many ranges, answers read at the end: this is problem 2848 on a long number line and problem 1674 at its limits, where up to `5 * 10^4` pairs each price a range of up to `2 * 10^5` sums. Painting is up to `10^10` writes; the batch is `2 * 10^5` marks and one sweep. Imos wins.
- A read after every update: the marks are stale until the next sweep, and re-sweeping per read is worse than painting. Direct wins, and a task with many of both needs a dynamic structure.
- A tiny axis: problem 2848 has at most one hundred points and one hundred cars, so painting would also be fast. The lesson uses the sweep because it is the shape the harder problems need, and says so.
- A wrapped axis: the direct walk must reduce an index mod `n`, and the batch splits the range once. Both are correct; the split keeps the sweep a single pass.

## The space cost is real but small

The marks array adds one cell beyond the axis. At the limits of problem 1674 the axis has `2 * 10^5 + 3` cells, under one megabyte in `int`, and problem 798 has `10^5 + 1`.

![Diagram: the two methods](../diagrams/imos-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One short range: paint its points"] --> B
 B["Many ranges: two marks each"] --> C
 C["One sweep prices all points"] --> D
 D["Read between updates: marks are stale"] --> E
 E["Wrapped axis: split once"]
```

</details>

## Measured against the tests

Every claim here is checked by oracles, not clocks. The test class applies thousands of random batches both ways and requires equal values, checks the three problem methods against direct walks on small inputs, and runs the problem limits once to show each completes. The practice page lists exactly which official examples anchor each problem.
