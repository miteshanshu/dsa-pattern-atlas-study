[Backtracking](../README.md) | [Repository root](../../README.md)

# Four readings of a tour

A knight's tour can be read in four ways. They answer different questions, and the row uses all four.

## The plain walk

The plain walk tries the eight moves in the order the move list gives them, places a knight, and takes the placement back when a branch dies. It is the honest baseline: no ordering, no cleverness, and the same tree as the ordered walk.

On the five by five board from the corner it answers yes after eight thousand eight hundred and forty calls and eight thousand eight hundred and fifteen undos. On the four by four board it answers no after two thousand two hundred and twenty three calls, which is the whole tree.

## The ordered walk

The ordered walk tries the moves in the order of the fewest onward moves from where they land. It is the row's technique, and it answers the same question as the plain walk with the same tree and a different order.

On the five by five board it answers yes in twenty five calls with no undo. On the four by four board it answers no in the same two thousand two hundred and twenty three calls as the plain walk, because a no has to visit the whole tree whichever order it is visited in.

## The validator

The validator does not search. It takes a filled board, reads where the knight stood at each move, and checks every step against the eight moves. It answers whether a given grid is a tour, in one pass over the squares.

That is the reading problem 2596 asks for, and it is the cheapest of the four because it never builds a partial tour.

## The count

The count asks how many tours the board has, which needs the whole tree and not the first answer. On the five by five board from the corner there are three hundred and four.

Counting is the expensive reading, because it visits every leaf. It is worth having as a reference, since a count of zero and an existence answer of no must agree.

## Which reading to pick

- For whether a tour exists, either walk answers, and the ordered walk usually answers sooner.
- For which tour, the ordered walk hands back the first one it finds, which depends on the order.
- For whether a given grid is a tour, the validator is the reading, and it is linear in the squares.
- For how many tours there are, the count is the reading, and it visits every leaf.

![Diagram: Four readings of a tour](../diagrams/knight-tour-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One board"] --> B["Plain walk: exists"]
 B --> C["Ordered walk: sooner"]
 C --> D["Validator: is this a tour"]
 D --> E["Count: how many tours"]
```

</details>

## What the four share

All four use the same eight moves and the same board. None of them needs the squares to be labelled in any particular way, and none of them changes when the board is turned. That is why the row's lesson can use a four by four board with no tour and a five by five board with one: the readings still differ on them.
