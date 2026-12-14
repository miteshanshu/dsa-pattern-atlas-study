# Shrinking boundaries or expanding legs?

Two problems can draw a spiral and need different state. I ask where the walk begins and whether completed cells leave one rectangle. That is more useful than recognizing the picture alone.

![Diagram: shrinking vs expanding spirals](diagrams/shrinking-vs-expanding-spirals.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A{"Which spiral contract?"} --> B["Outside corner start; complete sides retire"]
 A --> C["Inside start; walk may leave and reenter"]
 B --> D["Four shrinking bounds"]
 D --> E["Read existing values or write fresh cells"]
 C --> F["Position, direction, growing leg length"]
 F --> G["Lengths 1,1,2,2,3,3; record only in-grid positions"]
 E --> H["Remaining rectangle shrinks to empty"]
 G --> I["Square rings expand until all grid cells recorded"]
```

</details>

[Editable source](diagrams/shrinking-vs-expanding-spirals.mmd).

## Reading and writing a bounded order

Problem 54 reads an existing rectangle clockwise from top-left. Problem 59 writes a fresh numbered square in the same order. Both retire complete outside sides. Four bounds work because the remainder stays rectangular after every side.

Only the action at a coordinate differs. Reading appends a source value; generation assigns a fresh output value. fromOrder assigns a supplied sequence instead. Neither operation is matrix rotation, which moves existing values according to another coordinate mapping and has its own source row.

The existing GridWalks reader is reused. SpiralLayouts adds a writer with dimension and length checks. Distinct contracts are clearer than hiding all possible operations behind a boolean mode. The reader keeps source rows unchanged; the writer allocates new independent rows.

## Visited simulation and recursion

Direct simulation remembers direction and a seen table. Four bounds compress that table because retired cells have structure. Both take linear time on positive rectangles. The improvement is auxiliary storage, not fewer visits. Java row validation/allocation still matters when there are zero columns, so public methods cost O(R+N).

Recursive peeling handles an outer ring and recurses inside. Removing two rows and columns is an additive reduction, not halving. Stack depth is O(min(R, C)); Java does not remove it for free. An iterative loop needs only constant scalar state beyond output. Complete peels plus a separate final row/column can work, but mixing that design's endpoints with immediate updates is dangerous.

## Interior expanding walk

Problem 885 starts inside facing east and continues outside the matrix. Its unvisited cells do not remain one shrinking rectangle. Retiring an input edge would discard coordinates that the walk has not reached yet.

Use lengths 1,1,2,2,3,3, rotating east, south, west, north. Each length serves two legs. Position advances on every step; only recording is conditional on being in-grid. Stop when all N valid coordinates have been recorded. [ExpandingSpiral.java](../04-arrays/src/main/java/atlas/arrays/ExpandingSpiral.java) implements this separate model under the current official 1..100 dimension domain.

The infinite path traces successive square rings around its start. Each integer coordinate lies on one ring and appears once. The finite rectangle is therefore eventually covered without a seen table. Filtering removes outside coordinates from output, not from movement.

Let D=max(R, C). With an in-grid start, every cell lies within square radius D-1, so simulated steps are O(D²). This is not generally `O(R * C)`. On a 1-by-C row, the walk spends many steps outside while expanding to its far end. Quadratic movement can produce only C outputs. Coordinates use O(N) returned storage and O(1) additional state; direction arrays have fixed length.

## Choice table

| Contract | State | Time | Additional state beyond output |
| --- | --- | --- | --- |
| Primitive clockwise reader | Four shrinking bounds | O(R+N) | O(1) |
| Fresh rectangular writer | Four shrinking bounds | O(R+N) | O(1) |
| Direct visited reader | Position, direction, seen | O(R+N) | O(R+N) |
| Recursive bounded peel | Bounds per call | O(R+N) | O(min(R, C)) stack |
| Interior-start walk outside grid | Position, direction, growing legs | O(max(R, C)²) | O(1) |

The problem 54 List adapter obtains a primitive array before boxing it. That temporary array is O(N) additional storage beyond the returned list. It does not inherit the primitive reader's exact auxiliary bound.

## Other orders are new contracts

Reversing clockwise output starts at its last inner coordinate. Counterclockwise from top-left starts down the left side. Neither is ordinary reverse row order. If start or direction changes, trace a 2-by-3 rectangle and derive ownership again.

Choose shrinking bounds for 54 and 59, and reject that template for 885. For obstacles or holes, get a precise traversal definition first. Neither full rectangular peeling nor unrestricted square rings automatically fits.

[Practice](../problem-sets/spiral-contracts.md) | [Pattern](../patterns/four-boundary-traversal.md) | [Source note](../04-arrays/notes/27-spiral-matrix.md) | [Root](../README.md)
