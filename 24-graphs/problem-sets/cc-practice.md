# The practice route

[The row itself](../notes/06-connected-components.md) · [Chapter 24](../README.md)

![Diagram: the practice route](../diagrams/cc-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Component question"] --> B{"Graph or records?"}
    B -->|"matrix"| C["547: join the joined pairs"]
    B -->|"records"| D["721: an email is a vertex"]
    C --> E["Count the groups"]
    D --> F["Group, sort, name"]
```

</details>

## 547. Number of Provinces

The graph arrives as a square matrix, where a cell says whether two cities are joined. Read every joined pair as one union in a disjoint set and the provinces are the groups left at the end.

| Step | What it does |
| --- | --- |
| 1 | Refuse a missing, empty or non-square matrix |
| 2 | Read the cells above the diagonal |
| 3 | Union every joined pair |
| 4 | Answer the group count |

Hints, in order: notice that the matrix is its own transpose, so only half of it needs reading; notice that a city is always joined to itself, so the diagonal carries no information; and notice that a province is exactly a group of a disjoint set, so nothing has to be walked.

The official examples answer two for the pair and the lone city, and three when no two cities are joined.

## 721. Accounts Merge

Each account is a name and a list of emails. Two accounts are the same person when they share one email, so an email is a vertex, an account joins its emails into one group, and the answer is one list per group.

| Step | What it does |
| --- | --- |
| 1 | Number every email, keeping the name of the first account that carries it |
| 2 | Join the emails of each account to its first email |
| 3 | Group the emails by their root |
| 4 | Sort each group and put its name in front |

Hints, in order: the name is not part of the join, because two accounts of one person can be written with the same name and still be different people; the sort is inside each group rather than across the answer; and the order of the groups is free, so any order the statement accepts is right.

The official examples answer two groups for the four accounts that share one email, and five groups for five people with no email in common.

## After the two

Read [the walk against the join](../comparisons/cc-walk-versus-join.md) to see why both routes answer one question, then [the component ledger](../worked-examples/cc-ledger.md) for the numbers this row ran.
