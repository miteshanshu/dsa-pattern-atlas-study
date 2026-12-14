# The practice route

![Diagram: the two practice routes](../diagrams/icv-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[763 Partition Labels] --> B[Last position of each letter]
    B[Last position of each letter] --> C[Stretch ends at the furthest last]
    C[Stretch ends at the furthest last] --> D[Cut a part when the walk reaches it]
    D[Cut a part when the walk reaches it] --> E[1306 Jump Game III]
    E[1306 Jump Game III] --> F[Stack of reachable indexes]
    F[Stack of reachable indexes] --> G[A reachable zero answers true]
```

</details>

## 763. Partition Labels

A string, and the largest number of parts so that no letter appears in two of them. The last position of each letter turns the string into ranges, and the stretch grows to the furthest last position of the letters it holds; when the walk reaches that position a part is cut.

[The solution](../solutions/partition-labels-763.md)

## 1306. Jump Game III

An array and a start index, and whether a zero can be reached by jumping by the value at each index. The reachable indexes are a set rather than a stretch, so this is a walk over positions with a mark per index rather than a count of rounds.

[The solution](../solutions/jump-game-iii-1306.md)

## Why these two

Every canonical coverage problem the chapter would reach for is already used by an earlier row: 45 and 55 are Jump Game and Jump Game II, 1024 is Video Stitching, 1326 is the taps problem, and 757, 646 and 1851 are used as well. So the picks carry the row's reading in two shapes instead. 763 is the range reading with the ends taken from letter positions, which is the same stretch grown over ranges. 1306 is the contrast the guide names: a rule with holes, where the reachable set is not a stretch and the count of rounds does not apply, so a mark per index and a stack are needed. Both are free and both are new to the atlas.

## Where to read next

- [The array reading](../explanations/icv-jumps.md)
- [The range reading](../explanations/icv-clips.md)
- [Greedy Range Expansion](../../patterns/greedy-range-expansion.md)
