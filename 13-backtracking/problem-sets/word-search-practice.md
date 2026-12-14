# Practice set for Word Search

[Backtracking](../README.md) | [Repository root](../../README.md)

## The three problems

- LeetCode 661, Image Smoother, easy. Every pixel is replaced by the average of the pixels in its three by three neighbourhood, counting only the neighbours inside the image. The walk reads a neighbourhood and keeps no mark.
- LeetCode 417, Pacific Atlantic Water Flow, medium. Water flows from a cell to a neighbour of no greater height, and the answer is the cells whose water reaches both the top or left edge and the bottom or right edge. The search runs inward from each coast over a mark that is set once and never cleared.
- LeetCode 1293, Shortest Path in a Grid with Obstacles Elimination, hard. The fewest steps from the top left cell to the bottom right cell when at most k walls may be walked through. The search carries the walls left in the state instead of a mark.

All three are free problems and none of them appears in either repository before this row.

## Why these three

The row's technique is a grid walk with a mark and an undo. The first problem uses the grid walk and no mark, because every cell is answered once and nothing is refused. The second uses a mark that is never cleared, because the question is which cells one coast can reach. The third uses neither, because the state that has to be remembered is the walls left and not the cells used.

![Diagram: Practice route](../diagrams/word-search-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["661 average the neighbours"] --> B["417 flow from each coast"]
 B --> C["1293 count the walls left"]
 C --> D["Each one changes the state"]
```

</details>

## What each solution keeps

The smoother walks the neighbourhood of every cell and divides by the number of neighbours inside the image. The flow class walks inward from both coasts, refusing a cell lower than the one it came from, and keeps two marks, one per ocean. The obstacle class keeps a queue of states and, for each cell, the most walls that ever reached it, so a state is dropped when a better one has already arrived.

## Honest limits

None of the three carries the row's undo. The smoother has no mark at all, the flow class marks a cell once and never clears it, and the obstacle class keeps a number per cell instead of a matrix. A reader who wants the undo has to read the lesson page and the ledger, where the walk is shown with its mark and its clear.

The follow-up the lesson does not solve is the version of the board that asks for every word of a dictionary at once, which belongs to a trie and not to this row.
