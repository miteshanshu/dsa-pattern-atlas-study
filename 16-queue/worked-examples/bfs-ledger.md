[Queue](../README.md) | [Repository root](../../README.md)

# Worked Example: Seven Cities, Five Reached

## The script

The graph has seven cities and six roads, `0-1`, `0-2`, `1-3`, `2-3`, `3-4` and `5-6`, and the walk starts at city `0`. The queue is written down after every take, and the relaxation oracle runs beside it.

## Call by call

- Queue `0`. City `0` comes out at distance zero, and `1` and `2` are marked and queued at distance one.
- City `1` comes out. Its roads lead to `0`, already marked, and to `3`, which is marked and queued at distance two.
- City `2` comes out. Both of its roads lead to cities already marked, so it queues nothing.
- City `3` comes out at distance two. Its roads lead to `1` and `2`, both marked, and to `4`, which is queued at distance three.
- City `4` comes out at distance three. Its only road leads back to `3`, so the queue empties.

## What the counters say

- Five enqueues and five dequeues, one per reached city.
- Ten roads read, which is the degrees of the five reached cities added up.
- Four layers, one per distinct distance from zero to three.
- Five cities reached of seven, and the two left over keep `-1`.

## The second walk

From city `5` the walk reaches `5` at zero and `6` at one, reads two roads, and counts two layers. Every other city keeps `-1`, which is the answer for a city no road leads to.

## The two problems, traced

The path-score problem asks for the smallest road on any route from city 1 to city n.

- In the first example all four cities are joined, and the smallest road in the group is the `5` between cities 2 and 4.
- In the second example the route `1 -> 2 -> 1 -> 3 -> 4` walks the road `1-2` twice, so the smallest road on it is `2`, not the `7` that leads into the last city.

The reorder problem asks how many one-way roads have to be turned round so that every city can reach city 0.

- In the first example three roads point away from the capital and are turned: `0-1`, `1-3` and `4-5`.
- In the second example two are turned, `1-2` and `3-4`, and in the third none are, because both roads already point at the capital.

![Diagram: seven cities, five reached](../diagrams/bfs-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Seven cities, six roads"]
 A --> B["Five reached in four layers"]
 B --> C["Ten roads read"]
```

</details>
