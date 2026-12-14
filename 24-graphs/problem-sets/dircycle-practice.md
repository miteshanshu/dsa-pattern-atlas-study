# The row's practice pair

[The row itself](../notes/12-cycle-detection-in-directed-graph.md) · [Chapter 24](../README.md)

![Diagram: the practice pair](../diagrams/dircycle-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Courses and prerequisites"] --> B["Can all be taken?"]
    A --> C["In what order?"]
    B --> D["207: yes or no"]
    C --> E["210: the order"]
```

</details>

## 207 Course Schedule

A count of courses and a list of prerequisite pairs, where a pair names a course and the course that has to come before it. The question is whether every course can be taken, which is the cycle question on the graph the pairs describe.

The route is the colour walk, with each pair turned into the edge it means: the second course points at the first. Its official examples answer true for one pair and false for two pairs that point at each other.

## 210 Course Schedule II

The same input and a different answer: an order in which every course can be taken, or an empty array when no such order exists. Several orders may be valid and the statement accepts any of them.

The route is the peel, whose output is the order and whose short count is the cycle. Its official examples answer one order for a single pair, one order for four courses with two prerequisites on the last, and the single course on its own.

## Why the pair is these two

Both problems are one graph and one question, asked twice. The first asks whether the graph can be finished and the second asks how, which is the difference between the cycle question and the peel's output.

That is the distinction the row teaches, and pairing the problems makes it visible: a reader who can answer the first can answer the second by keeping the order the peel already produces.

## What to check before submitting

The edge direction must be the statement's, not the pair's. A pair of a course and its prerequisite means the prerequisite comes first, so the edge points from the second number to the first, and reversing it answers the opposite of the truth on every pair.

The empty case must be an empty array rather than the partial order, because the second statement asks for an order of all the courses or none. A peel that returns what it managed to take passes a graph with no cycle and fails the graph with one.

The order must respect every edge rather than match the statement's example. Several orders are valid, and a solution compared against a fixed array fails the second example for a reason that has nothing to do with the graph.
