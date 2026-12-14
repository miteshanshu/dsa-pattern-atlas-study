# The row's practice pair

[The row itself](../notes/08-flood-fill.md) · [Chapter 24](../README.md)

![Diagram: the practice pair](../diagrams/flood-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["A grid of open and closed cells"] --> B["Which regions are trapped?"]
    A --> C["How many cells are trapped?"]
    B --> D["130: capture them"]
    C --> E["1020: count them"]
```

</details>

## 130 Surrounded Regions

A board of X and O, and the question of which O regions are surrounded, where a region is surrounded when none of its cells lies on the edge. The answer is written into the board itself: a captured region becomes X and nothing is returned.

The route is the border walk followed by one pass. Walking in from the edge marks every O the outside reaches, so the O cells still standing afterwards are exactly the enclosed ones, and the pass turns them to X while putting the marked cells back to O.

The statement's first board captures the middle block and keeps the single cell at the bottom left, because that cell lies on the edge. Its second board is a single X, which nothing changes.

## 1020 Number of Enclaves

A grid of ones and zeros, and the question of how many land cells cannot walk off the boundary. The route is the same border walk, marking what the edge reaches, and then a count of the land still standing.

The statement's first grid answers three, the three cells of the enclosed block, and its second answers none, because every land cell there can reach the edge. That pair is worth reading twice: the same shape of grid, two different answers, and the difference is whether a path of land reaches the boundary.

## Why the pair is these two

Both problems are the border walk, and they differ in what they do afterwards, which is the distinction the row teaches. One writes the answer into the grid and the other counts it, and a reader who can do both has the technique rather than one problem.

The row's namesake problem, 733 Flood Fill, was already spent by an earlier row of the atlas, so this pair is the row's own ground rather than a repeat of the recolour alone.

## What to check before submitting

The mark colour must be a value the board cannot hold. A board of X and O cannot hold a hash, which is why the row's code uses one, and a grid of ones and zeros cannot hold a two.

The capture problem returns nothing, so the board must be changed in place, and a solution that builds a new board and returns it fails. The count problem returns a number and must leave no mark behind in the answer, which is automatic because it counts before it returns.
