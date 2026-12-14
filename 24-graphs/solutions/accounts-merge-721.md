# 721. Accounts Merge

[The practice route](../problem-sets/cc-practice.md) · [Chapter 24](../README.md)

## The statement

Each account is a name followed by one or more emails. Two accounts belong to the same person when they share an email, and the answer is one list per person: the name, then every email of that person in sorted order. The order of the lists is free.

The official examples answer two groups for the four accounts that share one email, and five groups for five people with no email in common.

## Hints

The name is not part of the join. Two accounts can carry the same name and be different people, and one person's accounts can be written with different names, so the shared email is the only evidence.

Give every email a number and an account becomes an edge between its emails, which turns the question into the row's components over records rather than over vertices.

The sort is inside each group, and the name in front comes from any account that carried one of the group's emails.

## The solution

Each email is numbered, and the emails of one account are joined to that account's first email:

```java
            String head = account.get(1);
            int first = number.get(head);
```

The groups are then read back by root, so one pass over the emails collects every group:

```java
            int root = ds.find(entry.getValue());
```

An account with no email, a blank name or a blank email is refused, because none of those can be joined to anything.

![Diagram: the accounts merge solution](../diagrams/cc-solution-721.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Read an account"] --> B["Number each email"]
    B --> C["Join them to the first"]
    C --> D["Group by root"]
    D --> E["Sort, then put the name in front"]
```

</details>

## What it costs

Every email is numbered once and joined once, so the time is the number of emails times a near constant, plus the sorting of each group. The space is one number per email plus one entry per email in the groups.

## The two answers that look wrong

Two accounts of one person can carry different names, and the answer keeps one of them, which is why the name is not read as evidence of identity. And a person whose two accounts share no email stays two people, which is the statement's rule rather than a mistake in the join.

## Where to read next

- [The disjoint set read closely](../explanations/cc-union-find.md) for the structure this solution uses.
- [The other practice problem](number-of-provinces-547.md) for the same idea over a matrix.
- [The practice route](../problem-sets/cc-practice.md).
- [Chapter 24](../README.md).
