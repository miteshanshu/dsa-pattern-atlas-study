# Connected Components

## What the row asks

The rows before this one walked a graph from a source the caller chose. This row asks a question about the whole graph: how many separate groups of vertices does it fall into, and which vertex belongs with which.

A group is called a component, and two vertices are in the same one when a path joins them. A directed graph does not have this answer in the same shape, because a path one way is not a path back, so the row and the whole chapter mean an undirected graph whenever they say component.

## The outer loop is the answer

One walk from one source finds one component. The row is therefore not a new walk but a loop around the walk that already exists: read the vertices in order, and every vertex that no earlier walk reached starts a new component and is walked.

That loop is the whole idea. A graph with no edges makes the loop run once per vertex and gives one component each; a chain makes it run once and gives one component; and a graph of two separate triangles makes it run twice.

## The label is the mark

The mark of the earlier rows was a yes or no. Here it is the component's number, so a vertex carries the id of the group it belongs to and the same array answers three questions at once: which group a vertex is in, how many groups there are, and how big each group is.

The ids are handed out in the order the outer loop finds the components, which is the order of the lowest-numbered vertex in each. The size of a component is then a count of the vertices that carry its id, and the largest component is the largest of those counts.

## The second route joins instead of walking

A disjoint set answers the same question from the other end. Every vertex starts alone, every edge joins the two vertices at its ends, and the number of groups left at the end is the number of components.

Nothing is walked, so nothing needs a mark, and the answer is the same because a component is exactly the set of vertices joined by paths, which is exactly what a chain of unions produces.

![Diagram: the outer loop, one walk per component, and the two routes](../diagrams/06-connected-components.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Read the next vertex] --> B{Already labelled?}
    B -->|yes| A
    B -->|no| C[Start a new component]
    C --> D[Walk it and label its members]
    D --> A
    A --> E[All vertices read]
    E --> F[Count is the number of walks]
```

</details>

## The two problems

547 gives the graph as a square matrix and asks how many provinces the cities form, which is this row's count with the edges read out of a table.

721 gives accounts, each a name and a list of emails, and asks which accounts are the same person. Two accounts are the same when they share an email, so an email is a vertex, an account is an edge between its emails, and the answer is the components, each named by one of its accounts.

## Where to read next

- [The outer loop read closely](../explanations/cc-outer-loop.md) for the loop and the component id.
- [The disjoint set read closely](../explanations/cc-union-find.md) for union by size and path shortening.
- [What a component costs](../explanations/cc-costs.md) for the two costs side by side.
- [Walking against joining](../comparisons/cc-walk-versus-join.md) for when each route is the right one.
- [The component ledger](../worked-examples/cc-ledger.md) for this row's numbers and the practice output.
- [The practice route](../problem-sets/cc-practice.md) for the two problems.
- [The components guide](../../patterns/connected-components.md) and [the disjoint set guide](../../patterns/disjoint-set-union.md) for the two routes as templates.
- [Chapter 24](../README.md).
