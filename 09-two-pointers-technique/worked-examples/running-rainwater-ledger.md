# Running rainwater ledger, bounds before movement

[Chapter](../README.md) | [Repository](../../README.md)

A useful trace records the maximum summaries after their updates but before the branch. Otherwise the same number can refer to an old outside range in one row and an inclusive range in the next. This ledger follows only [the new core](../src/main/java/atlas/twopointers/RunningRainWater.java), not the differently timed native 42 loop.

## Six bars, total nine

Use [4,2,0,3,2,5]. Every right maximum below is 5. leftMax is 4 until the final index. The state before settlement is:

| left,right | Updated L,R | Settled index, depth, total |
| --- | --- | --- |
| 0,5 | 4,5 | 0,0,0 |
| 1,5 | 4,5 | 1,2,2 |
| 2,5 | 4,5 | 2,4,6 |
| 3,5 | 4,5 | 3,1,7 |
| 4,5 | 4,5 | 4,2,9 |
| 5,5 | 5,5 | 5,0,9 |

The independent full prefix maxima are [4,4,4,4,4,5]. Full suffix maxima are [5,5,5,5,5,5]. Their smaller values minus the bars give [0,2,4,1,2,0]. No previous depth is added again when a maximum rises. The total is a sum of six final contributions, not a single rectangle of width five.

## Twelve bars, total six

For [0,1,0,2,1,0,1,3,2,1,2,1], the full left maxima are [0,1,1,2,2,2,2,3,3,3,3,3]. The full right maxima are [3,3,3,3,3,3,3,3,2,2,2,1]. The depth profile is [0,0,1,0,1,2,1,0,0,1,0,0].

| left,right | Updated L,R | Settled index, depth, total |
| --- | --- | --- |
| 0,11 | 0,1 | 0,0,0 |
| 1,11 | 1,1 | 1,0,0 |
| 2,11 | 1,1 | 2,1,1 |
| 3,11 | 2,1 | 11,0,1 |
| 3,10 | 2,2 | 3,0,1 |
| 4,10 | 2,2 | 4,1,2 |
| 5,10 | 2,2 | 5,2,4 |
| 6,10 | 2,2 | 6,1,5 |
| 7,10 | 3,2 | 10,0,5 |
| 7,9 | 3,2 | 9,1,6 |
| 7,8 | 3,2 | 8,0,6 |
| 7,7 | 3,3 | 7,0,6 |

A stationary pointer may be read several times. That does not make time quadratic because exactly one pointer advances each iteration. The unresolved count starts at n and drops to zero. The diagnostic counts two reads per iteration, including repeated endpoint reads. Validation is a separate n reads.

## One asymmetric basin

For [5,4,1,2], the level above index 2 is 2, not 5. Right settles index 3 at depth 0 and index 2 at depth 1. It then sees height 4, raises its bound and adds zero. Finally index 0 is dry. A left-only running maximum would wrongly fill against a nonexistent right wall.

## A dry global peak

For peak split on [4,2,0,3,2,5], the first global maximum is index 5. Scan indices 0..4 from the left with left maximum 4, adding 0,2,4,1,2. No right-side columns remain and the peak adds zero. With repeated global peaks, choosing the first still works; the right scan handles any later equal peaks and the columns between them. On [3,0,3,0,3], both basins contribute 3.

## Check the implementation, not the picture alone

[The demo](../src/main/java/atlas/twopointers/RunningRainWaterDemo.java) prints the first table directly from the stated loop. [Tests](../src/test/java/atlas/twopointers/RunningRainWaterTest.java) compare detached depths and all four totals with a separate per-column scan. Empty, one-bar and two-bar inputs return zero. Full-int boundary walls around two zeros total 4294967294, which needs long. Neither the trace nor local tests claim an online submission.

## Visual explanation

![Diagram: running-rainwater-ledger](../diagrams/running-rainwater-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Terrain 4,2,0,3,2,5<br/>Right bound remains 5"] --> B["Index 0: L4, depth0, sum0<br/>Index 1: L4, depth2, sum2"]
 B --> C["Index 2: L4, depth4, sum6<br/>Index 3: L4, depth1, sum7"]
 C --> D["Index 4: L4, depth2, sum9<br/>Index 5: L5, depth0, sum9"]
 D --> E["Profile 0,2,4,1,2,0<br/>Sum9, original bars unchanged"]
```

</details>

[Editable diagram](../diagrams/running-rainwater-ledger.mmd).
