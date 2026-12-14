[Queue](../README.md) | [Repository root](../../README.md)

# 2492. Minimum Score of a Path Between Two Cities

## What the problem asks

Cities are joined by roads with distances, and a route from city 1 to city n may repeat roads and cities. The score of a route is the smallest road on it, and the route is chosen freely, so the question is the smallest road that any route between the two cities can be made to use.

The official contract is at https://leetcode.com/problems/minimum-score-of-a-path-between-two-cities/ and its examples answer `5` and `2`.

## Three hints, in order

- A route may repeat roads, so any road that can be reached from city 1 can be made part of some route to city n.
- So the answer is the smallest road in the group of cities that city 1 can reach, and the walk that finds that group is the queue.
- Collect the smallest road seen on any road of any reached city, and return it when the queue empties.

## The solution

```java
    public static int minScore(int n, int[][] roads) {
        if (n < 2) {
            throw new IllegalArgumentException("there are at least two cities");
        }
        if (roads == null) {
            throw new IllegalArgumentException("roads must not be null");
        }
        List<List<int[]>> group = group(n, roads);
        boolean[] seen = new boolean[n];
        WalkQueue frontier = new WalkQueue(n);
        seen[0] = true;
        frontier.offer(0);
        int best = Integer.MAX_VALUE;
        while (!frontier.isEmpty()) {
            int city = frontier.poll();
            for (int[] road : group.get(city)) {
                best = Math.min(best, road[1]);
                if (!seen[road[0]]) {
                    seen[road[0]] = true;
                    frontier.offer(road[0]);
                }
            }
        }
        return best;
    }
```

The walk marks a city as it is queued, so each city is taken once, and the smallest road is taken from every road of every city the walk reaches rather than only from the roads on one chosen route.

## What it costs

- One neighbour entry per road end, so the build is linear in the roads.
- One take per reached city and one read per road of a reached city, so the walk is linear in the reached part of the graph.
- One mark per city and a queue no wider than the graph.

## What the tests check

- Both official examples.
- A group reached only through another city, a two-city graph, and a graph with a pair of cities cut off from city 1.
- A road of the wrong shape, a city out of range and a road from a city to itself are refused.

![Diagram: queue from city 1, keep the smallest road](../diagrams/bfs-solution-2492.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Queue the cities from 1"]
 A --> B["Keep the smallest road"]
 B --> C["Answer when the group ends"]
```

</details>
