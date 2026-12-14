# 1462. Course Schedule IV

## The statement

A number of courses, a list of pairs where the first course must be taken before the second, and a list of queries. For each query, say whether the first course is a prerequisite of the second, directly or through other courses.

The official examples answer false and true for one pair, false and false for no pairs, and true and true for three courses where the answer to one query is indirect. The statement's own cases add a chain of six courses where the deepest pair answers true, a chain of three where the ends answer true, and two separate pairs where the answer is false.

## Hints

The answer for a single pair can be found by walking from one course to the other.

Many queries over the same courses want the answer for every pair at once.

Every pair at once is a table, and the table can be filled by closing the direct pairs over the courses.

## The solution

The table starts as the direct pairs and is closed over every course taken as a link.

```java
                if (!before[from][through]) {
                    continue;
                }
```

A row that has no edge to the linking course cannot gain anything through it, so it is skipped. For a row that can reach the link, every course the link reaches becomes reachable too.

```java
                    if (before[through][to]) {
                        before[from][to] = true;
                    }
```

After the three loops the table holds the answer for every pair, and each query is one cell read.

## Why the closure is right

A cell becomes true either because the pair was a direct prerequisite, or because some course was reachable from the row and could reach the column, which is exactly the definition of an indirect prerequisite. The outer loop takes each course in turn as that link, so every path is used at least once, whatever order the courses were numbered in.

The table only ever turns false cells true, so the closure finishes and never needs to be repeated.

## What it costs

The closure is three loops over the courses, so the time is the cube of the course count, and the table holds one cell per ordered pair, so the space is its square. Each query is then one lookup, which is what the many-query statement is paying for.

![Diagram: closing the table over the courses](../diagrams/am-solution-1462.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Direct pairs] --> B[For each course as a link]
    B --> C{Row reaches the link?}
    C -->|no| B
    C -->|yes| D[Copy what the link reaches]
    D --> B
    B --> E[Table of answers]
    E --> F[One lookup per query]
```

</details>

## Where to read next

- [The practice route](../problem-sets/am-practice.md)
- [1557. Minimum Number of Vertices to Reach All Nodes](minimum-number-of-vertices-to-reach-all-nodes-1557.md)
- [What the table costs](../explanations/am-costs.md)
- [The row itself](../notes/02-adjacency-matrix.md)
