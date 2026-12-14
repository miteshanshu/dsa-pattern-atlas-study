# The colouring ledger

[The row itself](../notes/13-bipartite-graph.md) · [Chapter 24](../README.md)

![Diagram: the colouring ledger](../diagrams/bip-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Four vertices in a cycle"] --> B["Colour one, then two"]
    B --> C["Four-cycle closes cleanly"]
    C --> D["Triangle clashes"]
    D --> E["785 and 886 answers"]
```

</details>

## The graph

Four vertices, each joined to two others, so the graph is a four-cycle. The walk starts at vertex zero and colours it one.

```text
0 - 1
|   |
3 - 2
```

## The colouring

Vertex zero takes colour one, and its two neighbours take colour two. Each of those reaches the last vertex, which is still uncoloured, so the first of them paints it one and the second finds it already painted and compares.

The comparison succeeds, because both of them carry two and the last vertex carries one. The walk ends with the array one, two, one, two, and the graph is bipartite.

## The triangle

Take the same four vertices and join every pair among the first three, so the graph is a triangle with a vertex hanging off it. The walk colours zero one, its neighbours two, and then meets an edge between two vertices it already painted two.

That edge is the contradiction, and the walk answers no. The colour array is empty, because no colouring exists to return.

```text
0 - 1
 \ /
  2 - 3
```

## The two practice problems

The first problem gives adjacency lists and asks the yes or no directly, so its first example is the triangle-with-a-tail board and answers false, and its second is the four-cycle and answers true.

The second problem gives a count and a list of pairs that must not share a group, so the pairs become edges and the same walk answers. Its first example has four people and three dislikes and can be split, and its second has three people who all dislike each other and cannot.

## The output

The demo prints the lesson and both practice problems, and its output is quoted here.

```text
vertices: 4
bipartite: true
colours: [1, 2, 1, 2]
odd cycle: false
odd colours: []
q785 first: false
q785 second: true
q886 first: true
q886 second: false
```

## What the ledger shows

The array and the yes or no are the same answer read two ways: the four-cycle's array alternates, and the triangle's array is empty because no alternation exists. The ledger's fourth and fifth lines print both.

The empty array is worth noticing, because a caller that treated an empty array as "no vertices" would be wrong here: the graph has four vertices and no colouring, and the empty array is how the row's code says so.
