[Backtracking](../README.md) | [Repository root](../../README.md)

# Graph Colouring

## The row and what it asks

The row of the PDF is Graph Colouring and its technique is Constraint Checking + Backtracking. A graph is given with a number of colours, and the question is which ways the vertices can be coloured so that no edge joins two vertices of the same colour.

The lesson graph is a ring of four vertices, with edges 0 to 1, 1 to 2, 2 to 3 and 3 to 0. With three colours it has eighteen colourings, found in forty calls after thirty nine placements and twenty seven refusals, at a depth of four vertices. With two colours the same ring has two colourings in nine calls with eight placements and six refusals, and a triangle with two colours has none at all: five calls, four placements and six refusals, because the third vertex has no colour left.

![Diagram: Graph Colouring](../diagrams/16-graph-colouring.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One vertex per call"] --> B["Try the colours in order"]
 B --> C["A neighbour wears it: refuse"]
 C --> D["Otherwise place and recurse"]
 D --> E["Every vertex coloured: record"]
 E --> F["Undo the colour on the way out"]
```

</details>

## The rule, read on the neighbours

A colour is refused for a vertex when one of its neighbours already wears that colour. The check reads the edges of the vertex being decided and nothing else, so it costs one comparison per neighbour and it never has to look at the colours of vertices that are not adjacent.

That is what makes the walk small. A candidate that breaks the rule is skipped before it is placed, so no partial colouring in the search ever breaks the rule, and the undo at the end of a call only restores the vertex for the next candidate.

## What the counters say

The calls follow the number of partial colourings the walk holds, not the number of answers. Three colours on the ring make forty calls for eighteen answers, because most of the calls sit on partial colourings that later die. The refusals are the candidates the neighbours removed: twenty seven of them at three colours, six at two colours on the ring, and six on the triangle, where every refusal is a real dead end rather than a waste.

The depth is the number of vertices, because one call decides one vertex.

## The same rule in other readings

The chapter's other rows check a rule against a partial answer of their own making. This row checks a rule against a graph that is given, which is why its practice problems read the graph rather than colour it: the destination of a chain is the vertex with no outgoing edge, the pairs that cannot reach each other are counted from the sizes of the connected components, and the node worth removing from an infection is found by flooding the network without it. The [comparison](../comparisons/graph-colour-forms.md) page puts those four readings side by side.

## Cost

The worst case is the number of assignments, which is the colours raised to the vertices: four vertices and three colours allow eighty one assignments in all, and the walk reaches eighteen of them after refusing twenty seven candidates. A dense graph refuses far more than it places, so the rule pays for itself, and a graph with no edges refuses nothing at all.

The memory is the array of colours, one entry per vertex, plus the recursion, whose depth is the number of vertices.

## What to read next

The [invariant](../explanations/graph-colour-invariant.md) page argues why every proper colouring appears exactly once and why the neighbour check removes no answer, the [contract](../explanations/graph-colour-contract.md) page states what the lesson code promises, and the [comparison](../comparisons/graph-colour-forms.md) page puts four readings of one graph side by side. The [ledger](../worked-examples/graph-colour-ledger.md) follows the ring with two colours call by call, and the [practice set](../problem-sets/graph-colour-practice.md) reads the same graph rule as degrees, as components and as a removal.
