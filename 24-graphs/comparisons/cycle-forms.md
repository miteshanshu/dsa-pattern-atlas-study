# Three ways to answer one question

[The row itself](../notes/11-cycle-detection-in-undirected-graph.md) · [Chapter 24](../README.md)

![Diagram: three ways to answer one question](../diagrams/cycle-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Is there a cycle?"] --> B["Walk with a parent"]
    B --> C["Set that joins"]
    C --> D["Name the edge, or count parts"]
```

</details>

## The same question, three shapes

A walk answers whether a cycle exists. A set answers the same, and it can also name the edge that closes the cycle and count the parts the graph falls into. The three forms differ in what they are given and in what they can say afterwards.

The chapter's earlier rows used the walk for reachability and the set for counting components. This row is where the two meet, and the comparison page is here so a reader can see which form a statement is asking for before writing either.

## The walk

Given adjacency, the walk answers yes or no in one pass and can also answer what each vertex reaches. It needs a mark per vertex and a parent per vertex in the queue, and it is the form to choose when the graph is already adjacency lists.

Its weakness is that it says nothing about which edge is the problem. A walk reports that a cycle exists, not where.

## The set

Given an edge list, the set answers yes or no and names the edge that closes the cycle, because it reads the edges in order. It needs one number per vertex and no adjacency at all.

Its weakness is that it does not answer reachability questions, and it does not give the vertices of a cycle, only the edge that closes one.

## The count

The set's second answer is the number of parts. That is a different question from the cycle question, and it is the one a statement about connecting a network asks, which is why the row's second practice problem is about groups rather than edges.

A statement that asks how many connections have to be added is asking for the count. A statement that asks which connection is redundant is asking for the edge. The set gives both from one read, and that is the row's practical point.

## What to read off a statement

A statement that gives adjacency lists and asks whether a cycle exists is the walk. A statement that gives edges and asks which one is redundant is the set, reading in order. A statement that gives edges and asks how many moves join everything is the set's count.

The row's lesson is the first and its practice pair is the second and third, which is why the pages sit in that order.
