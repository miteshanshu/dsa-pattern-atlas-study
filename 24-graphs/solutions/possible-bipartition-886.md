# 886 Possible Bipartition

[The row itself](../notes/13-bipartite-graph.md) · [The practice pair](../problem-sets/bip-practice.md) · [Chapter 24](../README.md)

![Diagram: the two-group route](../diagrams/bip-solution-886.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Pairs become edges"] --> B["Colour from each person"]
    B --> C["Neighbours take the other"]
    C --> D["Clash: answer false"]
```

</details>

## The problem

A count of people and a list of pairs who dislike each other. The question is whether they can be split into two groups so that no pair shares a group, which is the same as whether the graph the pairs describe can be two-coloured.

## The route

The compiled Q886 builds the neighbours from the pairs and runs the same walk, numbering from one:

```java
            neighbours.get(edge[0]).add(edge[1]);
            neighbours.get(edge[1]).add(edge[0]);
```

Both directions are added because a dislike is symmetric. A build that added one direction would answer the wrong question, and the second official example is the board where that shows.

## Why the groups are the colours

A person's group is their colour, so a valid colouring is a valid split and a contradiction is a pair that would have to share a group. The walk answers the boolean the statement asks for and never has to build the groups.

A statement that asked for the groups would read the colour array, which is why the row's code keeps the two answers apart: the boolean for this problem and the array for the general question.

## The official examples

The first board has four people and three dislikes and answers true, because the pairs can be split. The second has three people who all dislike each other, which is a triangle, so it answers false.

Both are covered by the practice tests, with a board that has no dislikes at all, a single person, and the refused inputs where a pair names a person outside the count or the count is zero.

## Costs

Building the neighbours costs one pass over the pairs and two entries per pair, and the walk costs the people and their edges. The space is the neighbour lists plus one colour per person, which is the smallest the row's two forms can be.

The numbering from one is the only concession the code makes to the statement, and it shows up as a list one longer than the count with index zero unused.
