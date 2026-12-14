# 1319 Number of Operations to Make Network Connected

[The row itself](../notes/11-cycle-detection-in-undirected-graph.md) · [The practice pair](../problem-sets/cycle-practice.md) · [Chapter 24](../README.md)

![Diagram: the network operations route](../diagrams/cycle-solution-1319.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Too few connections?"] --> B["Answer -1"]
    A --> C["Join every connection"]
    C --> D["Groups minus one"]
```

</details>

## The problem

A number of computers and a list of connections between pairs of them. A connection may be moved from one pair to another, and the question asks how many moves join every computer into one network, or minus one when the connections are too few to try.

## The route

The compiled Q1319 decides the impossible case first and then counts the groups the connections leave:

```java
        if (connections.length < computers - 1) {
            return -1;
        }
```

A network of n computers needs at least n minus one connections to be connected at all, because a tree on n vertices has exactly that many edges. With fewer, no rearrangement can help.

## Why the count is the answer

Moving one connection takes an edge out of one place and puts it somewhere else, which can join two groups and can never split one. So each move reduces the number of groups by one, and the number of moves needed is one fewer than the number of groups the connections leave.

The count comes from the same set the first problem used: join each connection, decrement the group count when the join succeeds, and answer the count minus one at the end.

## The official examples

The first network has four computers and three connections that form a triangle on three of them, which leaves the fourth alone, so there are two groups and the answer is one.

The second has six computers and five connections that leave three groups, so it answers two. The third has four connections, which is fewer than the five a network of six needs, so it answers minus one before any joining happens.

## Costs

Each connection costs two finds and at most one join, so the time is nearly linear in the connections and the space is one number per computer. The answer is a count of groups rather than a walk, which is why the statement never asks for the connections themselves.

The early return is what keeps the minus one case honest: a network with too few connections has no answer other than minus one, whatever its groups are, and deciding it first costs one comparison.
