# A square turn, one write at a time

Use labeled values so every mistake is visible. Start with [[1,2,3],[4,5,6],[7,8,9]]. The destination is [[7,4,1],[8,5,2],[9,6,3]]. A transpose-based method and a cycle-based method must agree on that destination even though their intermediate states do not match.

![Diagram: square turn trace](diagrams/square-turn-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Top 1 saved"] --> B["Left 7 enters top"]
 B --> C["Bottom 9 enters left"]
 C --> D["Right 3 enters bottom"]
 D --> E["Saved 1 enters right"]
 E --> F["Next cycle moves 2,6,8,4"]
 F --> G["Center 5 stays fixed"]
```

</details>

## First cycle in the outer layer

Set first 0, last 2, column 0, offset 0. Save top 1. The following rows describe the state after each write, with slashes separating matrix rows.

| Action | Matrix after the write | Old value still needed |
| --- | --- | --- |
| Save top 1 |1,2,3 /4,5,6 /7,8,9|1 is safe in temporary storage |
| Left 7 enters top |7,2,3 /4,5,6 /7,8,9| Old left 7 was read before overwrite |
| Bottom 9 enters left |7,2,3 /4,5,6 /9,8,9| Old bottom 9 was read before overwrite |
| Right 3 enters bottom |7,2,3 /4,5,6 /9,8,3| Old right 3 was read before overwrite |
| Saved 1 enters right |7,2,1 /4,5,6 /9,8,3| The corner cycle is complete |

Repeated values in an intermediate state are normal. They are temporary copies while the saved top preserves the one old value no longer in its original cell. Correctness is about the completed cycle, not every intermediate matrix retaining a one-to-one value placement.

## Second cycle

Now column 1 gives offset 1. The positions are top (0,1)=2, right (1,2)=6, bottom (2,1)=8, left (1,0)=4. Save 2, then move 4 to top,8 to left,6 to bottom and 2 to right. The final matrix is 7,4,1 /8,5,2 /9,6,3.

Stop before column 2. That corner already belonged to the first cycle. There is no second layer with side length at least 2. The center 5 remains fixed.

## Transpose-based trace

Transpose swaps (0,1) with (1,0), then (0,2) with (2,0), then (1,2) with (2,1). The result is 1,4,7 /2,5,8 /3,6,9. Reverse the values inside each row to obtain 7,4,1 /8,5,2 /9,6,3. The main diagonal remains unchanged during transpose but can move during row reversal.

## Negative turn counts and rectangular output

The fresh square helper interprets -1 as three clockwise turns, equivalent to one counterclockwise turn. On [[1,2],[3,4]], it returns [[2,4],[1,3]]. It normalizes using floorMod instead of negating the count, so Integer.MIN_VALUE is valid.

A fresh rectangular clockwise copy of [[1,2,3],[4,5,6]] is [[4,1],[5,2],[6,3]]. Its shape changed from 2-by-3 to 3-by-2. The original rows and values are unchanged. The in-place square methods reject this shape before any write.

## Actual demo

From the repository root, run `mvn verify`, then `java -cp 04-arrays/target/classes atlas.arrays.MatrixTurnsDemo`. Its actual output is:

```text
transpose/reverse: [[7, 4, 1], [8, 5, 2], [9, 6, 3]]
layers: [[7, 4, 1], [8, 5, 2], [9, 6, 3]]
rectangular copy: [[4, 1], [5, 2], [6, 3]]
minus one turn: [[2, 4], [1, 3]]
rotation matches: true
```

No timing comparison is implied.

Read [the main lesson](../04-arrays/notes/28-matrix-rotation.md), [transpose and reverse](../patterns/transpose-and-reverse.md), [layer cycles](../patterns/layer-by-layer-rotation.md) and [practice](../problem-sets/matrix-turn-contracts.md).
