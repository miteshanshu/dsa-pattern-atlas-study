# How many terms

## The question

The plan is possible, and a term holds any number of courses. What is the fewest terms?

The answer is the length of the longest chain of prerequisites, because a course at the end of a chain of five cannot start before the fifth term. The peel counts that length without looking for chains.

## Why the rounds are the chain

A course enters round one only if it waits on nothing. It enters round two only if everything it waits on is in round one, and so on. So a course's round is one more than the largest round among its prerequisites, which is exactly its depth in the chain graph.

The deepest course sets the count, and the peel reports it as the number of rounds.

## A worked count

Three courses with 1 after 0 and 2 after 1 need three terms: 0, then 1, then 2. Three courses where 1 and 2 both wait on 0 need two terms: 0, then both of the others together. The peel says three and two.

## The empty plan

No courses means no terms, and the peel answers zero rather than one. A single course with no prerequisites answers one.
![Diagram: rounds are depth](../diagrams/sched-terms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Nothing waits: round one"] --> B["Its targets: round two"]
    B --> C["The deepest course sets the count"]
```

</details>
