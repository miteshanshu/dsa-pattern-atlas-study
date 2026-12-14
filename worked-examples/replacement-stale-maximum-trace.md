# When a stale maximum still gives the right length

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## AABABBA with one replacement

Use uppercase English units and k=1. A range is half-open. The exact witness `[0,4)` is `AABA`: it has three A units, so changing its B costs one. The historical method reports length four too, but its final live range is different. That distinction is the point of this trace.

![Diagram: When a stale maximum still gives the right length](../05-strings/diagrams/replacement-stale-maximum-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[AABA has three A units] --> B[One edit makes width four valid]
 B --> C[Next B makes width five overflow]
 C --> D[Remove A and retain ABAB]
 D --> E[Historical high stays three]
 E --> F[True cost is two not one]
 F --> G[Old length witness is still valid]
```

</details>

[Editable source](../05-strings/diagrams/replacement-stale-maximum-trace.mmd).

## Historical scan, every right endpoint

Start left=0, high=0, best=0. At right 0, add A: counts A=1, high=1, range `[0,1)`, relaxed cost zero. Record length one.

At right 1, add A: A=2, high=2, `[0,2)`, cost zero. Record length two.

At right 2, add B: A=2 B=1, high=2, `[0,3)`, cost one. Record length three.

At right 3, add A: A=3 B=1, high=3, `[0,4)`, cost one. Record length four. This is a real witness.

At right 4, add B: A=3 B=2, width five, high=3, relaxed cost two. Remove the A at index 0. The retained range is `[1,5)`, `ABAB`, counts A=2 B=2. Width is four and high stays three. Relaxed cost is one, but true cost is two. Best stays four; no growth is recorded.

At right 5, add B: counts A=2 B=3, high=3, provisional width five again costs two. Remove A at index 1. Retain `[2,6)`, `BABB`, counts A=1 B=3. Width four is truly valid. Best is unchanged.

At right 6, add A: counts A=2 B=3, high=3, provisional width five overflows. Remove B at index 2. Retain `[3,7)`, `ABBA`, counts A=2 B=2. Width is four, relaxed cost one, actual cost two. Length four is still correct because of the earlier witness; these final positions would be wrong.

## Exact scan differs at the first stale point

At right 4 the exact method removes A at index 0, recomputes maximum two, sees width four still costs two and removes A at index 1 too. It keeps `[2,5)`, `BAB`, of width three and true cost one. At right 5 it can extend to `[2,6)`, `BABB`, width four, but strict improvement leaves the earlier `[0,4)` record unchanged. At right 6 it shrinks until actual validity returns. It never records an invalid range.

## What this example proves and what it does not

The example disproves the claim that the historical live range is always valid. It illustrates why strict record updates preserve an earlier valid length. It is not a correctness proof for every string; the [record-growth proof](../patterns/replacement-frequency-window.md) supplies that. Tests separately compare both results with exhaustive target-letter enumeration and check the actual cost of every exact returned range.

Revision: reconstruct both removals at right 4. State which count is live and which is historical. Explain why the right answer length does not authenticate the final live positions. For official examples and original solution see [practice](../problem-sets/replacement-window-practice.md).
