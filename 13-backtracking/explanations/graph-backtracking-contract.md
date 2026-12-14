[Backtracking](../README.md) | [Repository root](../../README.md)

# What the lesson code promises

## The class and its one walk

The lesson class is MColour, and its work is done by one method:

- search(vertices, edges, colours) returns a result object that carries the first colouring it found, or nothing, together with the counters of the walk.
- exists(vertices, edges, colours) answers the row's question as a boolean.
- first(vertices, edges, colours) returns the first colouring, or null when there is none.
- chromaticNumber(vertices, edges) raises the number of colours from one upwards and returns the first number that works.
- proper(colouring, edges) tests a colouring against the edges.

The reference class is ColourOracle2, which writes every assignment of colours as one number and keeps the proper ones, and answers the same two questions by scanning.

## The counters and what each one means

- calls is the number of times the walk entered a vertex, including the entry that finds every vertex coloured.
- placements is the number of colours that the rule allowed and the walk placed.
- refusals is the number of candidates the rule removed.
- backtracks is the number of placements the walk took back.
- depth is the largest number of vertices that held a colour at the same time.

The counters are facts about one run, not estimates. The demo prints them for the three lesson graphs, and the ledger page reads them one call at a time for the ring.

## The inputs it refuses

The class refuses a graph with no vertices, a graph above ten vertices, a number of colours below one or above four, a missing edge list, an edge that names one vertex twice, and an edge that names a vertex outside the graph. Each of these throws an argument error rather than returning a quiet answer, because a silent answer to a malformed graph would be wrong in a way a reader could not see.

The ten vertex limit is the class's own, not the problem's. It keeps the exponential search and the recursion depth small enough to read, and it is stated here so that a reader who wants a larger graph knows to change the limit deliberately.

## What the answer is

A colouring is an array of colours, one per vertex, numbered from one. The result object hands back a copy, so a caller that edits the array cannot change what the class recorded, and a second call returns the same array again.

The minimum number of colours is found by scanning from one upwards, so it costs one search per number tried. For the ring the scan stops at two, for the triangle at three, and for the complete graph on four vertices at four.

## The three practice classes

The row's three practice problems have their own classes, and they keep their own promises:

- SplitFibonacci answers the split of a digit string into a growing sequence, and an empty list when there is none.
- DistanceSequence answers the largest arrangement of the pairs, and the array is always full.
- VisibleSticks answers a count modulo one billion and seven, and zero when the count of visible sticks cannot happen.

## How the promises are checked

Twelve JUnit methods hold the class to these promises. They check the three lesson graphs with their colourings, calls, placements, refusals, undos and depth, check every recorded colouring against the edges and for one colour per vertex, compare the walk with the reference on the ring, the triangle, the complete graph and a path of five vertices at one to three colours, check the first colouring and the empty graph, check each refused input, and check that a caller's array comes back unchanged. The three practice classes are checked against the official examples and against their own references.

![Diagram: What a call promises](../diagrams/graph-backtracking-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["search returns a result"] --> B["The colouring or nothing"]
 B --> C["Five counters of one run"]
 C --> D["A copy, not the record"]
 D --> E["Refused inputs throw"]
```

</details>

## What the class does not promise

It does not promise that the first colouring is the smallest in any order other than the order the walk tries the colours, and it does not promise a bound better than exponential on the number of calls. It does not promise anything about graphs above ten vertices, because it refuses them. Those limits are the honest shape of the technique in this row.
