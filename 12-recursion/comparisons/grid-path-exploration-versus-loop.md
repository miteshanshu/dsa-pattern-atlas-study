# The recursion and a loop with a stack

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: the methods](../diagrams/grid-path-exploration-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Recursion: the call stack holds the cells"] --> B
 B["Loop: our own stack holds the cells"] --> C
 C["Same region sizes on every grid"] --> D
 D["A queue finds a shortest path"] --> E
 E["Depth limit moves, not vanishes"]
```

</details>

## Three ways to explore

- The recursion of the lesson. The call stack holds the cells whose calls have not returned.
- A loop with a stack of our own. The class `GridOracle` has it as `regionByStack`. It marks a cell when it is pushed, and not when it is popped, so a cell is pushed once.
- A breadth-first search with a queue. It visits the cells in order of distance from the start, so the first time it reaches the target the path is a shortest one. `GridOracle.reachable` uses it to check the existence of a path.

## Same answers

The recursion and the loop with a stack give the same region sizes for 800 random grids of up to 9 by 9 cells. The path search and the queue agree on whether a path exists for 800 random grids, and every path the recursion returns is checked to start and end in the right cells, to use only land, to repeat no cell and to move to a neighbour at each step. Both oracles read the same grid, so they do not check the grid builder.

## Where each wins

- The recursion is the shortest to write, and its shape matches the proof. A call can return a value to its caller.
- The loop with a stack has no limit from the call stack. Its own stack still grows, but it lives on the heap. It is a little longer, and it cannot add up what calls return without more bookkeeping.
- The queue is the right tool when the shortest path is asked for. The recursion finds a path and not the shortest one.

## The cost

All three visit each land cell once and look at four neighbours of each, so the work is `4S` looks for a region of `S` cells. The recursion makes `1 + 4S` calls. The loop and the queue make `S` pops. All three hold at most `S` cells at once.

## Measured against the tests

The tests compare the recursion with the loops for random grids, check `1 + 4S` calls, run a full grid of 100 by 100 cells on a large stack, and compare 463, 1034 and 329 with a count of pairs, a queue and a loop over the cells in order of value. The depth that the default stack holds is not a tested promise of the repository. It was measured once on the build machine.
