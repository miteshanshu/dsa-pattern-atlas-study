# 207 Course Schedule

[The row itself](../notes/12-cycle-detection-in-directed-graph.md) · [The practice pair](../problem-sets/dircycle-practice.md) · [Chapter 24](../README.md)

![Diagram: the course schedule route](../diagrams/dircycle-solution-207.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Turn each pair into an edge"] --> B["Colour the walk"]
    B --> C["Grey neighbour?"]
    C --> D["Cycle: cannot finish"]
```

</details>

## The problem

A count of courses and a list of pairs, where a pair names a course and the course that must be taken before it. The question is whether every course can be taken, which is false exactly when the pairs describe a cycle.

## The route

The compiled Q207 turns each pair into the edge it means and asks the colour walk for a cycle:

```java
            out.get(edge[0]).add(edge[1]);
        }
        return out;
```

The compiled graph builder is the line that fixes the direction: the prerequisite is the tail and the course that needs it is the head. Reading the pair the other way round answers the opposite of the truth, and the second official example is the board that catches it.

## Why a cycle is the answer

If the pairs hold a cycle, each course in it waits on another in it, so none of them can ever be taken and the answer is false. If they hold no cycle, the graph has a topological order, so taking the courses in that order respects every pair and the answer is true.

That equivalence is why the row's two problems share one graph. The first asks whether the order exists and the second asks for it.

## The official examples

The first board is one pair and answers true, because one course comes before the other and both can be taken. The second board is two pairs that point at each other, so it answers false.

Both are covered by the practice tests, with a course list whose pairs are empty, a single course, and a refused pair that is not a pair at all.

## Costs

The graph is built once from the pairs and then walked once, so the time is the courses and the pairs and the space is the adjacency plus one colour per course. The recursion's depth is the longest chain of courses, which is at most the number of courses.

The alternative peel costs the same and has no recursion, which is why the second problem of the row uses it: the peel answers an order as well, and the first problem does not need one.
