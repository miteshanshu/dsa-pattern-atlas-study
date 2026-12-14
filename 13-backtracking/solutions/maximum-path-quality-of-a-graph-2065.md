[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 2065. Maximum Path Quality of a Graph

Hard. A walk starts at node zero, has a time budget, and collects a node's value the first time it reaches that node. The walk has to come back to node zero, and the question is the largest quality over every such walk.

## The examples

- The values zero, thirty two, ten, forty three with edges zero to one at ten, one to two at fifteen and zero to three at ten, budget forty nine, answer seventy five.
- The values five, ten, fifteen, twenty with edges zero to one at ten, one to two at ten and zero to three at ten, budget thirty, answer twenty five.
- The values one, two, three, four with edges zero to one at ten, one to two at eleven, two to three at twelve and one to three at thirteen, budget fifty, answer seven.

## The solution

Build an adjacency list with the time of each edge, then walk from node zero keeping the time spent, the quality collected and how many times each node has been entered. A node's value is added the first time it is entered, which is what the count of visits is for.

Two cuts are added. A step whose time would pass the budget is dropped, and that is the cut the question itself supplies. A walk whose quality plus every value still unvisited cannot beat the best quality found is cut as well, and that is the row's bound.

## What it costs

Every edge costs at least ten and the budget is at most one hundred, so a walk makes at most ten steps before it has to return, and each node has at most four edges. The walk is therefore short even though the graph has up to a thousand nodes, and the recursion is shallow enough for the default stack. A node that is visited again adds nothing, so revisiting is only ever paid for in time.

## How it relates to the row

The row teaches three levers and this problem uses two of them. The time budget is a cut that needs no best answer, and the quality bound is a cut that does. The order of the choices is the order of the adjacency list, and the row makes no claim that one order of neighbours beats another here.

![Diagram: Best quality](../diagrams/branch-and-bound-solution-2065.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk from node zero"] --> B["Time over budget: cut"] --> C["Quality plus left: cut"] --> D["Back at zero: record"] --> E["Best quality"]
```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

A node's value is collected once, however often the walk passes through it. Ask what the state has to remember for that to be true.

</details>

<details>
<summary>Hint 2</summary>

The quality only ever grows, so a walk that has spent its budget badly can still be stopped early. Ask what the best a walk could still reach looks like.

</details>

<details>
<summary>Hint 3</summary>

Add the values of every node not yet visited to the quality in hand. If that total cannot beat the best quality found, stop the walk there.

</details>

## The accepted source

The class is kept in the chapter at native/path-quality-2065/PathQuality.java, and the judge adapter is judge/maximum-path-quality-of-a-graph/Solution.java.

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    private List<int[]>[] graph;
    private int[] values;
    private int[] visits;
    private int budget;
    private int best;
    private int total;

    public int maximalPathQuality(int[] values, int[][] edges, int maxTime) {
        this.values = values;
        budget = maxTime;
        total = 0;
        for (int value : values) {
            total += value;
        }
        graph = new List[values.length];
        for (int i = 0; i < values.length; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int[] edge : edges) {
            graph[edge[0]].add(new int[]{edge[1], edge[2]});
            graph[edge[1]].add(new int[]{edge[0], edge[2]});
        }
        visits = new int[values.length];
        visits[0] = 1;
        best = 0;
        walk(0, 0, values[0], total);
        return best;
    }

    private void walk(int node, int time, int quality, int left) {
        if (quality + left <= best) {
            return;
        }
        if (node == 0) {
            best = Math.max(best, quality);
        }
        for (int[] next : graph[node]) {
            if (time + next[1] > budget) {
                continue;
            }
            int remaining = left;
            if (visits[next[0]] == 0) {
                remaining -= values[next[0]];
            }
            visits[next[0]]++;
            walk(next[0], time + next[1], quality + (visits[next[0]] == 1 ? values[next[0]] : 0), remaining);
            visits[next[0]]--;
        }
    }
}
```
