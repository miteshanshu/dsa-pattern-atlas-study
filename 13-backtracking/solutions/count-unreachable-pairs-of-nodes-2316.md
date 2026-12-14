[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 2316. Count Unreachable Pairs of Nodes in an Undirected Graph

Medium. A graph of n nodes is given by its edges. The question is how many pairs of different nodes cannot reach each other.

## The solution

Measure every connected component, then count across them. Two nodes cannot reach each other exactly when they sit in different components, so the answer is the sum, over every pair of components, of the product of their sizes. The walk keeps the number of nodes already counted and adds the product of that number with the size of the component it has just measured.

The component walk keeps an explicit stack instead of a recursion, because the published limit is a hundred thousand nodes and a recursion of that depth would fill the stack. The answer is a long, because a graph with no edges gives a number of pairs that grows with the square of the nodes.

## What it costs

One pass over the edges to build the neighbours and one pass over the nodes to measure the components, so the work is linear in the nodes plus the edges and the memory is the adjacency lists plus the seen array.

## How it relates to the row

This is the row's traversal without the colour choice. The row walks the vertices in order and checks a rule at every one; this walks the whole graph once and measures what it finds.

![Diagram: Unreachable pairs](../diagrams/graph-colour-solution-2316.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Measure each component"] --> B["Add the pairs across components"]
 B --> C["The answer is a long"]
```

</details>

## The accepted source

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    public long countPairs(int n, int[][] edges) {
        List<List<Integer>> neighbours = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            neighbours.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            neighbours.get(edge[0]).add(edge[1]);
            neighbours.get(edge[1]).add(edge[0]);
        }
        boolean[] seen = new boolean[n];
        int[] stack = new int[n];
        long answer = 0;
        long reached = 0;
        for (int start = 0; start < n; start++) {
            if (seen[start]) {
                continue;
            }
            int top = 0;
            stack[top++] = start;
            seen[start] = true;
            long size = 0;
            while (top > 0) {
                int vertex = stack[--top];
                size++;
                for (int next : neighbours.get(vertex)) {
                    if (!seen[next]) {
                        seen[next] = true;
                        stack[top++] = next;
                    }
                }
            }
            answer += reached * size;
            reached += size;
        }
        return answer;
    }
}
```
