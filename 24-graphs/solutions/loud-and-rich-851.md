# 851 Loud and Rich

## The problem

Given pairs saying who is richer than whom, and a quiet value per person, answer for each person the quietest person among that person and everyone richer than them, directly or indirectly.

## The route

Each pair is an edge from the richer person to the poorer one. The answer for a person depends only on people with an edge into them, so a topological order settles everyone once, from the richest end.

Peel the graph with Kahn's algorithm, then read the order forward: before a person's answer is passed on, every richer person's answer is already final.

## The pass

```java
            int person = order[index];
            for (int next : poorer.get(person)) {
```

## Why forward and not backward

Reading backward would pass a person's answer on before that answer had been settled by their own richer neighbours, which answers a different question. Reading forward is what makes each answer final before it moves.

## The official examples

- Eight people with a chain of richer pairs answer the quietest among each person's richer set, which for the first person is person five.
- Three people with two pairs answer the identity for the middle person, who is the quietest among their own richer set.

## Costs

One pass to count, one to peel, one to pass answers on, so the time is the people plus the pairs and the space is the graph plus the counts.

![Diagram: reading the peel forward](../diagrams/topo-solution-851.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Edge: richer to poorer"] --> B["Peel the richer graph"]
    B --> C["Read the order forward"]
    C --> D["Each answer final before it moves"]
```

</details>
