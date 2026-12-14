[Backtracking](../README.md) | [Repository root](../../README.md)

# Why every cut appears once

## The claim

The walk records every cut whose pieces are all palindromes, and it records each such cut once.

Both halves follow from where the test sits. A piece is taken only when it reads the same both ways, so every list the walk builds is a cut of a prefix of the text into palindromes. And a cut is followed exactly: at each step the walk tries the piece that cut uses next, and that piece passes the test, because the cut is made of palindromes.

![Diagram: One cut, one route](../diagrams/palindrome-partition-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A cut into palindromes"] --> B["Its first piece starts at zero"]
 B --> C["The walk tries that length"]
 C --> D["The piece passes the read"]
 D --> E["The next piece starts where it ended"]
 E --> F["So the cut is recorded once"]
```

</details>

## Why there is only one route to a cut

A cut is a sequence of pieces, and a sequence of pieces is a sequence of end positions. The walk chooses one end position per call, so a cut is the record of the choices that produced it and there is no second route to the same sequence. This is where the row differs from a search over arrangements: the pieces keep their order, so no two different choice sequences give the same cut.

## Why no dead branch is entered

The test runs before the call, so a piece that fails never becomes part of a partial cut. Every call the walk makes stands on a prefix that can still be completed or has just been completed, and the leaves of the tree are exactly the cuts. A reader can check this on the lesson text: the walk never holds the list a | ab, because ab is refused before it is added.

## What this does not cover

The argument says nothing about the order of the cuts, which follows the order of the piece lengths. It says nothing about how many cuts a text has, which is the count form's question. And it says nothing about the cost, which is the number of pieces examined and grows with the number of starts and lengths rather than with the number of cuts.
