# The cycle ledger

[The row itself](../notes/11-cycle-detection-in-undirected-graph.md) · [Chapter 24](../README.md)

![Diagram: the cycle ledger](../diagrams/cycle-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Four vertices, three edges"] --> B["A path, no cycle"]
    B --> C["One more edge closes it"]
    C --> D["The set names that edge"]
    D --> E["684 and 1319 answers"]
```

</details>

## The graph

Four vertices numbered from zero, joined in a line, so the graph is a tree and has no cycle.

```text
0 - 1 - 2 - 3
```

## The walk

The walk starts at vertex zero, marks it, and queues it with a parent of minus one. Each step takes the vertex, looks at its neighbours, queues the unvisited ones with the current vertex as their parent, and compares the visited ones against that parent.

The vertex in the middle is reached from its left neighbour and sees its right neighbour unvisited, so it queues it. Nothing is ever visited and not the parent, so the answer is no.

## Closing the line

Add the edge from the last vertex back to the first and the same walk meets a visited neighbour that is not its parent. The answer becomes yes, and the ledger's third line prints it.

```text
0 - 1 - 2 - 3
|_____________|
```

## The two practice problems

The first problem gives a tree plus one extra edge and asks which edge is the extra one. Reading the edges in order, the set joins the ends of each edge until one arrives whose ends are already joined, and that edge is the answer: the first board answers the pair two and three, and the second answers one and four.

The second problem gives a network of computers and its connections and asks how many connections have to be moved to join everything. The set counts the groups the connections leave, and the answer is one fewer than that, or minus one when there are not enough connections to try.

## The output

The demo prints the lesson and both practice problems, and its output is quoted here.

```text
vertices: 4
edges: 3
cycle: false
cycle by parent: false
closed cycle: true
q684 first: [2, 3]
q684 second: [1, 4]
q1319 first: 1
q1319 second: 2
q1319 third: -1
```

## What the ledger shows

The walk and the set answer the same question in different shapes: the walk says no for the line and yes for the closed line, and the set names the edge that closes it. The ledger's first two lines are the walk and its next two are the set's.

The third problem's minus one is the case the count cannot fix, because a network of six computers needs five connections before any move can join it, and that board has four.
