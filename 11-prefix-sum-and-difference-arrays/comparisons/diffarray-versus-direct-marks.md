# The batch against the direct marks

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Two shapes for the same updates

The direct marks apply one update by walking its cells: cost O(length of the range), no setup, no extra array. The difference array writes two cells per update and rebuilds everything with one prefix walk: cost O(1) per update plus O(n) once, with O(n) space for the marks. The break-even is the size of the ranges: q updates of average span s cost O(q * s) directly against O(q + n) with the batch, so the batch wins as soon as the spans together would rewrite the array more than once.

## Where each side wins

- One short update on a large array: the walk touches only the covered cells, the batch still rebuilds all of `n`. Direct wins.
- Many updates, values read at the end: the batch turns each update into two writes and pays the rebuild once, which is what makes problems 3355 and 1589 feasible at their limits. Batch wins.
- A read after every update: the direct marks keep the array current, while the batch's marks are stale until the next prefix walk, and re-walking per read is worse than updating directly. Direct wins, and a task with many of both needs a dynamic structure instead.
- Updates that are not additive: the marks undo an addition with a subtraction, so operations without an inverse, such as taking a maximum over a range, do not batch this way. The direct walk, or a structure with its own proof, is the honest tool.

## The space cost is real

The marks array adds `n + 1` cells kept in `long`, eight bytes each. At the limits of problems 3355 and 1589, with `n` at 10^5, that is well under a megabyte. The rebuilt array is the result itself, so the lesson keeps both and never mutates the caller's input to save the copy.

![Diagram: the two methods](../diagrams/diffarray-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One update: walk its cells"] --> B
 B["Many updates: two cells each"] --> C
 C["One prefix walk rebuilds all"] --> D
 D["Read between updates: marks are stale"] --> E
 E["No inverse, no batch"]
```

</details>


## Measured against the tests

Every claim here is checked by oracles, not clocks. The test class applies thousands of random batches both ways and requires equal arrays, checks the three problem methods against per-index walks on small inputs, and runs the problem limits once to show the batch path completes them. The practice page lists exactly which official examples anchor each problem.
