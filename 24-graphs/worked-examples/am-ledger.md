# The table ledger

## The row's lesson, an undirected path

Four vertices and three edges, zero to one, one to two and two to three, each added as an undirected edge. Every edge fills two cells, so the table has six true cells.

| From | To | Cell |
| --- | --- | --- |
| 0 | 1 | true |
| 1 | 0 | true |
| 1 | 2 | true |
| 2 | 1 | true |
| 2 | 3 | true |
| 3 | 2 | true |

The table reads the same across its diagonal, the degree of vertex one is two, and there is no edge from zero to three. The demo prints `vertices: 4`, `edges: 6`, `edge 1 to 2: true`, `edge 0 to 3: false`, `degree of 1: 2` and `symmetric: true`.

## The row's lesson, a directed graph

Three vertices and two edges, zero to one and zero to two, each added as a directed edge. Each edge fills one cell, so the table is not symmetric.

Vertex zero has out degree two and in degree zero, vertex two has out degree zero and in degree one. The demo prints `directed out of 0: 2`, `directed in of 2: 1` and `directed symmetric: false`.

## 1462, the official examples

The first example is two courses and the pair one before zero, with the queries zero to one and one to zero. The closure keeps the one direct pair, so the answers are false and true.

The second example is two courses with no prerequisites, so both answers are false. The third is three courses with one before two, one before zero and two before zero, and both queries are true, including the indirect one from one to zero through two.

The chain of six courses where each course is a prerequisite of the next answers true for the pair zero to five, which is the deepest indirect case the statement gives. The demo prints the three answers as `q1462 first: [false, true]`, `q1462 second: [false, false]` and `q1462 third: [true, true]`.

## 1557, the official examples

Six vertices and the edges zero to one, zero to two, two to five, three to four and four to two: nothing enters zero and nothing enters three, so the answer is zero and three.

Five vertices and the edges zero to one, two to one, three to one, one to four and two to four: nothing enters zero, two or three, so the answer is those three. The demo prints `q1557 first: [0, 3]` and `q1557 second: [0, 2, 3]`.

![Diagram: the ledger of the table](../diagrams/am-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Undirected edges] --> B[Two cells each]
    B --> C[Six true cells]
    C --> D[Symmetric, degree of one is two]
    A --> E[Directed edges]
    E --> F[One cell each]
    F --> G[Not symmetric, out and in differ]
```

</details>

## Where to read next

- [The row itself](../notes/02-adjacency-matrix.md)
- [What a cell means](../explanations/am-cells.md)
- [The practice route](../problem-sets/am-practice.md)
