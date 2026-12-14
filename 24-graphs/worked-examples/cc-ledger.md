# The component ledger

[The row itself](../notes/06-connected-components.md) · [Chapter 24](../README.md)

![Diagram: the component ledger](../diagrams/cc-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["0 joins 1"] --> B["1 joins 2: group of 3"]
    B --> C["3 joins 4: group of 2"]
    C --> D["5 joins 6, 6 joins 7, 5 joins 7"]
    D --> E["Labels: 0 0 0 1 1 2 2 2"]
    E --> F["Sizes: 3, 2, 3"]
```

</details>

## The graph

Eight vertices and six edges, all undirected: nought joined to one, one to two, three to four, five to six, six to seven, and five to seven. Nothing joins the three groups, so the answer is three components of three, two and three vertices.

## The outer loop, step by step

The loop reads vertex nought, which has no label, so it starts component nought and walks. The walk from nought reaches one, and from one reaches two, so those three vertices carry the id nought and the walk ends there.

The loop then reads one and two, which already carry nought, so it moves on. Vertex three has no label, so it starts component one and reaches four, and both carry the id one.

Vertex five starts component two and reaches six and seven, which reach each other as well, so all three carry the id two. The loop then reads the last two vertices and finds them labelled, so it stops with three components.

## The sizes

Counting the vertices that carry each id gives three, two and three, and the largest is three. The count of components is one more than the largest id, which is three.

## The join route on the same graph

Every edge is one union: nought with one, one with two, three with four, five with six, six with seven, five with seven. The last union joins two vertices that are already in one group, so it changes nothing and the count falls on five of the six edges rather than six, leaving three groups.

## The practice output

The demo prints the lesson and both problems, and its output is quoted here. The two long answers are wrapped to fit the page width, where the demo prints each of them on one line:

```text
vertices: 8
labels: [0, 0, 0, 1, 1, 2, 2, 2]
sizes: [3, 2, 3]
count: 3
largest: 3
union find count: 3
q547 first: 2
q547 second: 3
q721 first: [[John, john00@mail.com,
              john_newyork@mail.com,
              johnsmith@mail.com],
             [Mary, mary@mail.com],
             [John, johnnybravo@mail.com]]
q721 second: [[Gabe, Gabe0@m.co, Gabe1@m.co,
               Gabe3@m.co],
              [Kevin, Kevin0@m.co, Kevin3@m.co,
               Kevin5@m.co],
              [Ethan, Ethan0@m.co, Ethan4@m.co,
               Ethan5@m.co]]
```

## What the ledger says to read

The two counts agree, which is the point of the row: the walk and the join answer one question from two sides. The order of the groups in the 721 answer is the order the first email of each group was first seen, and the statement accepts any order, so the answer is one of several correct ones.
