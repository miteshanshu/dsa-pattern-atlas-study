# Graphs: things joined in pairs, and the walks over them

[Repository root](../README.md) | Source inventory

## What this topic covers

A graph is a set of vertices and a set of edges, and almost every hard question about one starts from those two sets. This chapter begins with what a vertex and an edge are and what a direction changes, then fixes the two ways a graph is stored, and then spends its rows on the walks: breadth first, depth first, the components they find, the orderings that make a graph tractable, the shortest paths, and the trees that span it.

The chapter follows the source's thirty four rows in order. The first three rows are the vocabulary and the two representations. Everything after them assumes those, so the counts and the direction conventions are worth reading carefully once.

## Why it matters and where it appears

Graph questions appear wherever things are related: networks, maps, dependencies, friendships, course orders, and any grid read as cells joined to their neighbours. The vocabulary in the first rows is what every later row uses to say what it is doing.

## Prerequisites

- Arrays, and the idea of reading a value by an index.
- The distinction between a set and a list, which decides whether a repeated edge counts twice.
- Nothing else: this is the first row of the chapter.

## Fundamental concepts and terminology

- A vertex is one labelled thing in the graph.
- An edge is a pair of vertices, and it is the only thing that relates them.
- An undirected edge can be walked either way; a directed edge leaves one end and enters the other.
- The degree of a vertex is the number of edge ends touching it; a directed vertex has an out degree and an in degree instead.
- A self-loop is an edge whose two ends are the same vertex, and it adds two ends to that vertex.

## Complete source-order subtopic index

1. [Graph Basics](notes/01-graph-basics.md). Locally reviewed teaching and code. Mapped technique: [Graph vertices and edges](../patterns/graph-vertices-and-edges.md).
2. [Adjacency Matrix](notes/02-adjacency-matrix.md). Locally reviewed teaching and code. Mapped technique: [Adjacency matrix representation](../patterns/adjacency-matrix-representation.md).
3. [Adjacency List](notes/03-adjacency-list.md). Locally reviewed teaching and code. Mapped technique: [Adjacency list representation](../patterns/adjacency-list-representation.md).
4. [Breadth-First Search](notes/04-breadth-first-search.md). Locally reviewed teaching and code. Mapped technique: [Level order with a queue](../patterns/level-order-queue.md).
5. [Depth-First Search](notes/05-depth-first-search.md). Locally reviewed teaching and code. Mapped techniques: [Recursive DFS](../patterns/recursive-dfs.md) and [Iterative Stack](../patterns/iterative-depth-first-search.md).
6. [Connected Components](notes/06-connected-components.md). Locally reviewed teaching and code. Mapped techniques: [Connected components](../patterns/connected-components.md) and [Disjoint set union](../patterns/disjoint-set-union.md).
7. [Number of Islands](notes/07-number-of-islands.md). Locally reviewed teaching and code. Mapped technique: [Grid flood fill](../patterns/grid-flood-fill.md).
8. [Flood Fill](notes/08-flood-fill.md). Locally reviewed teaching and code. Mapped technique: [Grid flood fill](../patterns/grid-flood-fill.md).
9. [Rotting Oranges](notes/09-rotting-oranges.md). Locally reviewed teaching and code. Mapped technique: [Multi-source BFS](../patterns/multi-source-bfs.md).
10. [Shortest Path in Binary Matrix](notes/10-shortest-path-in-binary-matrix.md). Locally reviewed teaching and code. Mapped technique: [Grid BFS shortest path](../patterns/grid-bfs-shortest-path.md).
11. [Cycle Detection in Undirected Graph](notes/11-cycle-detection-in-undirected-graph.md). Locally reviewed teaching and code. Mapped techniques: [Undirected cycle detection](../patterns/undirected-cycle-detection.md) and [Disjoint set union](../patterns/disjoint-set-union.md).
12. [Cycle Detection in Directed Graph](notes/12-cycle-detection-in-directed-graph.md). Locally reviewed teaching and code. Mapped techniques: [Directed cycle by a colour walk](../patterns/directed-cycle-dfs-stack.md) and [Kahn's peel](../patterns/kahn-topological-peel.md).
13. [Bipartite Graph](notes/13-bipartite-graph.md). Locally reviewed teaching and code. Mapped technique: [Two-colour bipartite walk](../patterns/two-colour-bipartite.md).
14. [Topological Sorting](notes/14-topological-sorting.md). Locally reviewed teaching and code. Mapped techniques: [Kahn's peel](../patterns/kahn-topological-peel.md) and [Depth-first postorder order](../patterns/dfs-postorder-topological.md).
15. [Course Schedule](notes/15-course-schedule.md). Locally reviewed teaching and code. Mapped techniques: [Kahn's peel](../patterns/kahn-topological-peel.md) and [Directed cycle by a colour walk](../patterns/directed-cycle-dfs-stack.md).
16. [Shortest Path in Unweighted Graph](notes/16-shortest-path-in-unweighted-graph.md). Locally reviewed teaching and code. Mapped technique: [Breadth-first search](../patterns/breadth-first-search.md).
17. Shortest Path in DAG. Planned, teaching not written.
18. 0-1 BFS. Planned, teaching not written.
19. Dijkstra's Algorithm. Planned, teaching not written.
20. Bellman-Ford Algorithm. Planned, teaching not written.
21. Floyd-Warshall Algorithm. Planned, teaching not written.
22. Negative Cycle Detection. Planned, teaching not written.
23. Minimum Spanning Tree. Planned, teaching not written.
24. Prim's Algorithm. Planned, teaching not written.
25. Kruskal's Algorithm. Planned, teaching not written.
26. Word Ladder. Planned, teaching not written.
27. Clone Graph. Planned, teaching not written.
28. Alien Dictionary. Planned, teaching not written.
29. Cheapest Flights Within K Stops. Planned, teaching not written.
30. Network Delay Time. Planned, teaching not written.
31. Evaluate Division. Planned, teaching not written.
32. Multi-Source BFS. Planned, teaching not written.
33. State-Space Graphs. Planned, teaching not written.
34. Graph Backtracking. Planned, teaching not written.


The first row names three techniques, Vertices, Edges and Directed and Undirected Graphs, and the manifest maps all three to one guide, [Graph vertices and edges](../patterns/graph-vertices-and-edges.md), because an edge is a pair of vertices and the kind of graph decides what the pair means.

The second row's technique, Matrix Representation, had no guide either, so that row writes [Adjacency matrix representation](../patterns/adjacency-matrix-representation.md).

Eighteen source rows remain unfinished.

## Important algorithms and recognition

- An edge list is enough to answer a question about counts, and building the graph is wasted work when it is not.
- A question that asks how many things touch one thing is a degree question.
- A question that asks who is trusted by everyone and trusts nobody is an in degree and an out degree read together.
- A count that has two answers in a directed graph is refused rather than guessed.

## Related patterns and comparisons

- [Graph vertices and edges](../patterns/graph-vertices-and-edges.md) is the reading the first row teaches.
- [Four readings of an edge](comparisons/gb-forms.md) separates an undirected edge, a directed edge, a self-loop and a repeated pair.
- [What a direction changes](explanations/gb-directions.md) is the difference the next rows depend on.

## Available Java implementations and tests

- `atlas.graphs.Graph` with labelled vertices, edges either way, the in and out degrees kept apart, and a self-loop counting two ends; `atlas.graphs.Q1791` and `atlas.graphs.Q997`, and `atlas.graphs.GraphBasicsDemo`.
- `atlas.graphs.AdjacencyMatrix` holding the table, with two cells for an undirected edge and one for a directed one; `atlas.graphs.Q1462` and `atlas.graphs.Q1557`, and `atlas.graphs.AdjacencyMatrixDemo`.
- `atlas.graphs.CoursePlan` reading a prerequisite pair as an edge, answering whether the plan is possible, how many terms it needs and which courses are stuck on a cycle; `atlas.graphs.Q2115` and `atlas.graphs.Q2050`, and `atlas.graphs.CoursePlanDemo`.
- `atlas.graphs.TopoSort` building an order by Kahn's peel and by reversing a finishing order, and checking a line against the edges; `atlas.graphs.Q310` and `atlas.graphs.Q851`, and `atlas.graphs.TopoSortDemo`.
- `atlas.graphs.AdjacencyList` holding one list of neighbours per vertex, with the arriving count kept beside it and read-only copies handed out; `atlas.graphs.Node` in the judge's shape, `atlas.graphs.Q1971` and `atlas.graphs.Q133`, and `atlas.graphs.AdjacencyListDemo`.
- `atlas.graphs.BreadthFirstSearch` walking an adjacency list with a queue, giving the visit order, the distance per vertex, one list per level and the farthest distance; `atlas.graphs.Q2039` and `atlas.graphs.Q2685`, and `atlas.graphs.BreadthFirstSearchDemo`.
- `atlas.graphs.DepthFirstSearch` walking an adjacency list by recursion and by an explicit stack, giving the visit order, the postorder, the stack order and the deepest vertex; `atlas.graphs.Q797` and `atlas.graphs.Q802`, and `atlas.graphs.DepthFirstSearchDemo`.
- `atlas.graphs.DisjointSet` joining groups by pointing the smaller root at the larger one, with a find that shortens the path it walks; `atlas.graphs.ConnectedComponents` looping over the vertices, labelling one component per walk and answering the sizes, the count and the largest, with a second count by the disjoint set; `atlas.graphs.Q547` and `atlas.graphs.Q721`, and `atlas.graphs.ConnectedComponentsDemo`.
- `atlas.graphs.GridFloodFill` scanning a grid in row order, spreading each region with a queue, with a recursion and in place, and answering the sizes and the largest, marking by turning a land cell to water and leaving the caller's grid untouched unless asked otherwise; `atlas.graphs.Q200` and `atlas.graphs.Q695`, and `atlas.graphs.GridFloodFillDemo`.
- `atlas.graphs.FloodFill` recolouring one region from a start cell with a queue and with a recursion, answering the cells it changed and refusing a fill to the colour already there, and marking what the border can reach over a grid of letters and over a grid of numbers; `atlas.graphs.Q130` and `atlas.graphs.Q1020`, and `atlas.graphs.FloodFillDemo`.
- `atlas.graphs.Bipartite` colouring every component with two colours, where an edge joining two vertices of one colour is the contradiction, and answering the colour array or an empty array when no colouring exists, over adjacency lists and over an edge list; `atlas.graphs.Q785` and `atlas.graphs.Q886`, and `atlas.graphs.BipartiteDemo`.
- `atlas.graphs.DirectedCycle` colouring a directed walk grey and black and calling a grey neighbour a cycle, and peeling the vertices nothing points at so a full order means no cycle and a short one names it; `atlas.graphs.Q207` and `atlas.graphs.Q210`, and `atlas.graphs.DirectedCycleDemo`.
- `atlas.graphs.UndirectedCycle` walking an undirected graph with a parent in the queue and by a recursion, where a visited neighbour is a cycle only when it is not the vertex the walk arrived from, and answering the edge that closes a cycle and the moves that join a network by a disjoint set; `atlas.graphs.Q684` and `atlas.graphs.Q1319`, and `atlas.graphs.UndirectedCycleDemo`.
- `atlas.graphs.GridBfs` walking eight neighbours from the top left corner and counting the cells on the shortest clear path, and answering the step table for the same walk with minus one for a cell no path reaches; `atlas.graphs.Q1091` and `atlas.graphs.Q909`, and `atlas.graphs.GridBfsDemo`.
- `atlas.graphs.MultiSourceBfs` seeding every source before the first ring is read, counting the rings until no fresh cell is left and answering minus one when one cannot be reached, and writing the distance to the nearest zero per cell; `atlas.graphs.Q994` and `atlas.graphs.Q542`, and `atlas.graphs.MultiSourceBfsDemo`.
- `atlas.graphs.ShortestPath` answering the distance of every vertex from one source in an unweighted undirected graph with the distance array doubling as the visited mark, one shortest path by walking the parents back from the target, and the vertices grouped by distance; `atlas.graphs.Q127` and `atlas.graphs.Q1129`, and `atlas.graphs.ShortestPathDemo`.
- Tests: `GraphTest` and `GraphPracticeTest` with thirteen methods, `AdjacencyMatrixTest` and `AdjacencyMatrixPracticeTest` with fifteen, `AdjacencyListTest` and `AdjacencyListPracticeTest` with fifteen, and `BreadthFirstSearchTest` and `BreadthFirstSearchPracticeTest` with sixteen, `DepthFirstSearchTest` and `DepthFirstSearchPracticeTest` with sixteen, and `ConnectedComponentsTest` and `ConnectedComponentsPracticeTest` with sixteen, and `GridFloodFillTest` and `GridFloodFillPracticeTest` with sixteen, and `FloodFillTest` and `FloodFillPracticeTest` with sixteen, and `MultiSourceBfsTest` and `MultiSourceBfsPracticeTest` with sixteen, and `GridBfsTest` and `GridBfsPracticeTest` with sixteen, and `UndirectedCycleTest` and `UndirectedCyclePracticeTest` with sixteen, and `DirectedCycleTest` and `DirectedCyclePracticeTest` with sixteen, and `BipartiteTest` and `BipartitePracticeTest` with sixteen, and `ShortestPathTest` and `ShortestPathPracticeTest` with sixteen.

## Available diagrams

- [Graph Basics](diagrams/01-graph-basics.png), [the two counts](diagrams/gb-parts.png), [what a direction changes](diagrams/gb-directions.png), [four readings of an edge](diagrams/gb-forms.png), [the counts ledger](diagrams/gb-ledger.png), [the practice route](diagrams/gb-practice.png), [the star centre solution](diagrams/gb-solution-1791.png), [the town judge solution](diagrams/gb-solution-997.png).
- [Adjacency Matrix](diagrams/02-adjacency-matrix.png), [what a cell means](diagrams/am-cells.png), [what the table costs](diagrams/am-costs.png), [three ways to hold a graph](diagrams/am-forms.png), [the table ledger](diagrams/am-ledger.png), [the practice route](diagrams/am-practice.png), [the course schedule solution](diagrams/am-solution-1462.png), [the reach-all-nodes solution](diagrams/am-solution-1557.png).
- [Adjacency List](diagrams/03-adjacency-list.png), [what a row means](diagrams/adjlist-rows.png), [what the list costs](diagrams/adjlist-costs.png), [three ways to hold a graph](diagrams/adjlist-forms.png), [the list ledger](diagrams/adjlist-ledger.png), [the practice route](diagrams/adjlist-practice.png), [the path solution](diagrams/adjlist-solution-1971.png), [the clone solution](diagrams/adjlist-solution-133.png).
- [Breadth-First Search](diagrams/04-breadth-first-search.png), [the queue read closely](diagrams/bfs-queue.png), [what the walk costs](diagrams/bfs-costs.png), [three walks](diagrams/bfs-forms.png), [the walk ledger](diagrams/bfs-ledger.png), [the practice route](diagrams/bfs-practice.png), [the idle network solution](diagrams/bfs-solution-2039.png), [the complete components solution](diagrams/bfs-solution-2685.png).
- [Depth-First Search](diagrams/05-depth-first-search.png), [the recursion read closely](diagrams/dfs-recursion.png), [the stack read closely](diagrams/dfs-stack.png), [what the walk costs](diagrams/dfs-costs.png), [three walks](diagrams/dfs-forms.png), [the walk ledger](diagrams/dfs-ledger.png), [the practice route](diagrams/dfs-practice.png), [the all-paths solution](diagrams/dfs-solution-797.png), [the safe-states solution](diagrams/dfs-solution-802.png).
- [Connected Components](diagrams/06-connected-components.png), [the outer loop read closely](diagrams/cc-outer-loop.png), [the disjoint set read closely](diagrams/cc-union-find.png), [what a component costs](diagrams/cc-costs.png), [walking against joining](diagrams/cc-forms.png), [the component ledger](diagrams/cc-ledger.png), [the practice route](diagrams/cc-practice.png), [the provinces solution](diagrams/cc-solution-547.png), [the accounts solution](diagrams/cc-solution-721.png).
- [Number of Islands](diagrams/07-number-of-islands.png), [the scan over the cells](diagrams/grid-scan.png), [the mark is the cell](diagrams/grid-mark.png), [what a grid patch costs](diagrams/grid-costs.png), [walking a grid as a graph](diagrams/grid-forms.png), [the island ledger](diagrams/grid-ledger.png), [the practice route](diagrams/grid-practice.png), [the islands solution](diagrams/grid-solution-200.png), [the area solution](diagrams/grid-solution-695.png).
- [Bipartite Graph](diagrams/13-bipartite-graph.png), [two colours, one decision](diagrams/bip-colours.png), [the odd cycle](diagrams/bip-odd-cycle.png), [the same walk over an edge list](diagrams/bip-edges.png), [colouring, splitting and the walk](diagrams/bip-forms.png), [the colouring ledger](diagrams/bip-ledger.png), [the practice route](diagrams/bip-practice.png), [the bipartite solution](diagrams/bip-solution-785.png), [the two-group solution](diagrams/bip-solution-886.png).
- [Cycle Detection in Directed Graph](diagrams/12-cycle-detection-in-directed-graph.png), [three colours](diagrams/dircycle-colours.png), [the peel](diagrams/dircycle-peel.png), [the order as a side effect](diagrams/dircycle-order.png), [colour, peel and order](diagrams/dircycle-forms.png), [the directed ledger](diagrams/dircycle-ledger.png), [the practice route](diagrams/dircycle-practice.png), [the course schedule solution](diagrams/dircycle-solution-207.png), [the course order solution](diagrams/dircycle-solution-210.png).
- [Cycle Detection in Undirected Graph](diagrams/11-cycle-detection-in-undirected-graph.png), [the parent exception](diagrams/cycle-parent.png), [two walks, one answer](diagrams/cycle-walks.png), [the set that refuses](diagrams/cycle-dsu.png), [three ways to answer one question](diagrams/cycle-forms.png), [the cycle ledger](diagrams/cycle-ledger.png), [the practice route](diagrams/cycle-practice.png), [the redundant connection solution](diagrams/cycle-solution-684.png), [the network operations solution](diagrams/cycle-solution-1319.png).
- [Shortest Path in Binary Matrix](diagrams/10-shortest-path-in-binary-matrix.png), [the eight neighbours](diagrams/gridbfs-neighbours.png), [counting cells](diagrams/gridbfs-cells.png), [what a table adds](diagrams/gridbfs-table.png), [reach, distance and one journey](diagrams/gridbfs-forms.png), [the path ledger](diagrams/gridbfs-ledger.png), [the practice route](diagrams/gridbfs-practice.png), [the binary matrix solution](diagrams/gridbfs-solution-1091.png), [the snakes and ladders solution](diagrams/gridbfs-solution-909.png).
- [Rotting Oranges](diagrams/09-rotting-oranges.png), [seeding every source](diagrams/rotten-seeding.png), [counting the rings](diagrams/rotten-rings.png), [what the spread costs](diagrams/rotten-costs.png), [one source, every source, and a table](diagrams/rotten-forms.png), [the rotting ledger](diagrams/rotten-ledger.png), [the practice route](diagrams/rotten-practice.png), [the rotting oranges solution](diagrams/rotten-solution-994.png), [the distance matrix solution](diagrams/rotten-solution-542.png).
- [Flood Fill](diagrams/08-flood-fill.png), [recolouring one region](diagrams/flood-recolour.png), [the walk in from the border](diagrams/flood-border.png), [what a fill costs](diagrams/flood-costs.png), [filling, counting and the border](diagrams/flood-forms.png), [the fill ledger](diagrams/flood-ledger.png), [the practice route](diagrams/flood-practice.png), [the capture solution](diagrams/flood-solution-130.png), [the enclaves solution](diagrams/flood-solution-1020.png).
- [Topological Sorting](diagrams/14-topological-sorting.png), [the peel read closely](diagrams/topo-kahn.png), [the finishing order](diagrams/topo-postorder.png), [the check](diagrams/topo-order-check.png), [two methods, one answer](diagrams/topo-forms.png), [the order ledger](diagrams/topo-ledger.png), [the practice route](diagrams/topo-practice.png), [the middle solution](diagrams/topo-solution-310.png), [the quietest richer solution](diagrams/topo-solution-851.png).
- [Course Schedule](diagrams/15-course-schedule.png), [the peel in rounds](diagrams/sched-peel.png), [how many terms](diagrams/sched-terms.png), [what is stuck](diagrams/sched-stuck.png), [four readings of one peel](diagrams/sched-forms.png), [the schedule ledger](diagrams/sched-ledger.png), [the practice route](diagrams/sched-practice.png), [the recipes solution](diagrams/sched-solution-2115.png), [the parallel courses solution](diagrams/sched-solution-2050.png).
- [Shortest Path in Unweighted Graph](diagrams/16-shortest-path-in-unweighted-graph.png), [the queue is the layer](diagrams/spath-layers.png), [the distance array is the visited mark](diagrams/spath-distance.png), [the parent chain is the path](diagrams/spath-path.png), [three questions, one walk](diagrams/spath-forms.png), [the split graph by hand](diagrams/spath-ledger.png), [the practice route](diagrams/spath-practice.png), [the ladder solution](diagrams/spath-solution-127.png), [the alternating colours solution](diagrams/spath-solution-1129.png).
