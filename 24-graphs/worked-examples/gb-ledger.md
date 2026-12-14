# The counts ledger

## The row's lesson, an undirected graph

Four vertices and three edges: a to b, b to c, b to d. Every edge is recorded in both directions, so the counts come out as one edge with four ends.

| Vertex | Edges | Degree |
| --- | --- | --- |
| a | a to b | 1 |
| b | a to b, b to c, b to d | 3 |
| c | b to c | 1 |
| d | b to d | 1 |

The sum of the degrees is six and the number of edges is three, which is the identity. The demo prints `undirected vertices: 4`, `undirected edges: 3` and `degree of b: 3`.

## The row's lesson, a directed graph

Three edges: a to b, a to c and b to c. Each edge moves one count at each of its two ends.

| Vertex | Leaves | Enters |
| --- | --- | --- |
| a | 2 | 0 |
| b | 1 | 1 |
| c | 0 | 2 |

Both columns add to three, which is the number of edges. The demo prints `directed out degree of a: 2` and `directed in degree of c: 2`.

## 1791, both official examples

The first example is the edges one to two, two to three and four to two. Counting ends gives two a degree of three, which is the number of vertices minus one, so two is the centre.

The second example is the edges one to two, five to one, one to three and one to four. Here one has degree four, and the other four vertices have degree one, so one is the centre. The demo prints `q1791 first: 2` and `q1791 second: 1`.

## 997, all three official examples

Two people and one trust, one trusts two: person two is trusted by the one other person and trusts nobody, so the judge is two.

Three people and two trusts, one trusts three and two trusts three: three has in degree two and out degree zero.

Three people and three trusts, one trusts three, two trusts three and three trusts one: three is trusted by everyone else but also trusts one, so its out degree is not zero and nobody can be the judge. The demo prints `q997 first: 2`, `q997 second: 3` and `q997 third: -1`.

![Diagram: the ledger of both kinds of graph](../diagrams/gb-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Edge list] --> B[Undirected: count both ends]
    A --> C[Directed: count tail and head]
    B --> D[Degrees: 1, 3, 1, 1]
    D --> E[Sum six for three edges]
    C --> F[Leaves: 2, 1, 0]
    C --> G[Enters: 0, 1, 2]
    F --> H[Both columns add to three]
```

</details>

## Where to read next

- [The row itself](../notes/01-graph-basics.md)
- [Four readings of an edge](../comparisons/gb-forms.md)
- [The practice route](../problem-sets/gb-practice.md)
