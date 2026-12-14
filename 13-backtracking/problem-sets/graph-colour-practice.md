[Backtracking](../README.md) | [Repository root](../../README.md)

# Practice set for Graph Colouring

## The three problems

- LeetCode 1436, Destination City, easy. Every path is one edge of a chain. A city is the destination when no path starts there, so the outgoing ends of the edges are collected and the arrival that is not among them is the answer.
- LeetCode 2316, Count Unreachable Pairs of Nodes in an Undirected Graph, medium. Measure every connected component, then add the products of the sizes of the components already seen with the size of the component just measured. The answer is a long, because the pairs grow with the square of the vertices.
- LeetCode 928, Minimize Malware Spread II, hard. Remove one infected node at a time, flood the network from the nodes still infected while the removed node and its connections are skipped, and count the healthy nodes the flood leaves alone. The smallest index wins a tie.

All three are free problems and none of them appears in either repository before this row.

## Why these three

The row's technique is a rule that reads the neighbours of the vertex being decided. These three problems read the same neighbours without colouring anything: the destination problem reads which ends have no outgoing edge, the pairs problem reads which vertices share a component, and the malware problem reads what a flood reaches after one vertex is taken out. They are the graph reading the row depends on, at three depths.

![Diagram: Practice route](../diagrams/graph-colour-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1436 reads the degrees"] --> B["2316 measures the components"]
 B --> C["928 removes a node and floods"]
 C --> D["Each reads one graph constraint"]
```

</details>

## What each solution keeps

The destination class keeps a set of the cities that are left and answers the first arrival that is not in it. The pairs class keeps an explicit stack instead of a recursion, because the limit is a hundred thousand vertices, and it accumulates the cross pairs as the components are measured. The malware class repeats a flood once per infected node, which is small because the problem's own limit keeps the number of infected nodes below the number of nodes.

## Honest limits

None of the three colours a graph. The first answers one vertex, the second answers a count of pairs, and the third answers one node index. A reader who wants the colour walk has to read the lesson page and the ledger.

The row's own search is exponential in the number of vertices, and the practice problems are not: that is deliberate, because the colouring search has no known polynomial form and the row would be teaching a bound it cannot keep. The two-colour case is the exception and is not used here, because problem 785 Is Graph Bipartite is already used by the Handbook, and 1042 Flower Planting With No Adjacent, which is the closest free colouring problem, is used there as well.
