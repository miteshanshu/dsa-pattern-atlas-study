# The list ledger

## The row's lesson, an undirected path

Four vertices and three edges, zero to one, one to two and two to three, each added as an undirected edge. Every edge puts an entry in two lists, so the graph holds six entries.

| Vertex | Row |
| --- | --- |
| 0 | 1 |
| 1 | 0, 2 |
| 2 | 1, 3 |
| 3 | 2 |

The demo prints vertices: 4, entries: 6, neighbours of 1: [0, 2], edge 0 to 3: false, out degree of 1: 2 and in degree of 1: 2.

The two degrees are equal here because every edge is undirected and both of its entries were stored. The lookup for the pair nought and three scans the row of nought, finds one entry, and answers false.

## A directed reading of the same shape

The same four vertices with the edges directed, zero to one and one to two, put one entry in each tail's list and leave the last vertex's list empty.

The arriving counts separate from the row lengths at that point: vertex one has one entry of its own and one arriving entry, and vertex three has none of either.

## 1971, the official examples

The first example is three vertices in a triangle, with the pairs nought to one, one to two and two to nought, and it asks whether nought reaches two. The lists hold the triangle and the walk from nought reaches two, so the answer is true.

The second example is six vertices in two separate triangles, nought with one and two, and three with five and four. The question asks whether nought reaches five, and the walk never leaves its own triangle, so the answer is false.

The statement's own case is a single vertex with no edges asking whether it reaches itself, which is true because the walk starts at the destination. The demo prints q1971 first: true and q1971 second: false.

## 133, the official examples

The first example is four nodes in a cycle: node one joined to two and four, node two to one and three, node three to two and four, and node four to one and three. The copy has the same values, the same neighbour counts and no node in common with the original.

The second example is one node with an empty list, which copies to one new node with an empty list, and the third is an empty graph, which copies to nothing at all.

The demo prints q133 same value: true, q133 new node: true and q133 neighbours: 2 for the four-node cycle, and it prints the copied rows as [[1], [0, 2], [1, 3], [2]], which is the lesson's path read back out of the copy.

![Diagram: the lesson and both problems](../diagrams/adjlist-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Undirected edges] --> B[Two entries each]
    B --> C[Six entries]
    C --> D[Degree of one is two]
    A --> E[Directed edges]
    E --> F[One entry each]
    F --> G[Row and column differ]
    C --> H[1971 walks the lists]
    G --> I[133 copies them]
```

</details>

## Where to read next

- [The row itself](../notes/03-adjacency-list.md)
- [What a row means](../explanations/adjlist-rows.md)
- [The practice route](../problem-sets/adjlist-practice.md)
