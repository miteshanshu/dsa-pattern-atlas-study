# Ledger for the lesson board

[Backtracking](../README.md) | [Repository root](../../README.md)

## The board

Three rows and four columns, and the letters are the ones of the published problem:

```text
row 0: A B C E
row 1: S F C S
row 2: A D E E
```

Two cells hold the first letter A, at row 0 column 0 and at row 2 column 0. The walk tries both.

![Diagram: Ledger of the lesson board](../diagrams/word-search-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two cells hold A"] --> B["Try the first one"]
 B --> C["The word runs to the last letter"]
 C --> D["Count the spelling"]
 D --> E["Try the second start"]
 E --> F["It dies at the first letter"]
```

</details>

## The spelling of A B C C E D

The first start at row 0 column 0 takes A, then B to its right, then C, then the C below it, then the E below that, then the D to its left. In the move letters of the walk that is R R D D L.

The walk accepts five moves, so its work counter reads five, and its depth reads six, which is the length of the word. The second start at row 2 column 0 finds no B beside it, so it adds one call and no path.

## The counters

One walk over the whole board for A B C C E D makes seven calls, one for each start cell and one for each accepted move, and finds one spelling. For S E E the walk makes five calls, accepts three moves and reaches a depth of three. For A B C B it makes four calls and finds nothing: the two A starts each accept one move and then run out of letters.

The calls are not the number of cells the walk looks at. A neighbour that holds the wrong letter is refused before it is entered, so it costs a look and no call, which is why the work counter is smaller than the number of neighbours examined.

## What the ledger shows

The numbers move with the board and the word. A word whose first letter appears once has one start, and a word that shares letters with the board has many partial attempts that die early. The count form is the one that lets a reader check the number by hand, which is why the lesson uses it as the evidence for the other forms.
