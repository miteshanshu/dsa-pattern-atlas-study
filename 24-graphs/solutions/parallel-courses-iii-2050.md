# 2050 Parallel Courses III

## The problem

Given n courses, pairs saying one course must finish before another, and the months each course takes, return the month in which the last course finishes, with unrelated courses running at the same time. The official examples answer eight months for three courses and twelve for five.

## The route

Read the courses in topological order, which the peel produces. Each course's finish month is the latest finish among its prerequisites plus its own time, and a course with no prerequisites finishes at its own time. The answer is the largest finish month.

That is the longest weighted path in the prerequisite graph, computed in one pass because the order guarantees every prerequisite is settled first.

## The pass

```java
                if (--waiting[next] == 0) {
                    ready.addLast(next);
                }
```

## Why the largest is the answer

Every course must finish, so the plan ends when the last one does, and no course can start before its prerequisites finish. The finish month of a course is therefore forced, and the answer is the maximum over all courses.

## The official examples

- Three courses with the third waiting on the first two answer eight months, because the slower of the two finishes at five and the third takes three more.
- Five courses with a diamond and a chain answer twelve months, set by the longest chain rather than by the sum of all times.

## Costs

One pass over the relations to count and one to peel, so the time is the courses plus the relations and the space is the graph, the counts and the finish months.
![Diagram: finish months along the order](../diagrams/sched-solution-2050.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Prerequisites settle first"] --> B["Finish: latest plus own time"]
    B --> C["Largest finish month"]
    C --> D["When the last course ends"]
```

</details>
