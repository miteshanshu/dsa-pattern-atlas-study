# Writing a spiral one ring at a time

I will build a 4-by-5 layout. Coordinates decide where to write. next decides which number to write. Confusing those roles can make square-only tests pass while rectangles fail.

## Outer ring

Start top=0, bottom=3, left=0, right=4, next=0. The first value is next+1.

| Side | Coordinates in order | Values | Updated bound |
| --- | --- | --- | --- |
| Top | (0,0)..(0,4) | 1,2,3,4,5 | top=1 |
| Right | (1,4)..(3,4) | 6,7,8 | right=3 |
| Bottom | (3,3)..(3,0) | 9,10,11,12 | bottom=2 |
| Left | (2,0)..(1,0) | 13,14 | left=1 |

Fourteen cells are assigned. The remainder is rows 1..2, columns 1..3. Top-left belongs only to top. Bottom-left belongs only to bottom; left starts one row above it.

![Diagram: spiral placement trace](diagrams/spiral-placement-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["4 by 5: rows 0..3, columns 0..4"] --> B["Top values 1..5; top becomes 1"]
 B --> C["Right values 6..8; right becomes 3"]
 C --> D["Bottom values 9..12; bottom becomes 2"]
 D --> E["Left values 13..14; left becomes 1"]
 E --> F["Inner 2 by 3: rows 1..2, columns 1..3"]
 F --> G["Top 15..17; right 18; bottom 19..20"]
 G --> H["No left cells remain; all 20 assigned"]
```

</details>

[Editable source](diagrams/spiral-placement-trace.mmd).

## Inner rectangle

Top writes 15,16,17 at (1,1),(1,2),(1,3), then top becomes 2. Right writes 18 at (2,3), then right becomes 2. The bottom guard 2<=2 passes. Bottom writes 19 at (2,2) and 20 at (2,1), then bottom becomes 1. The left loop has no row from 1 down to 2. The next outer test fails because top 2>bottom 1.

```text
1   2   3   4   5
14 15  16  17   6
13 20  19  18   7
12 11  10   9   8
```

Exactly 20 assignments occurred. Reading this result clockwise gives 1..20. It is not a rotation of an input; there was no input matrix to rotate.

## Thin shapes expose missing guards

For 1-by-4, top writes all four positions. An unguarded bottom pass would revisit columns 2,1,0. Those are repeated positions, not an inner ring. The top/bottom guard must use top after its increment.

For 4-by-1, top writes the first position and right writes the remaining three. An unguarded left loop could revisit rows 2,1. Testing only squares misses this failure. Its guard must use right after its decrement.

A 1-by-1 result is written once by top. A 3-by-3 outer ring owns eight positions; the next top owns the center. The same logic handles odd and even shapes without separate center or parity branches.

## Arbitrary input sequence

For values[7,7,-1,0,9,9] and shape 2-by-3, positions 0..2 go across top, position 3 goes below top-right, and positions 4,5 go across bottom backwards. Output is [[7,7,-1],[9,9,0]]. The source stays unchanged. Equal values do not merge coordinate visits; source index is the identity that matters.

## Independent checking

The test oracle computes a coordinate's ring depth as its minimum distance from any edge. It calculates how many cells precede that ring, then the clockwise perimeter offset. It does not call the writer or repeat its four loops. All 1681 shapes through 40-by-40, including empty dimensions, are checked. Seeded full-int sequences, thin 100000-cell layouts and large rectangles add ownership and limit checks.

A reader/writer inverse test is useful but secondary. Two wrong walks could agree on one wrong permutation. Coordinate ranks anchor the expectation to the requested order.

[Pattern](../patterns/four-boundary-traversal.md) | [Source note](../04-arrays/notes/27-spiral-matrix.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
