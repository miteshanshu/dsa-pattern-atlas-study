[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 1436. Destination City

Easy. A list of paths is given, where each path goes from one city to another, and the paths form one line with no loop. The question is the city that no path leaves.

## The solution

Two passes over the list. The first collects every city that a path leaves. The second looks for an arrival that is not in that set, which is the city the line ends at.

The rule is the row's neighbour check read on one side of the edge only. The row asks whether a neighbour already wears a colour; this asks whether any edge leaves the city at all.

## What it costs

Two passes over the list, so the work is linear in the number of paths and the memory is the set of cities that are left. The published limits are a hundred paths of cities of at most ten letters.

## How it relates to the row

This is the row's degree reading with the colours taken out. The row refuses a colour because a neighbour holds it; this answers a city because no edge leaves it.

![Diagram: Destination city](../diagrams/graph-colour-solution-1436.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Collect the cities that are left"] --> B["Look for an arrival that never leaves"]
 B --> C["That city is the destination"]
```

</details>

## The accepted source

```java
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution {
    public String destCity(List<List<String>> paths) {
        Set<String> leaving = new HashSet<>();
        for (List<String> path : paths) {
            leaving.add(path.get(0));
        }
        for (List<String> path : paths) {
            if (!leaving.contains(path.get(1))) {
                return path.get(1);
            }
        }
        return "";
    }
}
```
