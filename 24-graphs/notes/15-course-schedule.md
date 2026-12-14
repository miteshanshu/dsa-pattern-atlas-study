# Course Schedule

## What the row asks

A list of courses and a list of pairs saying one must come before another. Can every course be taken, and if so, how many terms does it take when a term may hold any number of courses?

The pair is an edge. Everything the row answers is read off one peel of that graph.

## The pair as an edge

The pair `[a, b]` means b comes before a, so the edge runs from b to a. A course's count is how many prerequisites it still waits on. A course with a count of zero can be taken now, and taking it lowers the count of every course that names it.

That single rule is the whole row: what becomes free, in what order, and what never does.

## Three answers from one peel

The peel answers three questions without being changed.

- Whether the plan is possible: if every course is taken, there is no cycle, so the plan is possible.
- How many terms: the peel finishes a whole round of free courses at a time, so the number of rounds is the number of terms when a term takes any number of courses.
- What is stuck: the courses left when nothing else is free are exactly the ones waiting on a cycle, and naming them is more useful than a bare no.

## Where the two techniques are taught

This row is the canonical application of two techniques that live elsewhere in the atlas: the ordering itself is Kahn's peel, taught in [Kahn's peel](../../patterns/kahn-topological-peel.md), and the cycle that stops a plan is taught in [Directed cycle by a colour walk](../../patterns/directed-cycle-dfs-stack.md). This page is the application; a reader who wants the technique from first principles should start on those two.

## The row's code

`CoursePlan.canFinish` answers the yes or no, `CoursePlan.terms` counts the rounds of the peel, and `CoursePlan.stuck` returns the courses left waiting. `Q2115` treats a shelf of supplies as the vertices that start free, and `Q2050` reads the same order with a time per course to answer when the last one finishes. `CoursePlanDemo` prints the lesson and both official examples.

## Where the row sits

This is the fifteenth row of chapter 24, and it is the first row in the chapter whose graph is the point rather than the example: the previous rows built orders, and this one spends them on a schedule.
![Diagram: one graph, three answers](../diagrams/15-course-schedule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Pair a, b: edge b to a"] --> B["Peel the courses with no wait"]
    B --> C["Possible, terms, or stuck"]
    C --> D["A cycle leaves courses waiting"]
```

</details>
