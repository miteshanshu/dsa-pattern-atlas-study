[Queue](../README.md) | [Repository root](../../README.md)

# Practice: A Maze and a Gene

## What the two problems ask

- 1926, Nearest Exit from Entrance in Maze, gives a grid of empty cells and walls plus an entrance cell, and asks for the fewest steps from the entrance to an empty border cell that is not the entrance, or `-1` when no such cell can be reached.
- 433, Minimum Genetic Mutation, gives a start gene, an end gene and a bank of genes, and asks for the fewest one-letter changes that turn the start into the end while every gene used comes from the bank, or `-1` when no such run of changes exists.

Both are answered by the walk this row teaches, one step per layer, with the answer read as a distance.

## Why they belong to this row

- In 1926 a step is a step to a neighbour cell, so the maze is an unweighted graph and the fewest steps are its distances.
- In 433 a change is one letter of a gene, so genes are nodes and a one-letter difference is a road, which is unweighted again.
- Neither needs a weight, a sorting step or a table of every pair, which is what makes them practice for this row rather than for a later one.

## How to approach 1926

- Queue the entrance, mark it seen, and keep a step counter that starts at zero.
- Take the queue's width, look at the four neighbours of every cell in it, and queue each empty unseen one.
- Test for the border when a cell is taken, and never for the entrance itself, because the entrance does not count as an exit.
- Answer the step count when a border cell is taken, and answer `-1` when the queue empties with no border cell found.

## How to approach 433

- Answer `-1` at once when the end gene is not in the bank, because a gene outside the bank can never be used.
- Queue the start gene with a count of zero, and treat the bank as the list of genes still to be searched.
- For each gene taken, offer every unused bank gene one letter away, mark it, and queue it.
- Answer the count when the end gene is taken, and answer `-1` when the queue empties.

## What the tests check

- All three official examples of 1926, which answer 1, 2 and -1.
- An entrance beside a border cell, an entrance with a border cell above it, and a one-cell maze, which answer 1, 1 and -1.
- A maze cut in two by walls, which answers -1.
- Both official examples of 433, which answer 1 and 2.
- An empty bank, a bank without the end gene, a start equal to the end, and a bank that needs four changes, which answer -1, -1, 0 and 4.
- Bad input of both: a null gene, a short gene, a gene with a letter that is not a base, a null bank, a bank gene of the wrong length, a null maze, an empty maze, a ragged maze, an entrance out of range and an entrance that is a wall, all refused.

## What to say about the cost

- Both take each cell or each gene at most once, so both are linear in the size of what they search.
- 1926 holds one seen flag per cell and a queue no wider than one ring of the maze.
- 433 compares a gene taken with every unused gene in the bank, so it costs the bank's length for each gene taken.
- Neither sorts anything and neither builds a table of distances between pairs.

![Diagram: a maze and a gene, one walk](../diagrams/sp-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1926 walks to a border"]
 A --> B["433 counts letter steps"]
 B --> C["Both read a distance"]
```

</details>
