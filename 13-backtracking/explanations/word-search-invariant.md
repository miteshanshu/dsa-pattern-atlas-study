# Why every spelling appears once

[Backtracking](../README.md) | [Repository root](../../README.md)

## The claim

The walk finds every path that spells the word and never builds a path that does not. It counts each spelling once, where a spelling is the sequence of cells the word stands on.

Both halves follow from the mark. A cell is entered only when it holds the next letter and carries no mark, so every partial path the walk builds spells a prefix of the word on distinct cells. And a path that spells the word is followed exactly: at each step the walk tries the cell that path uses, and that cell is unmarked at that moment, because the path has not used it yet.

![Diagram: One spelling, one route](../diagrams/word-search-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A spelling of the word"] --> B["Its first cell is a start"]
 B --> C["Each next cell is unmarked"]
 C --> D["The walk takes that cell"]
 D --> E["The mark holds the path so far"]
 E --> F["So the spelling is found once"]
```

</details>

## Why there is only one route

A spelling is a sequence of cells, and the walk takes the cells in the order the spelling gives them. There is no second route for the same sequence, because a route is that sequence. That is what the visited matrix buys: without it the same cells could be walked in a different order and the count would grow.

## Why the undo cannot lose a spelling

The mark is cleared when the walk leaves a cell, so the matrix always describes the current attempt and nothing else. When the walk returns from a failed branch the state is exactly what it was before that branch, so the next branch starts clean. If the mark were left set, a later spelling that shares a cell with the failed branch would be refused, which is the failure the tests look for.

## What this does not cover

The argument says nothing about the order of the answers, which follows the order of the moves. It says nothing about how many spellings a board has, which is the count form's question. And it says nothing about the cost of the walk on a large board, where the number of simple paths grows very fast.
