# Why the search is correct

[Recursion](../README.md) | [Repository root](../../README.md)

This page proves that a call marks exactly the land cells that can be reached from its cell, that it counts each one once, and that the calls and the depth are as claimed.

![Diagram: the invariant](../diagrams/grid-path-exploration-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Claim: a call marks all it can reach"] --> B
 B["Base: no unmarked land, no work"] --> C
 C["Mark the cell, then four calls"] --> D
 D["Each call marks what it can reach"] --> E
 E["So the region is marked once"]
```

</details>

## What a call promises

Say a land cell is open when it is unmarked. Let `U` be the set of open cells that can be reached from the cell `c` by moves through open cells, with `c` included. The promise is this. If `c` is open, a call for `c` marks exactly the cells of `U` and returns the size of `U`. If `c` is outside the grid, water or marked, the call marks nothing and returns 0.

## The proof by induction on the size of `U`

For a call that returns at once, the promise holds. Take an open `c` and assume the promise for every open cell whose reachable set is smaller than `U`. The call marks `c`, so `c` is no longer open. Then it makes four calls. Each neighbour that is open at the time of its call has a reachable set without `c`, and without every cell marked before, so the set is smaller than `U`. By the assumption that call marks exactly its reachable set and returns its size. A neighbour that is not open returns 0.

Every cell of `U` other than `c` gets marked. Such a cell is joined to `c` by a path of open cells. Look at the first step of the path. That neighbour was either open when its call began, and then its call marked every cell it could reach, including the rest of the path, or it had been marked before by an earlier call of the four, and that call marked everything it could reach, including the rest of the path. No other cell gets marked, because a call only moves into land cells that are open. Each marked cell is counted once, by the call that marks it, because a later call for it returns 0. So the call returns the size of `U`.

## The calls

Each land cell of the region is marked once, and each marked cell makes four calls. The first call is the one for the start. So a region of `S` cells makes `1 + 4S` calls. A start that is water or outside the grid makes 1 call. The tests count the calls by running the search and compare with `1 + 4S` for 800 random grids.

## The depth

A call waits on the calls it made. The calls waiting at one time are nested, and each nested call that did work is a different land cell, since a marked cell returns at once. So at most `S` calls that did work and one call that returns at once are waiting, which is `S + 1`. A long thin region reaches this, and a compact one does not.

## The path search

`findPath` returns when it reaches the target. The cells on the path are the cells of the calls that are waiting at that moment, in order, because a call adds its cell before the four calls and removes it when none of them reached the target. Each step goes to a neighbour, no cell repeats because of the marks, and only land is used. If the target can be reached the search finds it, by the promise above. If not, every reachable cell is marked and the answer is an empty list. The path is not the shortest.

## What the proof does not prove

It does not prove anything about the three practice problems. Their reductions have their own proofs on the solution pages. It does not say that the recursion is safe for every grid, because the stack limit belongs to the machine. And it does not cover diagonal moves or wrap-around, which are not part of this lesson.
