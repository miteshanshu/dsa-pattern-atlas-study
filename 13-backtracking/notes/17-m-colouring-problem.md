[Backtracking](../README.md) | [Repository root](../../README.md)

# M-Colouring Problem

## The row and what it asks

The row of the PDF is the M-Colouring Problem and its technique is Graph Backtracking. A graph is given with a number of vertices, a list of edges and a number of colours, and the question is whether the vertices can be coloured with those colours so that no edge joins two vertices of the same colour. The answer is a yes or a no, and the search that produces it is the subject of this lesson.

The row sits beside the graph colouring lesson of the chapter and differs in what it asks. Graph Colouring asks which colourings exist and how many there are. M-Colouring asks only whether one exists, so the search may stop at the first one it finds, and the counters below are read with that in mind.

## The three lesson graphs

The first graph is a ring of four vertices, with edges 0 to 1, 1 to 2, 2 to 3 and 3 to 0, and two colours. A colouring exists: one, two, one, two. The walk finds it in five calls after four placements and two refusals, with no undo, at a depth of four vertices.

The second graph is a triangle, with edges 0 to 1, 1 to 2 and 0 to 2, and two colours. No colouring exists. The walk spends five calls, makes four placements and six refusals, and undoes four of them, reaching only two vertices deep.

The third graph is the complete graph on four vertices, with all six edges, and three colours. No colouring exists either. The walk spends sixteen calls, makes fifteen placements and thirty three refusals, undoes fifteen of them, and reaches three vertices deep.

![Diagram: M-colouring](../diagrams/17-m-colouring-problem.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A graph and M colours"] --> B["Decide one vertex"]
 B --> C["Refuse a colour a neighbour wears"]
 C --> D["Place the rest"]
 D --> E["All coloured: yes"]
 D --> F["No colour left: undo"]
 F --> G["Nothing left to try: no"]
```

</details>

## The rule read on the neighbours

A colour is refused for a vertex when one of its neighbours already holds that colour. The check reads the row of the graph for the vertex being decided and nothing else, so it costs one comparison per neighbour and it never looks at a vertex that is not adjacent.

That is the whole of the row's technique. Because a candidate is tested before it is placed, no partial colouring in the search ever breaks the rule, and the work of the search is spent on prefixes that are still legal.

## Refusals and undos are different counts

A refusal is a candidate the neighbours removed. An undo is a placement that the search later takes back, which happens when every colour of a vertex has been tried and none of them led to an answer.

The ring shows the difference plainly: two refusals and no undo, because the first branch that the rule allowed happened to reach an answer. The triangle shows the other side: six refusals and four undos, because each branch dies one vertex before the end and the search has to walk back out of it. The complete graph on four vertices with three colours is the dense case: fifteen placements against thirty three refusals, fifteen undos, and no answer.

## What the search costs

The search is exponential in the number of vertices in the worst case, because a graph with no colouring forces the walk to try every legal prefix before it can say no. The depth of the recursion is the number of vertices, which is why the lesson graphs stay small and why the class refuses a graph above ten vertices.

A yes can be much cheaper than a no. The ring answers after five calls, and the same ring with three colours would answer even sooner, because the first colours tried already work.

## Where the numbers come from

Every count on this page and on the ledger page is printed by the demo class of the lesson, which is run against the three lesson graphs. The reference class that writes every assignment of colours as one number and keeps the proper ones agrees with the walk on all three graphs and on a path of five vertices at one to three colours, and the minimum number of colours the walk reports for the ring, the triangle and the complete graph is two, three and four.

## What to read next

- [Why the walk never breaks its own rule](../explanations/graph-backtracking-invariant.md) argues the property the search depends on.
- [What the lesson code promises](../explanations/graph-backtracking-contract.md) lists the calls, the refused inputs and the counters.
- [Four readings of one graph](../comparisons/graph-backtracking-forms.md) puts the decision walk, the assignment filter, the colour scan and the greedy bound side by side.
- [The ledger of the ring](../worked-examples/graph-backtracking-ledger.md) walks the five calls one at a time.
- [The practice route](../problem-sets/graph-backtracking-practice.md) has three problems that read a graph or extend a partial answer.
