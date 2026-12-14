[Queue](../README.md) | [Repository root](../../README.md)

# 1466. Reorder Routes to Make All Paths Lead to the City Zero

## What the problem asks

A tree of cities is given with every road pointing one way, and every city must be able to reach city 0. Turning a road round is the only allowed change, and the question is how few roads have to be turned.

The official contract is at https://leetcode.com/problems/reorder-routes-to-make-all-paths-lead-to-the-city-zero/ and its examples answer `3`, `2` and `0`.

## Three hints, in order

- Walk out from city 0. Every road the walk crosses leads to a city that must be able to come back along it.
- So a road crossed in the direction away from the capital has to be turned, and a road crossed towards the capital does not.
- Build each road twice, once from each end, and carry with each copy whether it points away from the city holding it.

## The solution

```java
    public static int minReorder(int n, int[][] connections) {
        if (n < 1) {
            throw new IllegalArgumentException("there is at least one city");
        }
        if (connections == null || connections.length != n - 1) {
            throw new IllegalArgumentException("a tree of n cities has n minus one roads");
        }
        List<List<int[]>> graph = roads(n, connections);
        boolean[] seen = new boolean[n];
        WalkQueue frontier = new WalkQueue(n);
        seen[0] = true;
        frontier.offer(0);
        int turns = 0;
        while (!frontier.isEmpty()) {
            int city = frontier.poll();
            for (int[] road : graph.get(city)) {
                if (seen[road[0]]) {
                    continue;
                }
                seen[road[0]] = true;
                if (road[1] == 1) {
                    turns++;
                }
                frontier.offer(road[0]);
            }
        }
        return turns;
    }
```

The flag on each copy says whether the road points away from the city being read, and the walk counts those, so no road is counted twice because a city already marked is skipped.

## What it costs

- One neighbour entry per road end, so the build is linear in the cities.
- One take per city, because the graph is a tree and every city is reached.
- One mark per city and a queue no wider than the tree.

## What the tests check

- All three official examples.
- An outward chain, where every road has to be turned, and an inward chain, where none does.
- A two-city tree, and trees with the wrong number of roads, a city out of range or a road from a city to itself, which are refused.

![Diagram: walk from city 0, count the roads pointing away](../diagrams/bfs-solution-1466.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk out from city 0"]
 A --> B["Count roads pointing away"]
 B --> C["Turn each one round"]
```

</details>
