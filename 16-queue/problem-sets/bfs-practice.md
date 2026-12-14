[Queue](../README.md) | [Repository root](../../README.md)

# Practice: Walk From One City

## What the two problems ask

- 2492, Minimum Score of a Path Between Two Cities, gives cities joined by roads with distances and asks for the smallest road on any route from city 1 to city n, where a route may repeat roads.
- 1466, Reorder Routes to Make All Paths Lead to the City Zero, gives a tree of one-way roads and asks how many of them must be turned round so that every city can reach city 0.

Both are answered by walking out from one city and reading every road of every city the walk reaches.

## Why they belong to this row

- In 2492 the route may repeat roads, so any road inside city 1's own group can be reached and the answer is the smallest road in that group, which is what one walk collects.
- In 1466 the walk starts at the capital and every road it crosses is one that leads away from it, which is exactly the road that has to be turned.
- Neither problem needs the distance, only the set of cities reached and what was seen on the way, so the same queue carries both.

## How to approach 2492

- Build the roads as neighbours of each city, keeping each road's distance with it.
- Queue city 1 and mark it, then take cities until the queue empties.
- Keep the smallest distance seen on any road of any city the walk reaches.
- Return that smallest road, because a route can wander inside the group and use it.

## How to approach 1466

- Build each road twice, once from each end, and remember for each copy whether it points away from the city holding it.
- Queue city 0 and mark it, then take cities until the queue empties.
- Count a copy that points away from the city being read, because that road leads away from the capital and has to be turned.
- Return the count, which is the fewest roads to turn.

## What the tests check

- All official examples of both problems.
- A group reached only through another city, a two-city graph and a group with a separate pair, for 2492.
- An outward chain, an inward chain and a two-city tree, for 1466.
- Roads of the wrong shape, cities out of range and a road from a city to itself are refused by both.

## What to say about the cost

- Both build a neighbour list once, which costs one entry per road end.
- Both walk each reached city once and read each of its roads once, so both are linear in the size of the graph.
- Neither sorts anything, and neither looks at a road twice from the same end.

![Diagram: one walk, two problems](../diagrams/bfs-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2492 reads city 1 group"]
 A --> B["1466 turns outward roads"]
 B --> C["Both walk from one city"]
```

</details>
