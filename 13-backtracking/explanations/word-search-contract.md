# What the lesson code promises

[Backtracking](../README.md) | [Repository root](../../README.md)

## The methods

The lesson class holds four entry points. One answers whether the word can be spelled, one counts the spellings, one returns the counters of a whole walk, and one draws the board as text.

The walk visits every start cell that holds the first letter, marks it, and then extends the word one letter at a time. The counters are the number of paths found, the number of calls, the deepest number of cells on one attempt and the number of accepted moves.

## The limits

The board is any grid of letters with at least one row and one column, and every row must have the same length. The word must be non-empty. A null board, a ragged board or an empty word is refused rather than answered, because an empty answer would hide a mistake in the caller's input.

The walk never changes the board it was given. The visited matrix is its own, so a caller can walk the same board again and get the same answer.

![Diagram: What a call promises](../diagrams/word-search-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A grid of letters"] --> B["Every row the same length"]
 B --> C["A word that is not empty"]
 C --> D["Found, paths, calls, depth and work"]
 D --> E["The board is unchanged"]
```

</details>

## What is not promised

The sequence of the spellings is not part of the promise; it follows the order of the moves. The existence form answers only yes or no and does not say how many spellings there are. The count form keeps no paths, so it is the form to use when the answer is only how many.

## The practice classes

The three practice classes carry their own promises. The smoother answers a new grid of averages and refuses a null grid or a ragged one. The flow class answers the cells that reach both oceans and refuses a null grid. The obstacle class answers the fewest steps with at most k walls removed, answers minus one when no path exists, and refuses a null grid or a negative k.
