# The row's practice pair

## 2115 Find All Possible Recipes from Given Supplies

A list of recipes, the ingredients each needs, and a shelf of supplies. Which recipes can be made, counting a recipe as an ingredient once it can be made?

The route is the peel with the shelf as the vertices that start free: a recipe becomes makeable when its last missing ingredient becomes available, and it then unlocks the recipes that name it.

## 2050 Parallel Courses III

n courses, pairs saying one must finish before another, and a time in months per course. When does the last course finish, with unrelated courses running at once?

The route is the same order with a time carried along it: a course finishes after the latest of its prerequisites finishes plus its own time, so the answer is the longest weighted chain.

## Why the pair is these two

One is the peel where the free set comes from outside the graph, and the other is the peel where each vertex carries a weight. Together they show that the row's technique is the same pass with different things carried: an availability flag in one, a finish month in the other.

## What to check before submitting

- A recipe may name another recipe, so the order of the input lists does not matter.
- The answer to 2115 is a list, and its order is free; the row sorts it so its answer is stable.
- A course's time is counted once, and a course with no prerequisites starts at month zero plus its own time.
- The relations in 2050 are acyclic by the statement, and the row refuses a cycle rather than looping.
![Diagram: the two problems](../diagrams/sched-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Shelf of supplies"] --> B["Recipe becomes makeable"]
    C["Times per course"] --> D["Last finish month"]
```

</details>
