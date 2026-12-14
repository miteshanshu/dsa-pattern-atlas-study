# Word Search

[Backtracking](../README.md) | [Repository root](../../README.md)

## The row and what it asks

The row of the PDF is Word Search and its technique is Grid DFS + Backtracking. The board is a grid of letters, one word is given, and the question is whether the word can be spelled along a path that moves up, down, left and right and never uses one cell twice.

The lesson board is three rows by four columns:

```text
A B C E
S F C S
A D E E
```

It is the board of the published problem. The word A B C C E D can be spelled along one path, and the walk makes seven calls, reaches a depth of six cells and accepts five moves. The word S E E can be spelled too, in five calls at a depth of three, and A B C B cannot, in four calls. Two cells hold the first letter A, so the walk tries two starts and only the first of them reaches the end of the word.

![Diagram: Word Search](../diagrams/12-word-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A start cell holds the first letter"] --> B["Mark the cell"]
 B --> C["Look at the four neighbours"]
 C --> D["A neighbour holds the next letter"]
 D --> E["Enter it and mark it"]
 E --> F["Clear the mark on the way out"]
```

</details>

## Why the mark and the undo

The word may not reuse a cell, so the walk has to know which cells the word being built already stands on. The mark is that knowledge: it is set when the walk enters a cell and cleared when it leaves, so at every point it holds exactly the cells of the current attempt.

The undo is what lets one cell serve several attempts. The board is small and letters repeat, so the same cell belongs to many candidate paths; a mark that stayed set after a failed attempt would refuse every later path through that cell. The tests compare the walk against a reference that carries the used cells as one bit mask, and the two agree on every random board they are given.

## The four moves and their order

The walk tries down, right, up and left, in that order, which is why the path it finds first is not necessarily the path a reader would draw by hand. The order does not change whether the word can be spelled; it changes the sequence of the calls and the path that a listing form would print first.

## Three questions from one walk

The lesson answers three questions with one walk. The existence form stops at the answer as a yes or a no, the count form adds one for every path that spells the word, and the path form keeps the strings. All three mark and unmark the same cells in the same order, so the work is the same tree and only what is kept differs.

## Cost

The walk tries every simple path that starts at a cell holding the first letter, so its work is bounded by the number of such paths times the length of the word, and the memory is the visited matrix, the word index and the recursion, whose depth is at most the number of cells. A board of twelve cells is small enough to follow by hand; a board with one letter everywhere has far more paths, which is why the reference keeps its mask to twenty four cells and the lesson keeps to small boards.

## What to read next

The [invariant](../explanations/word-search-invariant.md) page argues why every spelling appears once, the [contract](../explanations/word-search-contract.md) page states what the lesson code promises, and the [comparison](../comparisons/word-search-search-forms.md) page puts the four forms side by side. The [ledger](../worked-examples/word-search-ledger.md) follows the lesson board through the walk cell by cell.
